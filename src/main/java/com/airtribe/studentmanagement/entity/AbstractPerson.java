package com.airtribe.studentmanagement.entity;

/**
 * Abstract class demonstrating abstraction in Java.
 * Abstract classes can have both abstract and concrete methods.
 * Cannot be instantiated directly - must be extended.
 */
public abstract class AbstractPerson {
    // Concrete instance variables
    protected String name;
    protected int age;
    
    // Default constructor
    public AbstractPerson() {
        this.name = "Unknown";
        this.age = 0;
    }
    
    // Parameterized constructor
    public AbstractPerson(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    // Concrete methods (have implementation)
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    // Abstract method (must be implemented by subclasses)
    public abstract String getRole();
    
    // Abstract method (must be implemented by subclasses)
    public abstract void performDuty();
    
    // Concrete method that can be overridden
    public String getInfo() {
        return "Name: " + name + ", Age: " + age + ", Role: " + getRole();
    }
}


