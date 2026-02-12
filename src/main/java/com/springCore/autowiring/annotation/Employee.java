package com.springCore.autowiring.annotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Employee {

    @Autowired
    @Qualifier("address1")
    private Address address;

    public Employee(){
        System.out.println("default cons");
    }

    public  Employee(Address address){
        this.address = address;
        System.out.println("para cons");
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    @Override
    public String toString() {
        System.out.println("to string called");
        return "Employee{" +
                "address=" + address +
                '}';
    }
}
