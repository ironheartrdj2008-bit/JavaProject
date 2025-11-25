package com.vityarthi.planner.service; 

import com.vityarthi.planner.model.Task;
import com.vityarthi.planner.dao.TaskDAO; 

import java.time.LocalDate;
import java.util.List;
import java.util.UUID; 

public class TaskService {

    private TaskDAO taskDAO; 

    public TaskService(TaskDAO taskDAO) {
        this.taskDAO = taskDAO;
    }

    // F-02: Create Task
    public Task addTask(String subject, String title, String deadlineStr, String priority) throws IllegalArgumentException {
        // NF-04: Error Handling & Validation
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Task title cannot be empty.");
        }
        
        LocalDate deadline = parseDate(deadlineStr); 
        
        String newId = UUID.randomUUID().toString();
        Task newTask = new Task(newId, subject, title, deadline, priority);
        taskDAO.saveTask(newTask); 
        return newTask;
    }
    
    public List<Task> getAllTasks() {
        return taskDAO.loadAllTasks();
    }
    
    public boolean completeTask(String taskId) {
        Task task = taskDAO.getTaskById(taskId);
        if (task != null) {
            task.markCompleted();
            taskDAO.updateTask(task);
            return true;
        }
        return false;
    }
    
    public boolean deleteTask(String taskId) {
        return taskDAO.deleteTask(taskId);
    }
    
    private LocalDate parseDate(String dateStr) {
        try {
            return LocalDate.parse(dateStr);
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid date format. Please use YYYY-MM-DD.");
        }
    }
}