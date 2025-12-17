package com.weatherapp.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "open-meto")
public class OpenMetoConfig{
        String endpoint;
        Integer connectionTimeout;
        Integer responseTimeout;
        Integer readTimeout;
        Integer writeTimeout;
        Integer maxConnections;
        Integer maxIdleTime;
        Integer maxLifeTime;

}
