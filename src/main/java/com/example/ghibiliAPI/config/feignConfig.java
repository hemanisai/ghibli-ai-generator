package com.example.ghibiliAPI.config;

import feign.codec.Encoder;
import feign.form.spring.SpringFormEncoder;
import org.springframework.beans.factory.ObjectProvider; // <-- Changed to ObjectProvider
import org.springframework.cloud.openfeign.support.FeignHttpMessageConverters; // <-- The new dedicated Feign class
import org.springframework.cloud.openfeign.support.SpringEncoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class feignConfig {

    // Let Spring inject the ObjectProvider of FeignHttpMessageConverters
    @Bean
    public Encoder feignFormEncoder(ObjectProvider<FeignHttpMessageConverters> messageConverters) {
        return new SpringFormEncoder(
                new SpringEncoder(messageConverters)
        );
    }
}