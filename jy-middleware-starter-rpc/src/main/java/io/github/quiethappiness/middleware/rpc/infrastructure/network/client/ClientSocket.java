package io.github.quiethappiness.middleware.rpc.infrastructure.network.client;

import io.github.quiethappiness.middleware.rpc.infrastructure.network.codec.RpcDecoder;
import io.github.quiethappiness.middleware.rpc.infrastructure.network.codec.RpcEncoder;
import io.github.quiethappiness.middleware.rpc.infrastructure.network.future.SyncWriteFuture;
import io.github.quiethappiness.middleware.rpc.infrastructure.network.future.SyncWriteMap;
import io.github.quiethappiness.middleware.rpc.infrastructure.network.msg.Request;
import io.github.quiethappiness.middleware.rpc.infrastructure.network.msg.Response;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.*;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;

import lombok.*;

/**
 * 博  客：http://bugstack.cn
 * 公众号：bugstack虫洞栈 | 沉淀、分享、成长，让自己和他人都能有所收获！
 * create by 小傅哥
 */
@RequiredArgsConstructor
public class ClientSocket implements Runnable
{
	
	@Getter
	@Setter
	private ChannelFuture future;
	
	private final String inetHost;
	private final int inetPort;
	
	@Override
	public void run()
	{
		EventLoopGroup workerGroup = new NioEventLoopGroup();
		try
		{
			Bootstrap b = new Bootstrap();
			b.group(workerGroup);
			b.channel(NioSocketChannel.class);
			b.option(ChannelOption.AUTO_READ, true);
			b.handler(new ChannelInitializer<SocketChannel>()
			{
				@Override
				public void initChannel(SocketChannel ch) throws Exception
				{
					ch.pipeline()
						.addLast(
							new RpcDecoder(Response.class),
							new RpcEncoder(Request.class),
							new MyClientHandler());
				}
			});
			ChannelFuture f = b.connect(inetHost, inetPort)
				.sync();
			this.future = f;
			f.channel()
				.closeFuture()
				.sync();
		}
		catch (InterruptedException e)
		{
			e.printStackTrace();
		}
		finally
		{
			workerGroup.shutdownGracefully();
		}
	}
	
	/**
	 * 博  客：http://bugstack.cn
	 * 公众号：bugstack虫洞栈 | 沉淀、分享、成长，让自己和他人都能有所收获！
	 * create by 小傅哥
	 */
	@NoArgsConstructor(access = AccessLevel.PACKAGE)
	public static class MyClientHandler extends ChannelInboundHandlerAdapter
	{
		
		@Override
		public void channelRead(ChannelHandlerContext ctx, Object obj) throws Exception
		{
			Response msg = (Response) obj;
			String requestId = msg.getRequestId();
			SyncWriteFuture future = (SyncWriteFuture) SyncWriteMap.syncKey.get(requestId);
			if (future != null)
			{
				future.setResponse(msg);
			}
		}
		
		@Override
		public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause)
		{
			cause.printStackTrace();
			ctx.close();
		}
	}
}