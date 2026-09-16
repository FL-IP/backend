package com.exmple.fiip_backend;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;


public class TestClass {

    @PostConstruct
    public void test1() {
        System.out.println("빈 생성");
    }

    public void hello() {
        System.out.println("Hello Bean!");
    }

    @PreDestroy
    public void test2() {
        System.out.println("빈 소멸");
    }
}
