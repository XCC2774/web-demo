package com.qskj.vnpay;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 单体项目启动入口
 */
@MapperScan("com.qskj.vnpay.mapper")
@SpringBootApplication
public class WebDemoApplication {

    /**
     * 启动 Spring Boot 应用
     *
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        SpringApplication.run(WebDemoApplication.class, args);
    }
}
