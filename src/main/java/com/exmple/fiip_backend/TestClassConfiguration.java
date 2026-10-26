package com.exmple.fiip_backend;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TestClassConfiguration {

    @Bean
    public TestClass testClass() {
        return new TestClass();
    }
}
