package io.github.quiethappiness.middleware.rpc.infrastructure.network.msg;

import io.netty.channel.Channel;
import lombok.Data;

/**
 * 博  客：http://bugstack.cn
 * 公众号：bugstack虫洞栈 | 沉淀、分享、成长，让自己和他人都能有所收获！
 * create by 小傅哥
 */
@Data
public class Response {

    private transient Channel channel;
    private String requestId;
    private Object result;
    
}