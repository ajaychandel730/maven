package com.springCoreCollection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static  void main(String[] args){
        ApplicationContext context = new ClassPathXmlApplicationContext("collectionConfig.xml");
        Emp e1 = context.getBean("Emp1", Emp.class);
        System.out.println(e1.toString());
    }
}
