package com.springCore.lifecycle;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

public class Car {
    private double price;

    public void Car(){
        System.out.println("car constructor called");
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Car{" +
                "price=" + price +
                '}';
    }

    @PostConstruct
    public void init(){
        System.out.println("car init");
    }

    @PreDestroy
    public void destroy(){
        System.out.println("car destroy");
    }
}
