package com.airtribe.studentmanagement.entity;

/**
 * Duration class demonstrating encapsulation with private attributes
 * and public getter/setter methods. Also demonstrates constructor overloading.
 */
public class Duration {
    // Private attributes demonstrating encapsulation
    private int months;
    private int days;
    private int hours;
    private int minutes;
    
    // Default constructor
    public Duration() {
        this.months = 0;
        this.days = 0;
        this.hours = 0;
        this.minutes = 0;
    }
    
    // Parameterized constructor (constructor overloading)
    public Duration(int months, int days) {
        this.months = months;
        this.days = days;
        this.hours = 0;
        this.minutes = 0;
    }
    
    // Parameterized constructor with hours (constructor overloading)
    public Duration(int months, int days, int hours) {
        this(months, days); // Constructor chaining using this()
        this.hours = hours;
        this.minutes = 0;
    }
    
    // Parameterized constructor with all fields (constructor overloading)
    public Duration(int months, int days, int hours, int minutes) {
        this(months, days, hours); // Constructor chaining using this()
        this.minutes = minutes;
    }
    
    // Copy constructor
    public Duration(Duration other) {
        this.months = other.months;
        this.days = other.days;
        this.hours = other.hours;
        this.minutes = other.minutes;
    }
    
    // Public getter methods (encapsulation)
    public int getMonths() {
        return months;
    }
    
    public int getDays() {
        return days;
    }
    
    public int getHours() {
        return hours;
    }
    
    public int getMinutes() {
        return minutes;
    }
    
    // Public setter methods (encapsulation)
    public void setMonths(int months) {
        this.months = months;
    }
    
    public void setDays(int days) {
        this.days = days;
    }
    
    public void setHours(int hours) {
        this.hours = hours;
    }
    
    public void setMinutes(int minutes) {
        this.minutes = minutes;
    }
    
    // Method to get total duration in seconds
    public int getInSeconds() {
        int totalDays = months * 30 + days;
        int totalHours = totalDays * 24 + this.hours;
        int totalMinutes = totalHours * 60 + this.minutes;
        return totalMinutes * 60;
    }
    
    // Method overloading (compile-time polymorphism)
    public String getFormattedDuration() {
        return months + " months, " + days + " days, " + hours + " hours, " + minutes + " minutes";
    }
    
    public String getFormattedDuration(boolean includeSeconds) {
        if (includeSeconds) {
            return getFormattedDuration() + " (" + getInSeconds() + " seconds)";
        }
        return getFormattedDuration();
    }
}
