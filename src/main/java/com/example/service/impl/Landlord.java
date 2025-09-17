package com.example.service.impl;

import com.example.service.Rent;

public class Landlord implements Rent {
    @Override
    public void rent() {
        System.out.println("房东：出租房子");
    }
}
