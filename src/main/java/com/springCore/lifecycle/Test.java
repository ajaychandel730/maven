package com.springCore.lifecycle;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static  void main(String[] args){
        AbstractApplicationContext context = new ClassPathXmlApplicationContext("lifecycleConfig.xml");
        Car c1 = context.getBean("car", Car.class);
        System.out.println(c1.toString());
        context.registerShutdownHook();
    }
}
