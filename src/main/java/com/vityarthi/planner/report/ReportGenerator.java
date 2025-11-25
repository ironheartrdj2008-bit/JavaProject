package com.vityarthi.planner.report;

import com.vityarthi.planner.dao.TaskDAO;
import com.vityarthi.planner.model.Task;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ReportGenerator {
    
    private final TaskDAO taskDAO;

    public ReportGenerator(TaskDAO taskDAO) {
        this.taskDAO = taskDAO;
    }

    public void displayProgressSummary() {
        List<Task> allTasks = taskDAO.loadAllTasks();

        if (allTasks.isEmpty()) {
            System.out.println("--- Progress Report ---");
            System.out.println("Cannot generate report: No tasks available.");
            return;
        }

        Map<String, List<Task>> tasksBySubject = allTasks.stream()
                .collect(Collectors.groupingBy(Task::getSubject));

        System.out.println("--- Progress Report ---");
        System.out.println("Progress Summary by Subject:");

        tasksBySubject.forEach((subject, tasks) -> {
            long totalTasks = tasks.size();
            long completedTasks = tasks.stream().filter(Task::isCompleted).count();
            
            double completionPercentage = (double) completedTasks / totalTasks * 100;
            
            System.out.printf(" - %s: %d/%d tasks completed (%.2f%%)\n",
                    subject, completedTasks, totalTasks, completionPercentage);
        });
        
        long urgentTasks = allTasks.stream()
                .filter(t -> t.getPriority().equalsIgnoreCase("High") && !t.isCompleted())
                .count();
        System.out.printf("\nUrgent Tasks Pending (High Priority): %d\n", urgentTasks);
    }
}