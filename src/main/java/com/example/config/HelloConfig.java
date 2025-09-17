package com.example.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan("com.example")      // 扫描组件
@PropertySource("classpath:application.properties")  // 加载常量
public class HelloConfig {
}