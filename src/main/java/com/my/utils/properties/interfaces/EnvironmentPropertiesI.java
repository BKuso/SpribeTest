package com.my.utils.properties.interfaces;

import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({"classpath:env.properties", "classpath:credentials.properties",
        "system:env", "system:properties"})
public interface EnvironmentPropertiesI extends Config {

    @Config.Key("base.url")
    String baseUrl();

    @Config.Key("thread.count")
    Integer threadCount();

    @Config.Key("editor")
    String editor();
}
