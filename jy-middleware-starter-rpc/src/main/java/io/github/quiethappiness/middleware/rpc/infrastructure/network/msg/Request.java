package io.github.quiethappiness.middleware.rpc.infrastructure.network.msg;

import io.netty.channel.Channel;
import lombok.Data;

/**
 * 博  客：http://bugstack.cn
 * 公众号：bugstack虫洞栈 | 沉淀、分享、成长，让自己和他人都能有所收获！
 * create by 小傅哥
 */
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