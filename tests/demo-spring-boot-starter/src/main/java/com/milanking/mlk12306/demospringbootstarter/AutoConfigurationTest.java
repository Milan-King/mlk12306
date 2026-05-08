package com.milanking.mlk12306.demospringbootstarter;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AutoConfigurationTest {
    @Bean
    public ServiceBean serviceBean() {
        return new ServiceBean();
    }
}
