package com.vityarthi.planner;

import com.vityarthi.planner.dao.TaskDAO;
import com.vityarthi.planner.service.TaskService;
import com.vityarthi.planner.model.Task;
import com.vityarthi.planner.report.ReportGenerator; 

import java.util.List;
import java.util.Scanner;

public class PlannerApplication {
    
    private final TaskService taskService; 
    private final ReportGenerator reportGenerator;
    private final Scanner scanner;

    public PlannerApplication() {
        // Instantiate dependencies
        TaskDAO taskDAO = new TaskDAO();
        this.taskService = new TaskService(taskDAO);
        this.reportGenerator = new ReportGenerator(taskDAO); 
        this.scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        System.out.println("--- Vityarthi Study Planner ---");
        PlannerApplication app = new PlannerApplication();
        app.run();
    }

    private void run() {
        boolean running = true;
        while (running) {
            displayMenu();
            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1": addTask(); break;
                    case "2": viewTasks(); break;
                    case "3": completeTask(); break;
                    case "4": generateReport(); break;
                    case "5": running = false; break;
                    default:
                        System.out.println("Invalid choice. Please select an option between 1 and 5.");
                }
            } catch (IllegalArgumentException e) {
                // NF-04: Error handling for invalid input
                System.err.println("Input Error: " + e.getMessage());
            } catch (Exception e) {
                System.err.println("An unexpected error occurred: " + e.getMessage());
            }
        }
        System.out.println("Thank you for using the planner. Goodbye!");
    }

    private void displayMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Add New Task (F-02: Create)");
        System.out.println("2. View All Tasks (F-02: Read)");
        System.out.println("3. Mark Task as Complete (F-02: Update)");
        System.out.println("4. Generate Progress Report (F-03: Reporting)");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }
    
    private void addTask() {
        System.out.print("Enter Subject (e.g., CS501): ");
        String subject = scanner.nextLine();
        System.out.print("Enter Task Title: ");
        String title = scanner.nextLine();
        System.out.print("Enter Deadline (YYYY-MM-DD): ");
        String deadlineStr = scanner.nextLine();
        System.out.print("Enter Priority (High/Medium/Low): ");
        String priority = scanner.nextLine();
        
        Task newTask = taskService.addTask(subject, title, deadlineStr, priority);
        System.out.println("Success! Task added: " + newTask.getTitle());
    }

    private void viewTasks() {
        List<Task> tasks = taskService.getAllTasks();
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }
        System.out.println("\n--- All Tasks ---");
        tasks.forEach(System.out::println);
    }
    
    private void completeTask() {
        System.out.print("Enter the ID of the task to mark complete: ");
        String taskId = scanner.nextLine().trim();
        
        if (taskService.completeTask(taskId)) {
            System.out.println("Task ID " + taskId + " marked as completed.");
        } else {
            System.out.println("Error: Task ID not found or could not be completed.");
        }
    }
    
    // F-03 method call
    private void generateReport() {
        reportGenerator.displayProgressSummary(); 
    }
}