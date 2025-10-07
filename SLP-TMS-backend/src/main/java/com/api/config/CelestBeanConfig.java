package com.api.config;

import celest.core.file.FileManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CelestBeanConfig {

    @Bean
    public FileManager fileManager() {
        return new FileManager();  // 생성자에 인자가 없으면 OK
    }
}