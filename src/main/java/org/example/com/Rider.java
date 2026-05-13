package org.example.com;

import java.util.ArrayList;
import java.util.List;

public class Rider extends User {
    private static int idCounter = 1;
    private List<Task> tasks;

    public Rider(String name, String email) {
        super(idCounter++, name, email, "Rider");
        this.tasks = new ArrayList<>();
    }

    public void addTask(Task task) {
        tasks.add(task);
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("[Rider] " + name + " has no tasks assigned.");
        } else {
            System.out.println("[Rider] Tasks for " + name + ":");
            for (Task task : tasks) {
                System.out.println("  - " + task);
            }
        }
    }

    public void completeTask(int taskId) {
        for (Task task : tasks) {
            if (task.getId() == taskId) {
                task.setStatus("Completed");
                System.out.println("[Rider] Task \"" + task.getTitle() + "\" marked as completed.");
                return;
            }
        }
        System.out.println("[Rider] Task with ID " + taskId + " not found.");
    }

    @Override
    public void displayInfo() {
        System.out.println("Rider | ID: " + id + " | Name: " + name + " | Email: " + email);
    }
}
