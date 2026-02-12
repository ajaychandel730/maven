package com.springCore.ref;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static  void main(String[] args){
        ApplicationContext context = new ClassPathXmlApplicationContext("refConfig.xml");
        A obj = context.getBean("Aref", A.class);
        System.out.println(obj.getX());
        System.out.println(obj.getObj().getY());
    }
}
