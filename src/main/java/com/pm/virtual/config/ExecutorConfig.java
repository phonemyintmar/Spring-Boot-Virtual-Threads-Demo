package com.pm.virtual.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Configuration
public class ExecutorConfig {

    @Bean("platformExecutor")
    ExecutorService platformExecutor() {
        return Executors.newFixedThreadPool(64);
    }

    @Bean("virtualExecutor")
    ExecutorService virtualExecutor() {
        return Executors.newVirtualThreadPerTaskExecutor();
    }
}

