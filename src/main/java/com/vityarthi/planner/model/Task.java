package com.vityarthi.planner.model;

import java.time.LocalDate;

public class Task {
    private String id;
    private String subject;
    private String title;
    private LocalDate deadline;
    private String priority; // High, Medium, Low
    private boolean isCompleted;

    // 1. Constructor
    public Task(String id, String subject, String title, LocalDate deadline, String priority) {
        this.id = id;
        this.subject = subject;
        this.title = title;
        this.deadline = deadline;
        this.priority = priority;
        this.isCompleted = false; // Default status
    }

    // 2. Getters (ACCESSORS) - CRITICAL FIX
    // These allow other classes (DAO, Service, Test) to read the private fields.
    public String getId() {
        return id;
    }
    
    public String getSubject() {
        return subject;
    }
    
    public String getTitle() {
        return title;
    }
    
    public LocalDate getDeadline() {
        return deadline;
    }
    
    public String getPriority() {
        return priority;
    }
    
    public boolean isCompleted() { // Standard getter for boolean fields
        return isCompleted;
    }
    
    // 3. Setter / Action Method
    public void markCompleted() {
        this.isCompleted = true;
    }

    // 4. toString() for easy display
    @Override
    public String toString() {
        return String.format("[%s] %s (%s) - Due: %s | Priority: %s | Completed: %s",
            id, title, subject, deadline, priority, isCompleted ? "YES" : "NO");
    }
}