package io.github.quiethappiness.middleware.rpc.infrastructure.network.future;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public interface SyncWriteMap
{
	
	Map<String, WriteFuture> syncKey = new ConcurrentHashMap<>();
}