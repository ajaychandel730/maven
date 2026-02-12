package com.springCoreCollection;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Properties;

public class Emp {
    private  String name;
    private List<String> phones;
    private HashSet<String> addresses;
    private HashMap<String, String> courses;
    private Properties props;

    public Properties getProps() {
        return props;
    }

    public void setProps(Properties props) {
        this.props = props;
    }

    public Emp(){
        System.out.println("Emp constructor called");
    }
    public Emp(String name, Properties props, List<String> phones, HashSet<String> address, HashMap<String, String> courses) {
        this.name = name;
        this.props = props;
        this.phones = phones;
        this.addresses = address;
        this.courses = courses;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getPhones() {
        return phones;
    }

    public void setPhones(List<String> phones) {
        this.phones = phones;
    }

    public HashSet<String> getAddresses() {
        return addresses;
    }

    public void setAddresses(HashSet<String> address) {
        this.addresses = address;
    }

    public HashMap<String, String> getCourses() {
        return courses;
    }

    public void setCourses(HashMap<String, String> courses) {
        this.courses = courses;
    }

    @Override
    public String toString() {
        return "Emp{" +
                "name='" + name + '\'' +
                ", phones=" + phones +
                ", addresses=" + addresses +
                ", courses=" + courses +
                ", props=" + props +
                '}';
    }
}
