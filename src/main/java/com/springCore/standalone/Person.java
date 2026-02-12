package com.springCore.standalone;

import java.util.ArrayList;
import java.util.List;

public class Person {
    private ArrayList<String> friends;

    public void person(){}
    public ArrayList<String> getFriends() {
        return friends;
    }

    public void setFriends(ArrayList<String> friends) {
        this.friends = friends;
    }

    @Override
    public String toString() {
        return "Person{" +
                "friends=" + friends +
                '}';
    }
}
