package io.github.quiethappiness.middleware.rpc.domain.service.spring.bean;

import com.alibaba.fastjson.JSON;
import io.github.quiethappiness.middleware.rpc.domain.model.valobj.consumer.ConsumerConfig;
import io.github.quiethappiness.middleware.rpc.infrastructure.network.client.ClientSocket;
import io.github.quiethappiness.middleware.rpc.infrastructure.network.msg.Request;
import io.github.quiethappiness.middleware.rpc.domain.service.reflect.JDKProxy;
import io.github.quiethappiness.middleware.rpc.domain.service.registry.RedisRegistryCenter;
import io.github.quiethappiness.middleware.rpc.domain.service.info.RpcProviderConfig;
import io.github.quiethappiness.middleware.rpc.types.util.ClassLoaderUtils;
import io.netty.channel.ChannelFuture;
import org.springframework.beans.factory.FactoryBean;

public class ConsumerBean<T> extends ConsumerConfig implements FactoryBean
{
	
	private ChannelFuture channelFuture;
	
	private RpcProviderConfig rpcProviderConfig;
	
	@Override
	public Object getObject() throws Exception
	{
		//从redis获取链接
		if (null == rpcProviderConfig)
		{
			String infoStr = RedisRegistryCenter.obtainProvider(nozzle, alias);
			rpcProviderConfig = JSON.parseObject(infoStr, RpcProviderConfig.class);
		}
		assert null != rpcProviderConfig;
		//获取通信channel
		if (null == channelFuture)
		{
			ClientSocket clientSocket = new ClientSocket(rpcProviderConfig.getHost(), rpcProviderConfig.getPort());
			new Thread(clientSocket).start();
			for (int i = 0; i < 100; i++)
			{
                if (null != channelFuture)
                {
                    break;
                }
				Thread.sleep(500);
				channelFuture = clientSocket.getFuture();
			}
		}
		Request request = new Request();
		request.setChannel(channelFuture.channel());
		request.setNozzle(nozzle);
		request.setRef(rpcProviderConfig.getRef());
		request.setAlias(alias);
		return JDKProxy.<T>getProxy(ClassLoaderUtils.forName(nozzle), request);
	}
	
	@Override
	public Class<?> getObjectType() {
		try {
			if(nozzle  != null){
				return ClassLoaderUtils.forName(nozzle);
			}
		} catch (ClassNotFoundException ignored) {
			return null;
		}
		return null;
	}
	
	@Override
	public boolean isSingleton() {
		return true;
	}
}