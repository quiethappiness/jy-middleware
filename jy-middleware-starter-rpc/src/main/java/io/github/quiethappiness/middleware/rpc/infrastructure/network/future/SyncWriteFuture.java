package io.github.quiethappiness.middleware.rpc.infrastructure.network.future;

import io.github.quiethappiness.middleware.rpc.infrastructure.network.msg.Response;
import lombok.Setter;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/**
 * 博  客：http://bugstack.cn
 * 公众号：bugstack虫洞栈 | 沉淀、分享、成长，让自己和他人都能有所收获！
 * create by 小傅哥
 */
public class SyncWriteFuture implements WriteFuture<Response>
{
	
	private final CountDownLatch latch = new CountDownLatch(1);
	private final long begin = System.currentTimeMillis();
	private long timeout;
	private Response response;
	private final String requestId;
	@Setter private boolean writeResult;
	@Setter private Throwable cause;
	private boolean isTimeout = false;
	
	public SyncWriteFuture(String requestId)
	{
		this.requestId = requestId;
	}
	
	public SyncWriteFuture(String requestId, long timeout)
	{
		this.requestId = requestId;
		this.timeout = timeout;
		this.writeResult = true;
		this.isTimeout = false;
	}
	
	public Throwable cause()
	{
		return cause;
	}
	
	public boolean isWriteSuccess()
	{
		return writeResult;
	}
	
	public String requestId()
	{
		return requestId;
	}
	
	public Response response()
	{
		return response;
	}
	
	public void setResponse(Response response)
	{
		this.response = response;
		latch.countDown();
	}
	
	public boolean cancel(boolean mayInterruptIfRunning)
	{
		return true;
	}
	
	public boolean isCancelled()
	{
		return false;
	}
	
	public boolean isDone()
	{
		return false;
	}
	
	public Response get() throws InterruptedException, ExecutionException
	{
		latch.wait();
		return response;
	}
	
	public Response get(long timeout, TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException
	{
		if (latch.await(timeout, unit))
		{
			return response;
		}
		return null;
	}
	
	public boolean isTimeout()
	{
		if (isTimeout)
		{
			return true;
		}
		return System.currentTimeMillis() - begin > timeout;
	}
}