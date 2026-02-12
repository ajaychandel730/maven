package com.springCore.autowiring;

public class Employee {
    private  Address address;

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
        System.out.println("to string called 1");
        return "Employee{" +
                "address=" + address +
                '}';
    }
}
