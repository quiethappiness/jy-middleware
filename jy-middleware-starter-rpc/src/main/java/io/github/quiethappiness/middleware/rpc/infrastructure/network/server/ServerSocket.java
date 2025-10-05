package io.github.quiethappiness.middleware.rpc.infrastructure.network.server;

import io.github.quiethappiness.middleware.rpc.infrastructure.network.codec.RpcDecoder;
import io.github.quiethappiness.middleware.rpc.infrastructure.network.codec.RpcEncoder;
import io.github.quiethappiness.middleware.rpc.infrastructure.network.msg.Request;
import io.github.quiethappiness.middleware.rpc.infrastructure.network.msg.Response;
import io.github.quiethappiness.middleware.rpc.domain.service.info.LocalServerInfo;
import io.github.quiethappiness.middleware.rpc.types.util.ClassLoaderUtils;
import io.github.quiethappiness.middleware.rpc.types.util.NetUtil;
import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.*;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.util.ReferenceCountUtil;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationContext;

import java.lang.reflect.Method;

/**
 * 博  客：http://bugstack.cn
 * 公众号：bugstack虫洞栈 | 沉淀、分享、成长，让自己和他人都能有所收获！
 * create by 小傅哥
 */
@RequiredArgsConstructor
public class ServerSocket implements Runnable
{
	
	private ChannelFuture f;
	
	private final transient ApplicationContext applicationContext;
	
	@Override
	public void run()
	{
		EventLoopGroup bossGroup = new NioEventLoopGroup();
		EventLoopGroup workerGroup = new NioEventLoopGroup();
		try
		{
			ServerBootstrap b = new ServerBootstrap();
			b.group(bossGroup, workerGroup)
				.channel(NioServerSocketChannel.class)
				.option(ChannelOption.SO_BACKLOG, 128)
				.childHandler(new ChannelInitializer<SocketChannel>()
				{
					@Override
					public void initChannel(SocketChannel ch)
					{
						ch.pipeline()
							.addLast(
								new RpcDecoder(Request.class),
								new RpcEncoder(Response.class),
								new MyServerHandler(applicationContext)
							);
					}
				});
			//启动初始端口
			int port = 22201;
			while (NetUtil.isPortUsing(port))
			{
				port++;
			}
			LocalServerInfo.LOCAL_HOST = NetUtil.getHost();
			LocalServerInfo.LOCAL_PORT = port;
			//注册服务
			this.f = b.bind(port)
				.sync();
			this.f.channel()
				.closeFuture()
				.sync();
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			workerGroup.shutdownGracefully();
			bossGroup.shutdownGracefully();
		}
	}
	
	public boolean isActiveSocketServer()
	{
		try
		{
			if (f != null)
			{
				return f.channel()
					.isActive();
			}
			else
			{
				return false;
			}
		}
		catch (Exception e)
		{
			return false;
		}
	}
	
	/**
	 * 博  客：http://bugstack.cn
	 * 公众号：bugstack虫洞栈 | 沉淀、分享、成长，让自己和他人都能有所收获！
	 * create by 小傅哥
	 */
	@RequiredArgsConstructor(access = AccessLevel.PACKAGE)
	public static class MyServerHandler extends ChannelInboundHandlerAdapter
	{
		
		private final ApplicationContext applicationContext;
		
		@Override
		public void channelRead(ChannelHandlerContext ctx, Object obj)
		{
			try
			{
				Request msg = (Request) obj;
				//调用
				Class<?> classType = ClassLoaderUtils.forName(msg.getNozzle());
				Method addMethod = classType.getMethod(msg.getMethodName(), msg.getParamTypes());
				Object objectBean = applicationContext.getBean(msg.getRef());
				Object result = addMethod.invoke(objectBean, msg.getArgs());
				//反馈
				Response request = new Response();
				request.setRequestId(msg.getRequestId());
				request.setResult(result);
				ctx.writeAndFlush(request);
				//释放
				ReferenceCountUtil.release(msg);
			}
			catch (Exception e)
			{
				e.printStackTrace();
			}
		}
		
		@Override
		public void channelReadComplete(ChannelHandlerContext ctx)
		{
			ctx.flush();
		}
	}
}