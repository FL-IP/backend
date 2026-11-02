package com.exmple.fiip_backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration // 설정 클래스
public class PasswordConfig {

    @Bean // 만든 객체를 Spring이 관리하도록 등록
    public PasswordEncoder passwordEncoder() {
        // 암호와 도구
        return new BCryptPasswordEncoder();
    }
}