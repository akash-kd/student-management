package com.airtribe.studentmanagement.entity;

/**
 * Student class demonstrating single inheritance from Person.
 * Shows constructor chaining using super() and method overriding.
 * Also implements interfaces to demonstrate multiple interface implementation.
 */
public class Student extends Person implements Printable, Identifiable {
    // Private attributes demonstrating encapsulation
    private String studentId;

    public Student() {
        super();
    }

    // Parameterized constructor with constructor chaining
    public Student(String name) {
        super(name); // Calling parent parameterized constructor using super()
        this.studentId = "";
    }
    
    // Parameterized constructor with multiple parameters (constructor overloading)
    public Student(String name, String studentId) {
        super(name); // Constructor chaining
        this.studentId = studentId;
    }

    // Public getter methods (encapsulation)
    public String getStudentId() {
        return studentId;
    }

    // Method overriding (runtime polymorphism) with @Override annotation
    @Override
    public String getDisplayInfo() {
        return super.getDisplayInfo() + ", Student ID: " + studentId;
    }

    // Implementation of interface method from Printable
    @Override
    public void print() {
        System.out.println("Student: " + getName() + " ID: " + studentId );
    }
    
    // Implementation of interface method from Printable
    @Override
    public String getPrintableContent() {
        return "Student - Name: " + getName() + ", ID: " + studentId;
    }
    
    // Implementation of interface method from Identifiable
    @Override
    public String getId() {
        return studentId;
    }
}
