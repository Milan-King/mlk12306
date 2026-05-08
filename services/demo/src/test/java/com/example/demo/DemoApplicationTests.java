package com.example.demo;

import com.milanking.mlk12306.demospringbootstarter.ServiceBean;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DemoApplicationTests {

    @Resource
    private ServiceBean serviceBean;
    @Test
    void contextLoads() {
        System.out.println(serviceBean.sayHello("MilanKing"));
    }

}
