package com.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        System.out.println("hello");
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        Student st = context.getBean("Student1", Student.class);
        System.out.println(st.toString());
    }
}