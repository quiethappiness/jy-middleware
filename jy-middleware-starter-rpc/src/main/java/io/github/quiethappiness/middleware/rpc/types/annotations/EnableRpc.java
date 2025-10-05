package io.github.quiethappiness.middleware.rpc.types.annotations;


import io.github.quiethappiness.middleware.rpc.config.ServerAutoConfiguration;
import io.github.quiethappiness.middleware.rpc.config.ServerProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Import({ServerAutoConfiguration.class})
@EnableConfigurationProperties(ServerProperties.class)
@ComponentScan("io.github.quiethappiness.middleware.rpc")
public @interface EnableRpc {

}