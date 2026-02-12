package com.springCore.ref;

public class B {
    private int y;

    public B(){
        System.out.println("B constructor");
    }
    public B(int y) {
        this.y = y;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
}
