package com.example.demo;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;


@Configuration
@ConfigurationProperties("demo.configuration")
public class MainConfig {

    Logger logger = LoggerFactory.getLogger(MainConfig.class);

    private String appKey;

    @PostConstruct
    public void init() {
        logger.info("Check out my app key: {}", appKey);
    }

    public String getAppKey() {
        return appKey;
    }

    public void setAppKey(String appKey) {
        this.appKey = appKey;
    }

}
