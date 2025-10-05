package io.github.quiethappiness.middleware.rpc.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("rpc.server")
@Data
public class ServerProperties {

    private String host;  //注册中心地址
    private int port;     //注册中心端口
    private String password;   //服务名称
}