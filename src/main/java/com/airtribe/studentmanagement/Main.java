package com.airtribe.studentmanagement;

import com.airtribe.studentmanagement.entity.*;
import com.airtribe.studentmanagement.service.*;
import com.airtribe.studentmanagement.util.InputUtil;

import java.util.List;

/**
 * Main class demonstrating:
 * 1. Menu-driven console interface
 * 2. CRUD operations
 * 3. Search functionality
 * 4. Integration of all OOP concepts
 * 5. Proper package usage and imports
 */
public class Main {
    private static final StudentService studentService = new StudentService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService = new EnrollmentService();
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  Student Management System");
        System.out.println("========================================\n");

        // Set service references for EnrollmentService
        enrollmentService.setStudentService(studentService);
        enrollmentService.setCourseService(courseService);
        
        // Run the main menu
        runMainMenu();
    }
    
    /**
     * Main menu-driven interface
     */
    private static void runMainMenu() {
        boolean running = true;
        
        while (running) {
            displayMainMenu();
            int choice = InputUtil.getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    studentService.studentMenu();
                    break;
                case 2:
                    courseService.courseMenu();
                    break;
                case 3:
                    enrollmentService.enrollmentMenu();
                    break;
                case 4:
                    viewReports();
                    break;
                case 5:
                    running = false;
                    System.out.println("Thank you for using Student Management System!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    /**
     * Display main menu options
     */
    private static void displayMainMenu() {
        System.out.println("\n========================================");
        System.out.println("         MAIN MENU");
        System.out.println("========================================");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("4. View Reports");
        System.out.println("5. Exit");
        System.out.println("========================================");
    }
    
    /**
     * View reports
     */
    private static void viewReports() {
        System.out.println("\n--- Reports ---");
        System.out.println("Total Students: " + studentService.getTotalStudents());
        System.out.println("Total Courses: " + courseService.getTotalCourses());
        System.out.println("  - Active: " + courseService.getActiveCoursesCount());
        System.out.println("  - Completed: " + courseService.getCompletedCoursesCount());
        System.out.println("Total Enrollments: " + enrollmentService.getTotalEnrollments());
        System.out.println("Active Enrollments: " + enrollmentService.getActiveEnrollmentsCount());
    }
}
