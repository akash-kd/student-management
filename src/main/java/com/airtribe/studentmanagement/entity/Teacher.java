package com.airtribe.studentmanagement.entity;

/**
 * Teacher class demonstrating:
 * 1. Implementation of abstract class (AbstractPerson)
 * 2. Implementation of multiple interfaces (Printable, Identifiable)
 * 3. Multiple interface implementation solves the "diamond problem"
 *    (Java doesn't allow multiple inheritance for classes, but allows
 *     multiple interface implementation)
 */
public class Teacher extends AbstractPerson implements Printable, Identifiable {
    private String teacherId;
    private String department;
    private long employeeNumber; // Demonstrating primitive data type (long)
    
    // Default constructor
    public Teacher() {
        super();
        this.teacherId = "";
        this.department = "";
        this.employeeNumber = 0L;
    }
    
    // Parameterized constructor
    public Teacher(String name, int age, String teacherId, String department) {
        super(name, age);
        this.teacherId = teacherId;
        this.department = department;
        this.employeeNumber = 0L;
    }
    
    // Parameterized constructor with all fields
    public Teacher(String name, int age, String teacherId, String department, long employeeNumber) {
        super(name, age);
        this.teacherId = teacherId;
        this.department = department;
        this.employeeNumber = employeeNumber;
    }
    
    // Copy constructor
    public Teacher(Teacher other) {
        super(other.name, other.age);
        this.teacherId = other.teacherId;
        this.department = other.department;
        this.employeeNumber = other.employeeNumber;
    }
    
    // Getters and setters
    public String getTeacherId() {
        return teacherId;
    }
    
    public void setTeacherId(String teacherId) {
        this.teacherId = teacherId;
    }
    
    public String getDepartment() {
        return department;
    }
    
    public void setDepartment(String department) {
        this.department = department;
    }
    
    public long getEmployeeNumber() {
        return employeeNumber;
    }
    
    public void setEmployeeNumber(long employeeNumber) {
        this.employeeNumber = employeeNumber;
    }
    
    // Implementation of abstract method from AbstractPerson
    @Override
    public String getRole() {
        return "Teacher";
    }
    
    // Implementation of abstract method from AbstractPerson
    @Override
    public void performDuty() {
        System.out.println(name + " is teaching in the " + department + " department.");
    }
    
    // Implementation of interface method from Printable
    @Override
    public void print() {
        System.out.println("Teacher: " + name + " (ID: " + teacherId + ")");
    }
    
    // Implementation of interface method from Printable
    @Override
    public String getPrintableContent() {
        return "Teacher - Name: " + name + ", Department: " + department + ", ID: " + teacherId;
    }
    
    // Implementation of interface method from Identifiable
    @Override
    public String getId() {
        return teacherId;
    }
    
    // Overriding default method from Printable interface (optional)
    @Override
    public void printFormatted() {
        System.out.println("=== TEACHER INFORMATION ===");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("ID: " + teacherId);
        System.out.println("Department: " + department);
        System.out.println("Employee #: " + employeeNumber);
        System.out.println("===========================");
    }
}


