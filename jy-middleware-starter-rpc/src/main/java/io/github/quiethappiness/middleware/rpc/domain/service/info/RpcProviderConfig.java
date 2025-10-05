package io.github.quiethappiness.middleware.rpc.domain.service.info;

import lombok.Data;

@Data
public class RpcProviderConfig {

    private String nozzle; //接口
    private String ref;    //映射
    private String alias;  //别名
    private String host;   //ip
    private int port;      //端口
}