package com.example.taskmanager;// 将同一个项目的Task类也导入到TaskManager类中，以便各文件互相访问

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TaskManager {
    private List<Task> tasks;
    private static final String FILE_PATH = "tasks.ser";

    public TaskManager() {
        this.tasks = new ArrayList<>();
        loadTasks();
    }// 构造函数

    // 添加任务
    public void addTask(Task task) {
        tasks.add(task);
        saveTasks();
    }

    // 删除任务
    public void removeTask(String taskId) {
        tasks.removeIf(task -> task.getId().equals(taskId));// lambda表达式
        saveTasks();
    }

    // 更新任务
    public void updateTask(Task updatedTask) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId().equals(updatedTask.getId())) {
                tasks.set(i, updatedTask);
                saveTasks();
                break;
            }
        }
    }

    // 获取所有任务
    public List<Task> getAllTasks() {
        return tasks;
    }

    // 按分类获取任务
    public List<Task> getTasksByCategory(String category) {
        return tasks.stream()
                .filter(task -> task.getCategory().equals(category))
                .collect(Collectors.toList());
    }

    // 按优先级获取任务
    public List<Task> getTasksByPriority(Task.Priority priority) {
        return tasks.stream()
                .filter(task -> task.getPriority() == priority)
                .collect(Collectors.toList());
    }

    // 按状态获取任务
    public List<Task> getTasksByStatus(Task.Status status) {
        return tasks.stream()
                .filter(task -> task.getStatus() == status)
                .collect(Collectors.toList());
    }

    // 保存任务到文件
    private void saveTasks() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            oos.writeObject(tasks);
        } catch (IOException e) {
            System.err.println("Error saving tasks: " + e.getMessage());
        }
    }

    // 从文件加载任务
    private void loadTasks() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_PATH))) {
            tasks = (List<Task>) ois.readObject();
        } catch (FileNotFoundException e) {
            // 文件不存在，创建空列表
            tasks = new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading tasks: " + e.getMessage());
            tasks = new ArrayList<>();
        }
    }
}