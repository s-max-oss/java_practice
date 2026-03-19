package com.example.taskmanager;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Task implements Serializable {
    private String id;
    private String title;
    private String description;
    private String category;
    private Priority priority;
    private Status status;
    private LocalDateTime createdAt;
    private LocalDateTime dueDate;

    // 优先级枚举
    public enum Priority {
        LOW, MEDIUM, HIGH, URGENT
    }

    // 状态枚举
    public enum Status {
        TODO, IN_PROGRESS, COMPLETED
    }

    // 构造方法
    public Task(String title, String description, String category, Priority priority, LocalDateTime dueDate) {
        this.id = generateId();
        this.title = title;
        this.description = description;
        this.category = category;
        this.priority = priority;
        this.status = Status.TODO;
        this.createdAt = LocalDateTime.now();
        this.dueDate = dueDate;
    }

    // 生成唯一ID
    private String generateId() {
        return "Task-" + System.currentTimeMillis() + "-" + (int)(Math.random() * 1000);
    }

    // Getter方法
    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public Priority getPriority() {
        return priority;
    }

    public Status getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getDueDate() {
        return dueDate;
    }

    // Setter方法
    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void setDueDate(LocalDateTime dueDate) {
        this.dueDate = dueDate;
    }

    @Override
    public String toString() {
        return "Task{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", category='" + category + '\'' +
                ", priority=" + priority +
                ", status=" + status +
                ", dueDate=" + dueDate +
                '}';
    }
}