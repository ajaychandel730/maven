package com.springCore.constructorInjection;

public class Certi {
    String name;
    public Certi(String name){
        this.name = name;
    }

    @Override
    public String toString() {
        return this.name + "";
    }
}
