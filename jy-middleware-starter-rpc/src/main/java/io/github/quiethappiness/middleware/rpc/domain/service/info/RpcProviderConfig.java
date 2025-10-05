package io.github.quiethappiness.middleware.rpc.domain.service.info;

import lombok.Data;

/**
 * 博  客：http://bugstack.cn
 * 公众号：bugstack虫洞栈 | 沉淀、分享、成长，让自己和他人都能有所收获！
 * create by 小傅哥
 */
@Data
public class RpcProviderConfig {

    private String nozzle; //接口
    private String ref;    //映射
    private String alias;  //别名
    private String host;   //ip
    private int port;      //端口
}