package io.github.quiethappiness.middleware.rpc.domain.service.spring;

import io.github.quiethappiness.middleware.rpc.domain.service.spring.bean.ConsumerBean;
import io.github.quiethappiness.middleware.rpc.domain.service.spring.bean.ProviderBean;
import io.github.quiethappiness.middleware.rpc.domain.service.spring.bean.ServerBean;
import org.springframework.beans.factory.xml.NamespaceHandlerSupport;

public class MyNamespaceHandler extends NamespaceHandlerSupport
{
	
	@Override
	public void init()
	{
		registerBeanDefinitionParser("server", new MyBeanDefinitionParser(ServerBean.class));
		registerBeanDefinitionParser("provider", new MyBeanDefinitionParser(ProviderBean.class));
		registerBeanDefinitionParser("consumer", new MyBeanDefinitionParser(ConsumerBean.class));
	}
}