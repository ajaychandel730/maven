package com.springCore.constructorInjection;

public class Additions {
    private int a;
    private int b;

    public Additions(int a, int b){
         this.a = a;
         this.b = b;
        System.out.println("a:" + a + " b:" + b);
        System.out.println("constructor : int a, int b");
    }
    public Additions(double a, double b){
        this.a = (int) a;
        this.b = (int) b;

        System.out.println("constructor : double a, double b");
    }

    public void doSum(){
        System.out.println("sum:"+ (this.a + this.b));
    }

}
