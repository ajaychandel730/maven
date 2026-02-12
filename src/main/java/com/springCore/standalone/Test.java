package com.springCore.standalone;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static  void main(String[] args){
        ApplicationContext context = new ClassPathXmlApplicationContext("standaloneConfig.xml");
        Person p1 = context.getBean("person", Person.class);
        System.out.println(p1.getFriends().getClass().getName());
        for(String name : p1.getFriends()){
            System.out.println(name);
        }
    }
}
