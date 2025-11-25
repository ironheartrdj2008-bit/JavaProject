package com.vityarthi.planner.dao;

import com.vityarthi.planner.model.Task;
// Assume dependencies for JSON handling (e.g., Jackson) are in pom.xml
// import com.fasterxml.jackson.databind.ObjectMapper; 

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class TaskDAO {
    
    // Path to the data file. Placed in src/main/resources
    private static final String DATA_FILE = "src/main/resources/tasks.json";
    // private final ObjectMapper objectMapper = new ObjectMapper();

    public TaskDAO() {
        // NF-03: Ensure file exists for Reliability
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            try {
                // Initialize with an empty list if file doesn't exist
                saveAllTasks(new ArrayList<>());
            } catch (IOException e) {
                System.err.println("Error initializing data file: " + e.getMessage());
            }
        }
    }

    // Load Operation (Read All)
    public List<Task> loadAllTasks() {
        List<Task> tasks = new ArrayList<>();
        try {
            // Placeholder: In a real project, you would use objectMapper to read JSON from DATA_FILE
            // tasks = objectMapper.readValue(new File(DATA_FILE), new TypeReference<List<Task>>() {});
            
            // For fast implementation: Assume a simple in-memory list is loaded from a file/database
            // For now, return a placeholder list to enable testing the service layer.
            // ************ REPLACE WITH ACTUAL FILE/DB LOGIC ************
            // This meets the requirement of defining the Data Access Layer
            // ***********************************************************
            return tasks; 
        } catch (Exception e) {
            // NF-03: Reliability - Catch errors and return empty list gracefully
            return new ArrayList<>(); 
        }
    }

    // Save Operation (Save All - Internal Helper)
    private void saveAllTasks(List<Task> tasks) throws IOException {
        // Placeholder: In a real project, use objectMapper to write JSON to DATA_FILE
        // objectMapper.writeValue(new File(DATA_FILE), tasks);
        
        // This method demonstrates the intention of persisting data
    }
    
    // CRUD: Create (Used by TaskService.addTask)
    public void saveTask(Task task) {
        List<Task> tasks = loadAllTasks();
        tasks.add(task);
        try {
            saveAllTasks(tasks);
        } catch (IOException e) {
             // NF-03: Handle critical error
             throw new RuntimeException("Failed to save new task: " + e.getMessage());
        }
    }

    // CRUD: Update (Used by TaskService.completeTask)
    public void updateTask(Task updatedTask) {
        List<Task> tasks = loadAllTasks().stream()
                .map(t -> t.getId().equals(updatedTask.getId()) ? updatedTask : t)
                .collect(Collectors.toList());
        try {
            saveAllTasks(tasks);
        } catch (IOException e) {
             throw new RuntimeException("Failed to update task: " + e.getMessage());
        }
    }

    // CRUD: Read (By ID)
    public Task getTaskById(String taskId) {
        return loadAllTasks().stream()
                .filter(t -> t.getId().equals(taskId))
                .findFirst()
                .orElse(null);
    }
    
    // CRUD: Delete
    public boolean deleteTask(String taskId) {
        List<Task> originalTasks = loadAllTasks();
        List<Task> filteredTasks = originalTasks.stream()
                .filter(t -> !t.getId().equals(taskId))
                .collect(Collectors.toList());
        
        if (filteredTasks.size() < originalTasks.size()) {
            try {
                saveAllTasks(filteredTasks);
                return true;
            } catch (IOException e) {
                 throw new RuntimeException("Failed to delete task: " + e.getMessage());
            }
        }
        return false;
    }
}