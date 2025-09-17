package com.example.service.impl;

import com.example.dao.HelloDao;
import com.example.service.HelloService;

public class HelloServiceImpl implements HelloService {

    private HelloDao helloDao;

    public void setHelloDao(HelloDao helloDao) {
        this.helloDao = helloDao;
    }

    @Override
    public void sayHello() {
        System.out.println("Hello " + helloDao.getHello() + " !");
    }
}