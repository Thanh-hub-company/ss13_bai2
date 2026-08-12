package com.example.demo.Model;

public class Employee {
    private long id;
    private String fullName;
    private String salary;

    public Employee() {}

    public Employee(long id, String fullName, String salary) {
        this.id = id;
        this.fullName = fullName;
        this.salary = salary;
    }

    public long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getSalary() {
        return salary;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }
}
