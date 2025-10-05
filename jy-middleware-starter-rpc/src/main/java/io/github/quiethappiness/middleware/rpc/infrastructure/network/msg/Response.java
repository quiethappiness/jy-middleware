package io.github.quiethappiness.middleware.rpc.infrastructure.network.msg;

import io.netty.channel.Channel;
import lombok.Data;


@Data
public class Response {

    private transient Channel channel;
    private String requestId;
    private Object result;
    
}