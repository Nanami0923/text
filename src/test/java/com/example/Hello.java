package com.example;

import com.example.service.HelloService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Hello {
    public static void main(String[] args) {
        // 启动 IoC 容器
        ApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");

        HelloService service = ctx.getBean("HelloService", HelloService.class);
        service.sayHello();
    }
}