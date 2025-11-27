package com.airtribe.studentmanagement.service;

import com.airtribe.studentmanagement.entity.Enrollment;
import com.airtribe.studentmanagement.entity.Student;
import com.airtribe.studentmanagement.entity.Course;
import com.airtribe.studentmanagement.util.InputUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * EnrollmentService class demonstrating CRUD operations for enrollments
 * Uses ArrayList for dynamic data management
 */
public class EnrollmentService {
    // Using ArrayList for maintaining order and dynamic data management
    private ArrayList<Enrollment> enrollments = new ArrayList<>();
    
    // References to other services for lookups
    private StudentService studentService;
    private CourseService courseService;
    
    /**
     * Set student service reference
     */
    public void setStudentService(StudentService studentService) {
        this.studentService = studentService;
    }
    
    /**
     * Set course service reference
     */
    public void setCourseService(CourseService courseService) {
        this.courseService = courseService;
    }
    
    /**
     * CREATE operation - Enroll a student in a course
     */
    public boolean enrollStudent(Student student, Course course) {
        if (student == null || course == null) {
            return false;
        }
        
        // Check if already enrolled
        if (isEnrolled(student.getStudentId(), course.getCourseCode())) {
            return false;
        }
        
        Enrollment enrollment = new Enrollment(student, course);
        enrollments.add(enrollment);
        return true;
    }
    
    /**
     * CREATE operation - Enroll a student in a course with semester and year
     */
    public boolean enrollStudent(Student student, Course course, byte semester, short year) {
        if (student == null || course == null) {
            return false;
        }
        
        // Check if already enrolled
        if (isEnrolled(student.getStudentId(), course.getCourseCode())) {
            return false;
        }
        
        Enrollment enrollment = new Enrollment(student, course, semester, year);
        enrollments.add(enrollment);
        return true;
    }
    
    /**
     * READ operation - Get all enrollments
     */
    public ArrayList<Enrollment> getAllEnrollments() {
        return new ArrayList<>(enrollments);
    }
    
    /**
     * READ operation - Get enrollments by student ID
     */
    public List<Enrollment> getEnrollmentsByStudentId(String studentId) {
        return enrollments.stream()
                .filter(enrollment -> enrollment.getStudent() != null && 
                        enrollment.getStudent().getStudentId().equals(studentId))
                .collect(Collectors.toList());
    }
    
    /**
     * READ operation - Get enrollments by course code
     */
    public List<Enrollment> getEnrollmentsByCourseCode(String courseCode) {
        return enrollments.stream()
                .filter(enrollment -> enrollment.getCourse() != null && 
                        enrollment.getCourse().getCourseCode().equals(courseCode))
                .collect(Collectors.toList());
    }
    
    /**
     * READ operation - Get enrollment by enrollment ID
     */
    public Enrollment getEnrollmentById(String enrollmentId) {
        return enrollments.stream()
                .filter(enrollment -> enrollment.getEnrollmentId().equals(enrollmentId))
                .findFirst()
                .orElse(null);
    }
    
    /**
     * SEARCH operation - Check if student is enrolled in a course
     */
    public boolean isEnrolled(String studentId, String courseCode) {
        return enrollments.stream()
                .anyMatch(enrollment -> 
                    enrollment.getStudent() != null && 
                    enrollment.getCourse() != null &&
                    enrollment.getStudent().getStudentId().equals(studentId) &&
                    enrollment.getCourse().getCourseCode().equals(courseCode) &&
                    enrollment.getStatus().equals("ACTIVE"));
    }
    
    /**
     * UPDATE operation - Update enrollment status
     */
    public boolean updateEnrollmentStatus(String enrollmentId, String status) {
        Enrollment enrollment = getEnrollmentById(enrollmentId);
        if (enrollment != null) {
            enrollment.setStatus(status);
            return true;
        }
        return false;
    }
    
    /**
     * UPDATE operation - Drop enrollment (mark as DROPPED)
     */
    public boolean dropEnrollment(String studentId, String courseCode) {
        Enrollment enrollment = enrollments.stream()
                .filter(e -> e.getStudent() != null && 
                        e.getCourse() != null &&
                        e.getStudent().getStudentId().equals(studentId) &&
                        e.getCourse().getCourseCode().equals(courseCode) &&
                        e.getStatus().equals("ACTIVE"))
                .findFirst()
                .orElse(null);
        
        if (enrollment != null) {
            enrollment.setStatus("DROPPED");
            return true;
        }
        return false;
    }
    
    /**
     * DELETE operation - Remove enrollment completely
     */
    public boolean removeEnrollment(String enrollmentId) {
        Enrollment enrollment = getEnrollmentById(enrollmentId);
        if (enrollment != null) {
            enrollments.remove(enrollment);
            return true;
        }
        return false;
    }
    
    /**
     * Get total number of enrollments
     */
    public int getTotalEnrollments() {
        return enrollments.size();
    }
    
    /**
     * Get active enrollments count
     */
    public long getActiveEnrollmentsCount() {
        return enrollments.stream()
                .filter(e -> e.getStatus().equals("ACTIVE"))
                .count();
    }
    
    /**
     * Enrollment management menu
     */
    public void enrollmentMenu() {
        boolean back = false;
        
        while (!back) {
            System.out.println("\n--- Enrollment Management ---");
            System.out.println("1. Enroll Student in Course");
            System.out.println("2. View All Enrollments");
            System.out.println("3. View Enrollments by Student");
            System.out.println("4. View Enrollments by Course");
            System.out.println("5. Drop Enrollment");
            System.out.println("6. Back to Main Menu");
            
            int choice = InputUtil.getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    enrollStudent();
                    break;
                case 2:
                    viewAllEnrollments();
                    break;
                case 3:
                    viewEnrollmentsByStudent();
                    break;
                case 4:
                    viewEnrollmentsByCourse();
                    break;
                case 5:
                    dropEnrollment();
                    break;
                case 6:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
    
    /**
     * Enroll student in course
     */
    public void enrollStudent() {
        System.out.println("\n--- Enroll Student in Course ---");
        String studentId = InputUtil.getStringInput("Enter student ID: ");
        String courseCode = InputUtil.getStringInput("Enter course code: ");
        
        if (studentService == null || courseService == null) {
            System.out.println("Error: StudentService or CourseService not initialized!");
            return;
        }
        
        Student student = studentService.getStudentById(studentId);
        Course course = courseService.getCourseByCode(courseCode);
        
        if (student == null) {
            System.out.println("Student not found!");
            return;
        }
        
        if (course == null) {
            System.out.println("Course not found!");
            return;
        }
        
        if (isEnrolled(studentId, courseCode)) {
            System.out.println("Student is already enrolled in this course!");
            return;
        }
        
        byte semester = (byte) InputUtil.getIntInput("Enter semester: ");
        short year = (short) InputUtil.getIntInput("Enter year: ");
        
        if (enrollStudent(student, course, semester, year)) {
            System.out.println("Student enrolled successfully!");
        } else {
            System.out.println("Failed to enroll student!");
        }
    }
    
    /**
     * View all enrollments
     */
    public void viewAllEnrollments() {
        System.out.println("\n--- All Enrollments ---");
        List<Enrollment> enrollments = getAllEnrollments();
        
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found.");
        } else {
            System.out.println("Total enrollments: " + enrollments.size());
            for (int i = 0; i < enrollments.size(); i++) {
                Enrollment enrollment = enrollments.get(i);
                System.out.println((i + 1) + ". " + enrollment.toString());
            }
        }
    }
    
    /**
     * View enrollments by student
     */
    public void viewEnrollmentsByStudent() {
        System.out.println("\n--- Enrollments by Student ---");
        String studentId = InputUtil.getStringInput("Enter student ID: ");
        
        List<Enrollment> enrollments = getEnrollmentsByStudentId(studentId);
        
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found for student: " + studentId);
        } else {
            System.out.println("Found " + enrollments.size() + " enrollment(s):");
            for (int i = 0; i < enrollments.size(); i++) {
                Enrollment enrollment = enrollments.get(i);
                System.out.println((i + 1) + ". " + enrollment.toString());
            }
        }
    }
    
    /**
     * View enrollments by course
     */
    public void viewEnrollmentsByCourse() {
        System.out.println("\n--- Enrollments by Course ---");
        String courseCode = InputUtil.getStringInput("Enter course code: ");
        
        List<Enrollment> enrollments = getEnrollmentsByCourseCode(courseCode);
        
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found for course: " + courseCode);
        } else {
            System.out.println("Found " + enrollments.size() + " enrollment(s):");
            for (int i = 0; i < enrollments.size(); i++) {
                Enrollment enrollment = enrollments.get(i);
                System.out.println((i + 1) + ". " + enrollment.toString());
            }
        }
    }
    
    /**
     * Drop enrollment
     */
    public void dropEnrollment() {
        System.out.println("\n--- Drop Enrollment ---");
        String studentId = InputUtil.getStringInput("Enter student ID: ");
        String courseCode = InputUtil.getStringInput("Enter course code: ");
        
        if (dropEnrollment(studentId, courseCode)) {
            System.out.println("Enrollment dropped successfully!");
        } else {
            System.out.println("Active enrollment not found!");
        }
    }
    
}

