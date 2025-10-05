package io.github.quiethappiness.middleware.rpc.domain.model.valobj.provider;

import lombok.Data;

@Data
public class ProviderConfig {

    protected String nozzle; //接口
    protected String ref;    //映射
    protected String alias;  //别名
}