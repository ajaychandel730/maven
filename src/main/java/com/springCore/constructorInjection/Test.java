package com.springCore.constructorInjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static  void main(String[] args){
        ApplicationContext context = new ClassPathXmlApplicationContext("ciConfig.xml");
        Additions personA = context.getBean("addition", Additions.class);
        personA.doSum();
    }
}
