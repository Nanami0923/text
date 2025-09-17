package com.example;

import com.example.service.impl.Landlord;
import com.example.service.impl.Proxy;

public class Client {
    public static void main(String[] args) {
        Landlord landlord = new Landlord();
        Proxy proxy = new Proxy(landlord);
        proxy.rent();
    }
}
