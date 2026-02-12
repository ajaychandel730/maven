package com.springCore.lifecycle;

public class Samosa {
    private  double price;

    public void Samosa(){
        System.out.println("samosa constructor called.");
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        System.out.println("setting property");
        this.price = price;
    }

    @Override
    public String toString() {
        return "Samosa{" +
                "price=" + price +
                '}';
    }

    public void init(){
        System.out.println("init samosa");
    }

    public  void destroy(){
        System.out.println("destroy samosa");
    }
}
