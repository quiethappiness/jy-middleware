package io.github.quiethappiness.middleware.rpc.domain.service.reflect;

import io.github.quiethappiness.middleware.rpc.infrastructure.network.future.SyncWrite;
import io.github.quiethappiness.middleware.rpc.infrastructure.network.msg.Request;
import io.github.quiethappiness.middleware.rpc.infrastructure.network.msg.Response;
import io.github.quiethappiness.middleware.rpc.types.util.ClassLoaderUtils;
import lombok.RequiredArgsConstructor;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/**
 * 博  客：http://bugstack.cn
 * 公众号：bugstack虫洞栈 | 沉淀、分享、成长，让自己和他人都能有所收获！
 * create by 小傅哥
 */
public class JDKProxy
{
	
	public static <T> T getProxy(Class<T> interfaceClass, Request request) throws Exception
	{
		InvocationHandler handler = new JDKInvocationHandler(request);
		ClassLoader classLoader = ClassLoaderUtils.getCurrentClassLoader();
		return (T) Proxy.newProxyInstance(classLoader, new Class[] {interfaceClass}, handler);
	}

	@RequiredArgsConstructor
	public static class JDKInvocationHandler implements InvocationHandler
	{
		private final Request request;
		
		@Override
		public Object invoke(Object proxy, Method method, Object[] args) throws Throwable
		{
			String methodName = method.getName();
			Class[] paramTypes = method.getParameterTypes();
			if ("toString".equals(methodName) && paramTypes.length == 0)
			{
				return request.toString();
			}
			else if ("hashCode".equals(methodName) && paramTypes.length == 0)
			{
				return request.hashCode();
			}
			else if ("equals".equals(methodName) && paramTypes.length == 1)
			{
				return request.equals(args[0]);
			}
			//设置参数
			request.setMethodName(methodName);
			request.setParamTypes(paramTypes);
			request.setArgs(args);
			request.setRef(request.getRef());
			Response response = new SyncWrite().writeAndSync(request.getChannel(), request, 5000);
			//异步调用
			return response.getResult();
		}
	}
}