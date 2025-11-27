package com.airtribe.studentmanagement.entity;

/**
 * Another interface demonstrating multiple interface implementation.
 * Classes can implement multiple interfaces (solving the diamond problem
 * that Java doesn't support multiple inheritance for classes).
 */
public interface Identifiable {
    // Abstract method
    String getId();
    
    // Default method (Java 8+ feature)
    default boolean isValidId() {
        String id = getId();
        return id != null && !id.trim().isEmpty();
    }
    
    // Default method
    default void displayId() {
        System.out.println("ID: " + getId());
    }
}


