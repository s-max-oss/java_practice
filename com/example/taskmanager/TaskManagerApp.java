package com.example.taskmanager;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class TaskManagerApp {
    private static TaskManager taskManager;
    private static Scanner scanner;

    public static void main(String[] args) {
        taskManager = new TaskManager();
        scanner = new Scanner(System.in);

        boolean running = true;
        while (running) {
            showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // 消费换行符

            switch (choice) {
                case 1:
                    addTask();
                    break;
                case 2:
                    viewTasks();
                    break;
                case 3:
                    updateTask();
                    break;
                case 4:
                    deleteTask();
                    break;
                case 5:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n=== Task Manager ===");
        System.out.println("1. Add Task");
        System.out.println("2. View Tasks");
        System.out.println("3. Update Task");
        System.out.println("4. Delete Task");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void addTask() {
        System.out.print("Enter task title: ");
        String title = scanner.nextLine();

        System.out.print("Enter task description: ");
        String description = scanner.nextLine();

        System.out.print("Enter category: ");
        String category = scanner.nextLine();

        System.out.println("Select priority:");
        System.out.println("1. Low");
        System.out.println("2. Medium");
        System.out.println("3. High");
        System.out.println("4. Urgent");
        int priorityChoice = scanner.nextInt();
        scanner.nextLine();
        Task.Priority priority = Task.Priority.values()[priorityChoice - 1];

        System.out.print("Enter due date (yyyy-MM-dd HH:mm): ");
        String dueDateStr = scanner.nextLine();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime dueDate = LocalDateTime.parse(dueDateStr, formatter);

        Task task = new Task(title, description, category, priority, dueDate);
        taskManager.addTask(task);
        System.out.println("Task added successfully!");
    }

    private static void viewTasks() {
        System.out.println("Select view option:");
        System.out.println("1. All tasks");
        System.out.println("2. By category");
        System.out.println("3. By priority");
        System.out.println("4. By status");
        int viewChoice = scanner.nextInt();
        scanner.nextLine();

        switch (viewChoice) {
            case 1:
                taskManager.getAllTasks().forEach(System.out::println);
                break;
            case 2:
                System.out.print("Enter category: ");
                String category = scanner.nextLine();
                taskManager.getTasksByCategory(category).forEach(System.out::println);
                break;
            case 3:
                System.out.println("Select priority:");
                System.out.println("1. Low");
                System.out.println("2. Medium");
                System.out.println("3. High");
                System.out.println("4. Urgent");
                int priorityChoice = scanner.nextInt();
                scanner.nextLine();
                Task.Priority priority = Task.Priority.values()[priorityChoice - 1];
                taskManager.getTasksByPriority(priority).forEach(System.out::println);
                break;
            case 4:
                System.out.println("Select status:");
                System.out.println("1. TODO");
                System.out.println("2. IN_PROGRESS");
                System.out.println("3. COMPLETED");
                int statusChoice = scanner.nextInt();
                scanner.nextLine();
                Task.Status status = Task.Status.values()[statusChoice - 1];
                taskManager.getTasksByStatus(status).forEach(System.out::println);
                break;
        }
    }

    private static void updateTask() {
        System.out.print("Enter task ID to update: ");
        String taskId = scanner.nextLine();

        // 查找任务
        Task taskToUpdate = null;
        for (Task task : taskManager.getAllTasks()) {
            if (task.getId().equals(taskId)) {
                taskToUpdate = task;
                break;
            }
        }

        if (taskToUpdate == null) {
            System.out.println("Task not found!");
            return;
        }

        System.out.print("Enter new title (press enter to keep current): ");
        String newTitle = scanner.nextLine();
        if (!newTitle.isEmpty()) {
            taskToUpdate.setTitle(newTitle);
        }

        System.out.print("Enter new description (press enter to keep current): ");
        String newDescription = scanner.nextLine();
        if (!newDescription.isEmpty()) {
            taskToUpdate.setDescription(newDescription);
        }

        System.out.print("Enter new category (press enter to keep current): ");
        String newCategory = scanner.nextLine();
        if (!newCategory.isEmpty()) {
            taskToUpdate.setCategory(newCategory);
        }

        System.out.println("Select new priority (press enter to keep current):");
        System.out.println("1. Low");
        System.out.println("2. Medium");
        System.out.println("3. High");
        System.out.println("4. Urgent");
        String priorityChoiceStr = scanner.nextLine();
        if (!priorityChoiceStr.isEmpty()) {
            int priorityChoice = Integer.parseInt(priorityChoiceStr);
            taskToUpdate.setPriority(Task.Priority.values()[priorityChoice - 1]);
        }

        System.out.println("Select new status:");
        System.out.println("1. TODO");
        System.out.println("2. IN_PROGRESS");
        System.out.println("3. COMPLETED");
        int statusChoice = scanner.nextInt();
        scanner.nextLine();
        taskToUpdate.setStatus(Task.Status.values()[statusChoice - 1]);

        System.out.print("Enter new due date (yyyy-MM-dd HH:mm) (press enter to keep current): ");
        String dueDateStr = scanner.nextLine();
        if (!dueDateStr.isEmpty()) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            taskToUpdate.setDueDate(LocalDateTime.parse(dueDateStr, formatter));
        }

        taskManager.updateTask(taskToUpdate);
        System.out.println("Task updated successfully!");
    }

    private static void deleteTask() {
        System.out.print("Enter task ID to delete: ");
        String taskId = scanner.nextLine();
        taskManager.removeTask(taskId);
        System.out.println("Task deleted successfully!");
    }
}