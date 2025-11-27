package com.airtribe.studentmanagement.entity;

import java.time.LocalDate;

/**
 * Enrollment class demonstrating encapsulation and relationships
 * between Student and Course entities. Also demonstrates package-private
 * access modifier usage.
 */
public class Enrollment {
    // Private attributes demonstrating encapsulation
    private String enrollmentId;
    private Student student;
    private Course course;
    private LocalDate enrollmentDate;
    private String status; // "ACTIVE", "COMPLETED", "DROPPED"
    private byte semester; // Demonstrating primitive data type (byte)
    private short year; // Demonstrating primitive data type (short)
    
    // Package-private variable (default access modifier)
    // Accessible only within the same package (com.airtribe.studentmanagement.entity)
    String internalNotes;
    
    // Default constructor
    public Enrollment() {
        this.enrollmentId = "";
        this.student = null;
        this.course = null;
        this.enrollmentDate = LocalDate.now();
        this.status = "ACTIVE";
        this.semester = 1;
        this.year = 2024;
        this.internalNotes = "";
    }
    
    // Parameterized constructor
    public Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
        this.enrollmentId = generateEnrollmentId();
        this.enrollmentDate = LocalDate.now();
        this.status = "ACTIVE";
        this.semester = 1;
        this.year = 2024;
        this.internalNotes = "";
    }
    
    // Parameterized constructor with all fields (constructor overloading)
    public Enrollment(Student student, Course course, byte semester, short year) {
        this(student, course); // Constructor chaining using this()
        this.semester = semester;
        this.year = year;
    }
    
    // Copy constructor
    public Enrollment(Enrollment other) {
        this.enrollmentId = other.enrollmentId;
        this.student = other.student; // Shallow copy
        this.course = other.course; // Shallow copy
        this.enrollmentDate = other.enrollmentDate;
        this.status = other.status;
        this.semester = other.semester;
        this.year = other.year;
        this.internalNotes = other.internalNotes;
    }
    
    // Public getter methods (encapsulation)
    public String getEnrollmentId() {
        return enrollmentId;
    }
    
    public Student getStudent() {
        return student;
    }
    
    public Course getCourse() {
        return course;
    }
    
    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }
    
    public String getStatus() {
        return status;
    }
    
    public byte getSemester() {
        return semester;
    }
    
    public short getYear() {
        return year;
    }
    
    // Package-private getter (default access modifier)
    String getInternalNotes() {
        return internalNotes;
    }
    
    // Public setter methods (encapsulation)
    public void setStudent(Student student) {
        this.student = student;
    }
    
    public void setCourse(Course course) {
        this.course = course;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public void setSemester(byte semester) {
        this.semester = semester;
    }
    
    public void setYear(short year) {
        this.year = year;
    }
    
    // Package-private setter (default access modifier)
    void setInternalNotes(String notes) {
        this.internalNotes = notes;
    }
    
    // Method overloading (compile-time polymorphism)
    public void updateStatus(String status) {
        this.status = status;
    }
    
    public void updateStatus(String status, LocalDate date) {
        this.status = status;
        this.enrollmentDate = date;
    }
    
    // Private helper method
    private String generateEnrollmentId() {
        if (student != null && course != null) {
            return student.getStudentId() + "-" + course.getCourseCode() + "-" + System.currentTimeMillis();
        }
        return "ENR-" + System.currentTimeMillis();
    }
    
    @Override
    public String toString() {
        return "Enrollment{" +
                "enrollmentId='" + enrollmentId + '\'' +
                ", studentId=" + (student != null ? student.getStudentId() : "null") +
                ", courseCode=" + (course != null ? course.getCourseCode() : "null") +
                ", status='" + status + '\'' +
                ", semester=" + semester +
                ", year=" + year +
                '}';
    }
}
