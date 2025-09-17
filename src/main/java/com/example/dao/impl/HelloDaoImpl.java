package com.example.dao.impl;

import com.example.dao.HelloDao;

public class HelloDaoImpl implements HelloDao {
    @Override
    public String getHello() {
        return "Spring";
    }
}