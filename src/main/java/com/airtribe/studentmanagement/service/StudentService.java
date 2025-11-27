package com.airtribe.studentmanagement.service;

import com.airtribe.studentmanagement.entity.Student;
import com.airtribe.studentmanagement.entity.GraduateStudent;
import com.airtribe.studentmanagement.util.InputUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

/**
 * StudentService class demonstrating CRUD operations and search functionality
 * Uses ArrayList for dynamic data management
 */
public class StudentService {
    // Using HashMap for efficient lookup by student ID
    private HashMap<String, Student> students = new HashMap<>();
    
    // Using ArrayList for maintaining order and dynamic data management
    private ArrayList<Student> studentList = new ArrayList<>();
    
    /**
     * CREATE operation - Add a new student
     */
    public boolean addStudent(Student student) {
        if (student == null || student.getStudentId() == null || student.getStudentId().isEmpty()) {
            return false;
        }
        
        // Check if student ID already exists
        if (students.containsKey(student.getStudentId())) {
            return false; // Student with this ID already exists
        }
        
        students.put(student.getStudentId(), student);
        studentList.add(student);
        return true;
    }

    /**
     * READ operation - Get all students
     */
    public ArrayList<Student> getStudents() {
        return new ArrayList<>(studentList); // Return a copy to prevent external modification
    }
    
    /**
     * READ operation - Get student by ID
     */
    public Student getStudentById(String studentId) {
        return students.get(studentId);
    }
    
    /**
     * UPDATE operation - Update student name by ID
     */
    public void updateStudentNameById(String studentId, String name) {
        Student student = students.get(studentId);
        if (student != null) {
            student.setName(name);
        }
    }

    /**
     * UPDATE operation - Update entire student object
     */
    public boolean updateStudent(String studentId, Student updatedStudent) {
        if (!students.containsKey(studentId)) {
            return false;
        }
        
        // Update in HashMap
        students.put(studentId, updatedStudent);
        
        // Update in ArrayList
        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getStudentId().equals(studentId)) {
                studentList.set(i, updatedStudent);
                break;
            }
        }
        
        return true;
    }
    
    /**
     * DELETE operation - Delete student by ID
     */
    public boolean deleteStudentById(String studentId) {
        Student removed = students.remove(studentId);
        if (removed != null) {
            studentList.remove(removed);
            return true;
        }
        return false;
    }
    
    /**
     * SEARCH operation - Search by student ID
     */
    public Student searchByStudentId(String studentId) {
        return students.get(studentId);
    }
    
    /**
     * SEARCH operation - Search by student name (case-insensitive partial match)
     */
    public List<Student> searchByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return new ArrayList<>();
        }
        
        String searchName = name.toLowerCase().trim();
        return studentList.stream()
                .filter(student -> student.getName().toLowerCase().contains(searchName))
                .collect(Collectors.toList());
    }
    
    /**
     * SEARCH operation - Search by exact name match
     */
    public List<Student> searchByExactName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return new ArrayList<>();
        }
        
        String searchName = name.trim();
        return studentList.stream()
                .filter(student -> student.getName().equals(searchName))
                .collect(Collectors.toList());
    }
    
    /**
     * Get total number of students
     */
    public int getTotalStudents() {
        return studentList.size();
    }
    
    /**
     * Check if student exists by ID
     */
    public boolean studentExists(String studentId) {
        return students.containsKey(studentId);
    }
    
    /**
     * Get all graduate students
     */
    public List<GraduateStudent> getGraduateStudents() {
        return studentList.stream()
                .filter(student -> student instanceof GraduateStudent)
                .map(student -> (GraduateStudent) student)
                .collect(Collectors.toList());
    }
    
    /**
     * Clear all students (for testing/reset purposes)
     */
    public void clearAll() {
        students.clear();
        studentList.clear();
    }
    
    /**
     * Student management menu
     */
    public void studentMenu() {
        boolean back = false;
        
        while (!back) {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Search Student by Name");
            System.out.println("5. Update Student");
            System.out.println("6. Delete Student");
            System.out.println("7. Back to Main Menu");
            
            int choice = InputUtil.getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    searchStudentById();
                    break;
                case 4:
                    searchStudentByName();
                    break;
                case 5:
                    updateStudent();
                    break;
                case 6:
                    deleteStudent();
                    break;
                case 7:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
    
    /**
     * Add a regular student
     */
    public void addStudent() {
        System.out.println("\n--- Add Student ---");
        String name = InputUtil.getStringInput("Enter student name: ");
        String studentId = InputUtil.getStringInput("Enter student ID: ");
        
        if (studentExists(studentId)) {
            System.out.println("Student with ID " + studentId + " already exists!");
            return;
        }

        Student student = new Student(name, studentId);
        
        if (addStudent(student)) {
            System.out.println("Student added successfully!");
        } else {
            System.out.println("Failed to add student!");
        }
    }

    
    /**
     * View all students
     */
    public void viewAllStudents() {
        System.out.println("\n--- All Students ---");
        List<Student> students = getStudents();
        
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            System.out.println("Total students: " + students.size());
            for (int i = 0; i < students.size(); i++) {
                Student student = students.get(i);
                System.out.println((i + 1) + ". " + student.getDisplayInfo());
            }
        }
    }
    
    /**
     * Search student by ID
     */
    public void searchStudentById() {
        System.out.println("\n--- Search Student by ID ---");
        String studentId = InputUtil.getStringInput("Enter student ID: ");
        
        Student student = searchByStudentId(studentId);
        
        if (student != null) {
            System.out.println("Student found:");
            System.out.println(student.getDisplayInfo());
        } else {
            System.out.println("Student not found!");
        }
    }
    
    /**
     * Search student by name
     */
    public void searchStudentByName() {
        System.out.println("\n--- Search Student by Name ---");
        String name = InputUtil.getStringInput("Enter student name (or partial name): ");
        
        List<Student> students = searchByName(name);
        
        if (students.isEmpty()) {
            System.out.println("No students found with name containing: " + name);
        } else {
            System.out.println("Found " + students.size() + " student(s):");
            for (int i = 0; i < students.size(); i++) {
                System.out.println((i + 1) + ". " + students.get(i).getDisplayInfo());
            }
        }
    }
    
    /**
     * Update student
     */
    public void updateStudent() {
        System.out.println("\n--- Update Student ---");
        String studentId = InputUtil.getStringInput("Enter student ID to update: ");
        
        Student student = getStudentById(studentId);
        if (student == null) {
            System.out.println("Student not found!");
            return;
        }
        
        System.out.println("Current student info: " + student.getDisplayInfo());
        System.out.println("Enter new information (press Enter to keep current value):");
        
        String name = InputUtil.getStringInput("New name: ");
        if (!name.isEmpty()) {
            updateStudentNameById(studentId, name);
        }

        System.out.println("Student updated successfully!");
    }
    
    /**
     * Delete student
     */
    public void deleteStudent() {
        System.out.println("\n--- Delete Student ---");
        String studentId = InputUtil.getStringInput("Enter student ID to delete: ");
        
        if (deleteStudentById(studentId)) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }
    
    /**
     * View graduate students
     */
    private void viewGraduateStudents() {
        System.out.println("\n--- Graduate Students ---");
        List<GraduateStudent> gradStudents = getGraduateStudents();
        
        if (gradStudents.isEmpty()) {
            System.out.println("No graduate students found.");
        } else {
            System.out.println("Total graduate students: " + gradStudents.size());
            for (int i = 0; i < gradStudents.size(); i++) {
                System.out.println((i + 1) + ". " + gradStudents.get(i).getDisplayInfo());
            }
        }
    }
    
}
