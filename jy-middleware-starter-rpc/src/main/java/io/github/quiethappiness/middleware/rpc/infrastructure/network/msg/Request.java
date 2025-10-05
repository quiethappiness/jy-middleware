package io.github.quiethappiness.middleware.rpc.infrastructure.network.msg;

import io.netty.channel.Channel;
import lombok.Data;


@Data
public class Request {

    private transient Channel channel;

    private String requestId;
    private String methodName;  //方法
    private Class<?>[] paramTypes; //属性
    private Object[] args;      //入参
    private String nozzle; //接口
    private String ref;    //实现类
    private String alias;  //别名
    
}