package com.airtribe.studentmanagement.service;

import com.airtribe.studentmanagement.entity.Course;
import com.airtribe.studentmanagement.entity.Duration;
import com.airtribe.studentmanagement.util.InputUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * CourseService class demonstrating CRUD operations for courses
 * Uses ArrayList for dynamic data management
 */
public class CourseService {
    // Using ArrayList for maintaining order and dynamic data management
    private ArrayList<Course> activeCourses = new ArrayList<>();
    private ArrayList<Course> completedCourses = new ArrayList<>();
    private ArrayList<Course> allCourses = new ArrayList<>();
    
    /**
     * CREATE operation - Add a new course
     */
    public boolean addCourse(Course course) {
        if (course == null) {
            return false;
        }
        
        // Check if course code already exists
        if (getCourseByCode(course.getCourseCode()) != null) {
            return false; // Course with this code already exists
        }
        
        activeCourses.add(course);
        allCourses.add(course);
        return true;
    }
    
    /**
     * READ operation - Get all active courses
     */
    public ArrayList<Course> getActiveCourses() {
        return new ArrayList<>(activeCourses);
    }
    
    /**
     * READ operation - Get all completed courses
     */
    public ArrayList<Course> getCompletedCourses() {
        return new ArrayList<>(completedCourses);
    }
    
    /**
     * READ operation - Get all courses
     */
    public ArrayList<Course> getAllCourses() {
        return new ArrayList<>(allCourses);
    }
    
    /**
     * READ operation - Get course by course code
     */
    public Course getCourseByCode(String courseCode) {
        return allCourses.stream()
                .filter(course -> course.getCourseCode().equals(courseCode))
                .findFirst()
                .orElse(null);
    }
    
    /**
     * SEARCH operation - Search courses by name (case-insensitive partial match)
     */
    public List<Course> searchCoursesByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return new ArrayList<>();
        }
        
        String searchName = name.toLowerCase().trim();
        return allCourses.stream()
                .filter(course -> course.getCourseName().toLowerCase().contains(searchName))
                .collect(Collectors.toList());
    }
    
    /**
     * UPDATE operation - Mark course as completed
     */
    public boolean markCourseAsCompleted(Course course) {
        if (course == null) {
            return false;
        }
        
        if (activeCourses.remove(course)) {
            course.markAsCompleted();
            completedCourses.add(course);
            return true;
        }
        return false;
    }
    
    /**
     * UPDATE operation - Mark course as completed by course code
     */
    public boolean markCourseAsCompleted(String courseCode) {
        Course course = getCourseByCode(courseCode);
        if (course != null) {
            return markCourseAsCompleted(course);
        }
        return false;
    }
    
    /**
     * UPDATE operation - Mark course as not completed
     */
    public boolean markCourseAsNotCompleted(Course course) {
        if (course == null) {
            return false;
        }
        
        if (completedCourses.remove(course)) {
            course.markAsNotCompleted();
            activeCourses.add(course);
            return true;
        }
        return false;
    }
    
    /**
     * UPDATE operation - Update course information
     */
    public boolean updateCourse(String courseCode, Course updatedCourse) {
        Course existingCourse = getCourseByCode(courseCode);
        if (existingCourse == null) {
            return false;
        }
        
        // Remove old course
        activeCourses.remove(existingCourse);
        completedCourses.remove(existingCourse);
        allCourses.remove(existingCourse);
        
        // Add updated course
        if (updatedCourse.isCompleted()) {
            completedCourses.add(updatedCourse);
        } else {
            activeCourses.add(updatedCourse);
        }
        allCourses.add(updatedCourse);
        
        return true;
    }
    
    /**
     * DELETE operation - Delete course by course code
     */
    public boolean deleteCourse(String courseCode) {
        Course course = getCourseByCode(courseCode);
        if (course != null) {
            activeCourses.remove(course);
            completedCourses.remove(course);
            allCourses.remove(course);
            return true;
        }
        return false;
    }
    
    /**
     * Get total number of courses
     */
    public int getTotalCourses() {
        return allCourses.size();
    }
    
    /**
     * Get number of active courses
     */
    public int getActiveCoursesCount() {
        return activeCourses.size();
    }
    
    /**
     * Get number of completed courses
     */
    public int getCompletedCoursesCount() {
        return completedCourses.size();
    }
    
    /**
     * Course management menu
     */
    public void courseMenu() {
        boolean back = false;
        
        while (!back) {
            System.out.println("\n--- Course Management ---");
            System.out.println("1. Add Course");
            System.out.println("2. View All Courses");
            System.out.println("3. View Active Courses");
            System.out.println("4. View Completed Courses");
            System.out.println("5. Search Course by Code");
            System.out.println("6. Search Course by Name");
            System.out.println("7. Mark Course as Completed");
            System.out.println("8. Delete Course");
            System.out.println("9. Back to Main Menu");
            
            int choice = InputUtil.getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addCourse();
                    break;
                case 2:
                    viewAllCourses();
                    break;
                case 3:
                    viewActiveCourses();
                    break;
                case 4:
                    viewCompletedCourses();
                    break;
                case 5:
                    searchCourseByCode();
                    break;
                case 6:
                    searchCourseByName();
                    break;
                case 7:
                    markCourseCompleted();
                    break;
                case 8:
                    deleteCourse();
                    break;
                case 9:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
    
    /**
     * Add a course
     */
    public void addCourse() {
        System.out.println("\n--- Add Course ---");
        String courseName = InputUtil.getStringInput("Enter course name: ");
        String courseCode = InputUtil.getStringInput("Enter course code: ");
        
        if (getCourseByCode(courseCode) != null) {
            System.out.println("Course with code " + courseCode + " already exists!");
            return;
        }
        
        int months = InputUtil.getIntInput("Enter duration in months: ");
        int days = InputUtil.getIntInput("Enter duration in days: ");
        Duration duration = new Duration(months, days);
        
        int maxStudents = InputUtil.getIntInput("Enter maximum students: ");
        double credits = InputUtil.getDoubleInput("Enter credits: ");
        
        Course course = new Course(courseName, courseCode, duration, maxStudents, credits);
        
        if (addCourse(course)) {
            System.out.println("Course added successfully!");
        } else {
            System.out.println("Failed to add course!");
        }
    }
    
    /**
     * View all courses
     */
    public void viewAllCourses() {
        System.out.println("\n--- All Courses ---");
        List<Course> courses = getAllCourses();
        
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
        } else {
            System.out.println("Total courses: " + courses.size());
            for (int i = 0; i < courses.size(); i++) {
                Course course = courses.get(i);
                System.out.println((i + 1) + ". " + course.getCourseCode() + " - " + 
                    course.getCourseName() + " (" + (course.isCompleted() ? "Completed" : "Active") + ")");
            }
        }
    }
    
    /**
     * View active courses
     */
    public void viewActiveCourses() {
        System.out.println("\n--- Active Courses ---");
        List<Course> courses = getActiveCourses();
        
        if (courses.isEmpty()) {
            System.out.println("No active courses found.");
        } else {
            System.out.println("Total active courses: " + courses.size());
            for (int i = 0; i < courses.size(); i++) {
                Course course = courses.get(i);
                System.out.println((i + 1) + ". " + course.getCourseCode() + " - " + course.getCourseName());
            }
        }
    }
    
    /**
     * View completed courses
     */
    public void viewCompletedCourses() {
        System.out.println("\n--- Completed Courses ---");
        List<Course> courses = getCompletedCourses();
        
        if (courses.isEmpty()) {
            System.out.println("No completed courses found.");
        } else {
            System.out.println("Total completed courses: " + courses.size());
            for (int i = 0; i < courses.size(); i++) {
                Course course = courses.get(i);
                System.out.println((i + 1) + ". " + course.getCourseCode() + " - " + course.getCourseName());
            }
        }
    }
    
    /**
     * Search course by code
     */
    public void searchCourseByCode() {
        System.out.println("\n--- Search Course by Code ---");
        String courseCode = InputUtil.getStringInput("Enter course code: ");
        
        Course course = getCourseByCode(courseCode);
        
        if (course != null) {
            System.out.println("Course found:");
            System.out.println("Code: " + course.getCourseCode());
            System.out.println("Name: " + course.getCourseName());
            System.out.println("Credits: " + course.getCredits());
            System.out.println("Status: " + (course.isCompleted() ? "Completed" : "Active"));
        } else {
            System.out.println("Course not found!");
        }
    }
    
    /**
     * Search course by name
     */
    public void searchCourseByName() {
        System.out.println("\n--- Search Course by Name ---");
        String name = InputUtil.getStringInput("Enter course name (or partial name): ");
        
        List<Course> courses = searchCoursesByName(name);
        
        if (courses.isEmpty()) {
            System.out.println("No courses found with name containing: " + name);
        } else {
            System.out.println("Found " + courses.size() + " course(s):");
            for (int i = 0; i < courses.size(); i++) {
                Course course = courses.get(i);
                System.out.println((i + 1) + ". " + course.getCourseCode() + " - " + course.getCourseName());
            }
        }
    }
    
    /**
     * Mark course as completed
     */
    public void markCourseCompleted() {
        System.out.println("\n--- Mark Course as Completed ---");
        String courseCode = InputUtil.getStringInput("Enter course code: ");
        
        if (markCourseAsCompleted(courseCode)) {
            System.out.println("Course marked as completed!");
        } else {
            System.out.println("Course not found or already completed!");
        }
    }
    
    /**
     * Delete course
     */
    public void deleteCourse() {
        System.out.println("\n--- Delete Course ---");
        String courseCode = InputUtil.getStringInput("Enter course code to delete: ");
        
        if (this.deleteCourse(courseCode)) {
            System.out.println("Course deleted successfully!");
        } else {
            System.out.println("Course not found!");
        }
    }
    
}
