package com.example.dao.impl;

import com.example.dao.HelloDao;
import org.springframework.stereotype.Repository;

@Repository   // 标注 Dao 组件
public class HelloDaoImpl1 implements HelloDao {
    @Override
    public String getHello() {
        return "Spring";
    }
}