package com.example.service.impl;

import com.example.service.Rent;

public class Proxy implements Rent {
    private Landlord landlord;

    public Proxy(Landlord landlord) {
        this.landlord = landlord;
    }

    @Override
    public void rent() {
        System.out.println("中介：帮客户找房源");
        landlord.rent();
        System.out.println("中介：收取中介服务费");
    }
}
