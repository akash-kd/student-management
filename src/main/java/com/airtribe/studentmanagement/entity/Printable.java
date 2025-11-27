package com.airtribe.studentmanagement.entity;

/**
 * Interface demonstrating interface implementation in Java.
 * Interfaces define contracts that implementing classes must follow.
 * Java 8+ supports default methods and static methods in interfaces.
 */
public interface Printable {
    // Abstract method (implicitly public and abstract)
    void print();
    
    // Abstract method
    String getPrintableContent();

    // Provides default implementation that can be overridden
    default void printWithHeader() {
        System.out.println("=== " + getClass().getSimpleName() + " ===");
        print();
        System.out.println("================================");
    }

    default void printFormatted() {
        System.out.println("Formatted: " + getPrintableContent());
    }

    static void printSeparator() {
        System.out.println("--------------------------------");
    }
}


