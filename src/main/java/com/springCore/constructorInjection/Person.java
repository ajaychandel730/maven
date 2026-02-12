package com.springCore.constructorInjection;

import java.util.List;

public class Person {
    private  String name;
    private  int id;
    private Certi certi;
    private  List<Person> list;
    public Person(String name, int id, Certi certi, List<Person> list ){
        this.name = name;
        this.id = id;
        this.certi = certi;
        this.list = list;
    }

    @Override
    public String toString() {
        return this.name + ":" + this.id + "\n" +
                "name:"+this.certi.name + "\n" +
                this.list.toString();
    }
}
