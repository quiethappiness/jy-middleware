package io.github.quiethappiness.middleware.rpc.domain.model.valobj.consumer;

import lombok.Data;

@Data
public class ConsumerConfig {
    
    /**
     * 接口名称，以.class结尾
     */
    protected String nozzle; //接口
    protected String alias;  //别名

}