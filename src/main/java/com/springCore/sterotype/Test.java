package com.springCore.sterotype;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static  void main(String[] args){
        ApplicationContext context = new ClassPathXmlApplicationContext("sterotypeConfig.xml");
        Student s1 = context.getBean("student", Student.class);
        Student s2 = context.getBean("student", Student.class);
        s2.setCity("shimla");
        System.out.println(s1.toString());
    }
}
