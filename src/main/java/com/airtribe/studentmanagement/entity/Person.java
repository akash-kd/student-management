package com.airtribe.studentmanagement.entity;

/**
 * Person class demonstrating encapsulation with private attributes
 * and public getter/setter methods. This is the base class in the
 * inheritance hierarchy: Person → Student → GraduateStudent
 */
public class Person {
    // Private attributes demonstrating encapsulation and data hiding
    private String name;
    private int age; // Demonstrating additional primitive data type
    protected String email; // Protected access modifier for inheritance
    
    // Default constructor
    public Person() {
        this.name = "Unknown";
        this.age = 0;
        this.email = "";
    }
    
    // Parameterized constructor
    public Person(String name) {
        this.name = name;
        this.age = 0;
        this.email = "";
    }
    
    // Parameterized constructor with multiple parameters (constructor overloading)
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
        this.email = "";
    }
    
    // Copy constructor
    public Person(Person other) {
        this.name = other.name;
        this.age = other.age;
        this.email = other.email;
    }

    // Public getter methods (encapsulation)
    public String getName() {
        return this.name;
    }
    
    public int getAge() {
        return this.age;
    }
    
    public String getEmail() {
        return this.email;
    }
    
    // Public setter methods (encapsulation)
    public void setName(String name) {
        this.name = name;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    // Method to be overridden in subclasses (demonstrating polymorphism)
    public String getDisplayInfo() {
        return "Name: " + name + ", Age: " + age;
    }
    
    // Method demonstrating method overloading (compile-time polymorphism)
    public void displayInfo() {
        System.out.println(getDisplayInfo());
    }
    
    public void displayInfo(boolean includeEmail) {
        if (includeEmail) {
            System.out.println(getDisplayInfo() + ", Email: " + email);
        } else {
            displayInfo();
        }
    }
}
