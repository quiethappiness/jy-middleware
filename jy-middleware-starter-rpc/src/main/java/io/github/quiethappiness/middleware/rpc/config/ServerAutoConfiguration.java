package io.github.quiethappiness.middleware.rpc.config;

import io.github.quiethappiness.middleware.rpc.domain.service.registry.RedisRegistryCenter;
import io.github.quiethappiness.middleware.rpc.domain.service.info.LocalServerInfo;
import io.github.quiethappiness.middleware.rpc.infrastructure.network.server.ServerSocket;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;

@Slf4j
public class ServerAutoConfiguration implements ApplicationContextAware
{
	
	@Resource
	private ServerProperties serverProperties;
	
	@Override
	public void setApplicationContext(ApplicationContext applicationContext) throws BeansException
	{
		log.info("启动Redis模拟注册中心开始");
		if (StringUtils.hasText(serverProperties.getPassword()))
		{
			RedisRegistryCenter.init(serverProperties.getHost(), serverProperties.getPort(), serverProperties.getPassword());
		}
		else
		{
			RedisRegistryCenter.init(serverProperties.getHost(), serverProperties.getPort());
		}
		log.info("启动Redis模拟注册中心完成，{} {}", serverProperties.getHost(), serverProperties.getPort());
		log.info("初始化生产端服务开始");
		ServerSocket serverSocket = new ServerSocket(applicationContext);
		Thread thread = new Thread(serverSocket);
		thread.start();
		while (!serverSocket.isActiveSocketServer())
		{
			try
			{
				Thread.sleep(500);
			}
			catch (InterruptedException ignore)
			{
			}
		}
		log.info("初始化生产端服务完成 {} {}", LocalServerInfo.LOCAL_HOST, LocalServerInfo.LOCAL_PORT);
	}
}