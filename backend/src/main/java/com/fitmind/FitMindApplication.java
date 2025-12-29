package com.fitmind;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@MapperScan("com.fitmind.dao")
@EnableCaching
public class FitMindApplication {

    public static void main(String[] args) {
        SpringApplication.run(FitMindApplication.class, args);
    }

}