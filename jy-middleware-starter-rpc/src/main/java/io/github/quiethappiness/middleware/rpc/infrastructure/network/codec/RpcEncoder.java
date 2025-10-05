package io.github.quiethappiness.middleware.rpc.infrastructure.network.codec;

import io.github.quiethappiness.middleware.rpc.types.util.SerializationUtil;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;

/**
 * 博  客：http://bugstack.cn
 * 公众号：bugstack虫洞栈 | 沉淀、分享、成长，让自己和他人都能有所收获！
 * create by 小傅哥
 */
public class RpcEncoder extends MessageToByteEncoder
{
	
	private final Class<?> genericClass;
	
	public RpcEncoder(Class<?> genericClass)
	{
		this.genericClass = genericClass;
	}
	
	@Override
	protected void encode(ChannelHandlerContext ctx, Object in, ByteBuf out)
	{
		if (genericClass.isInstance(in))
		{
			byte[] data = SerializationUtil.serialize(in);
			out.writeInt(data.length);
			out.writeBytes(data);
		}
	}
}