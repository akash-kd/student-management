package com.airtribe.studentmanagement.entity;

/**
 * Course class demonstrating encapsulation with private attributes
 * and public getter/setter methods
 */
public class Course {
    // Private attributes demonstrating encapsulation
    private String courseName;
    private String courseCode;
    private Duration duration;
    private int maxStudents;
    private boolean isCompleted;
    private double credits; // Demonstrating primitive data type (double)
    
    // Default constructor
    public Course() {
        this.courseName = "";
        this.courseCode = "";
        this.duration = null;
        this.maxStudents = 0;
        this.isCompleted = false;
        this.credits = 0.0;
    }
    
    // Parameterized constructor
    public Course(String courseName, String courseCode, Duration duration, int maxStudents) {
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.duration = duration;
        this.maxStudents = maxStudents;
        this.isCompleted = false;
        this.credits = 0.0;
    }
    
    // Parameterized constructor with credits (constructor overloading)
    public Course(String courseName, String courseCode, Duration duration, int maxStudents, double credits) {
        this(courseName, courseCode, duration, maxStudents); // Constructor chaining using this()
        this.credits = credits;
    }
    
    // Copy constructor
    public Course(Course other) {
        this.courseName = other.courseName;
        this.courseCode = other.courseCode;
        this.duration = other.duration; // Shallow copy
        this.maxStudents = other.maxStudents;
        this.isCompleted = other.isCompleted;
        this.credits = other.credits;
    }
    
    // Public getter methods (encapsulation)
    public String getCourseName() {
        return courseName;
    }
    
    public String getCourseCode() {
        return courseCode;
    }
    
    public Duration getDuration() {
        return duration;
    }
    
    public int getMaxStudents() {
        return maxStudents;
    }
    
    public boolean isCompleted() {
        return isCompleted;
    }
    
    public double getCredits() {
        return credits;
    }
    
    // Public setter methods (encapsulation)
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
    
    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }
    
    public void setDuration(Duration duration) {
        this.duration = duration;
    }
    
    public void setMaxStudents(int maxStudents) {
        this.maxStudents = maxStudents;
    }
    
    public void setCredits(double credits) {
        this.credits = credits;
    }
    
    public void markAsCompleted() {
        this.isCompleted = true;
    }

    public void markAsNotCompleted() {
        this.isCompleted = false;
    }
    
    // Method overloading (compile-time polymorphism)
    public void updateCourse(String courseName) {
        this.courseName = courseName;
    }
    
    public void updateCourse(String courseName, String courseCode) {
        this.courseName = courseName;
        this.courseCode = courseCode;
    }
}
