package com.example.assignment;

public class Student {
    private String name;
    private Address address;

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    // 打印信息的方法
    public void displayInfo() {
        System.out.println("Student Name: " + name);
        System.out.println("Student City: " + address.getCity());
    }
}