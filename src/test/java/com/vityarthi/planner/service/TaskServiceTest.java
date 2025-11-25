package com.vityarthi.planner.service;

import com.vityarthi.planner.dao.TaskDAO;
import com.vityarthi.planner.model.Task;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TaskServiceTest {

    private TaskService taskService;
    private TaskDAO testDao;

    // This method runs before every test to set up a clean environment.
    @BeforeEach
    void setUp() {
        // NOTE: For simplicity, we use the actual DAO. In a larger project, 
        // a Mock DAO would be used to isolate the Service layer from the file system.
        testDao = new TaskDAO();
        taskService = new TaskService(testDao);
    }

    // Test case for F-02 (Create): Ensures valid input creates a task.
    @Test
    void addTask_ValidInput_ShouldReturnTask() {
        String subject = "CS501";
        String title = "Complete Final Report";
        String deadline = "2025-12-30";
        String priority = "High";

        Task task = taskService.addTask(subject, title, deadline, priority);

        assertNotNull(task, "Task should not be null after creation.");
        assertEquals(title, task.getTitle(), "Task title must match the input.");
        assertFalse(task.isCompleted(), "New task must not be marked completed.");
    }

    // Test case for NF-04 (Validation): Ensures invalid date input throws an exception.
    @Test
    void addTask_InvalidDateFormat_ShouldThrowException() {
        String invalidDeadline = "12/30/2025"; 

        // Assert that calling addTask throws the expected IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            taskService.addTask("Math", "Study Session", invalidDeadline, "Medium");
        }, "Invalid date format must trigger an IllegalArgumentException.");
    }

    // Test case for NF-04 (Validation): Ensures empty title input throws an exception.
    @Test
    void addTask_EmptyTitle_ShouldThrowException() {
        String emptyTitle = "";

        // Assert that calling addTask throws the expected IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            taskService.addTask("History", emptyTitle, "2025-11-20", "Low");
        }, "Empty task title must trigger an IllegalArgumentException.");
    }
}