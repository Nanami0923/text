package com.example.service.impl;

import com.example.dao.HelloDao;
import com.example.service.HelloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class HelloServiceImpl1 implements HelloService {

    @Autowired
    private HelloDao helloDao;

    @Value("Hello ${app.word:Spring} !")
    private String greeting;

    @Override
    public void sayHello() {
        System.out.println(greeting + " from " + helloDao.getHello());
    }
}