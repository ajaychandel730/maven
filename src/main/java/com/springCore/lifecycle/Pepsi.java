package com.springCore.lifecycle;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class Pepsi implements InitializingBean, DisposableBean {
    private double price;
    public Pepsi(){

    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }


    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("pepsi ready");
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("destroy pepsi");
    }
}
