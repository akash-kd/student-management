package com.airtribe.studentmanagement.entity;

/**
 * GraduateStudent class demonstrating multilevel inheritance:
 * Person → Student → GraduateStudent
 * Shows constructor chaining through multiple levels using super()
 */
public class GraduateStudent extends Student {
    // Private attributes demonstrating encapsulation
    private int graduationYear;
    private String thesisTitle;
    private boolean isResearchStudent; // Demonstrating primitive data type (boolean)
    
    // Default constructor with multilevel constructor chaining
    public GraduateStudent() {
        super(); // Calls Student constructor, which calls Person constructor
        this.graduationYear = 0;
        this.thesisTitle = "";
        this.isResearchStudent = false;
    }
    
    // Parameterized constructor with constructor chaining
    public GraduateStudent(String name) {
        super(name); // Calls Student(String name), which calls Person(String name)
        this.graduationYear = 0;
        this.thesisTitle = "";
        this.isResearchStudent = false;
    }
    
    // Parameterized constructor with multiple parameters (constructor overloading)
    public GraduateStudent(String name, String studentId) {
        super(name, studentId); // Constructor chaining using super()
        this.graduationYear = 0;
        this.thesisTitle = "";
        this.isResearchStudent = false;
    }
    
    // Parameterized constructor with all fields
    public GraduateStudent(String name, String studentId, int graduationYear, String thesisTitle, boolean isResearchStudent) {
        super(name, studentId); // Constructor chaining
        this.graduationYear = graduationYear;
        this.thesisTitle = thesisTitle;
        this.isResearchStudent = isResearchStudent;
    }
    
    // Public getter methods (encapsulation)
    public int getGraduationYear() {
        return graduationYear;
    }
    
    public String getThesisTitle() {
        return thesisTitle;
    }
    
    public boolean isResearchStudent() {
        return isResearchStudent;
    }
    
    // Public setter methods (encapsulation)
    public void setGraduationYear(int graduationYear) {
        this.graduationYear = graduationYear;
    }
    
    public void setThesisTitle(String thesisTitle) {
        this.thesisTitle = thesisTitle;
    }
    
    public void setResearchStudent(boolean isResearchStudent) {
        this.isResearchStudent = isResearchStudent;
    }
    
    // Method overriding (runtime polymorphism) with @Override annotation
    @Override
    public String getDisplayInfo() {
        return super.getDisplayInfo() + ", Graduation Year: " + graduationYear + 
               ", Thesis: " + thesisTitle + ", Research Student: " + isResearchStudent;
    }
    
    // Method overloading (compile-time polymorphism)
    public void updateThesis(String thesisTitle) {
        this.thesisTitle = thesisTitle;
    }
    
    public void updateThesis(String thesisTitle, boolean isResearchStudent) {
        this.thesisTitle = thesisTitle;
        this.isResearchStudent = isResearchStudent;
    }
}
