package io.github.quiethappiness.middleware.rpc.domain.model.valobj.server;

import lombok.Data;

@Data
public class ServerConfig {

    protected String host;  //注册中心地址
    protected int port;     //注册中心端口
    protected String password; // 注册中心密码
}