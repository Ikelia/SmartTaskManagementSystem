package org.example.com;

public class Task {
    private int id;
    private String title;
    private String description;
    private String status;
    private String assignedTo;

    public Task(int id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = "Pending";
        this.assignedTo = "Unassigned";
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }
    public String getAssignedTo() { return assignedTo; }

    public void setStatus(String status) { this.status = status; }
    public void setAssignedTo(String assignedTo) { this.assignedTo = assignedTo; }

    @Override
    public String toString() {
        return "Task[ID=" + id + ", Title=" + title + ", Status=" + status + ", AssignedTo=" + assignedTo + "]";
    }
}
