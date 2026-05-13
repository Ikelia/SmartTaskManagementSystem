package org.example.com;

public class Admin extends User {
    private static int idCounter = 1;

    public Admin(String name, String email) {
        super(idCounter++, name, email, "Admin");
    }

    public void assignTask(Rider rider, Task task) {
        rider.addTask(task);
        task.setAssignedTo(rider.getName());
        System.out.println("[Admin] Task \"" + task.getTitle() + "\" assigned to " + rider.getName());

        Notification notification = new Notification();
        notification.send(rider, "You have been assigned a new task: " + task.getTitle());
    }

    @Override
    public void displayInfo() {
        System.out.println("Admin | ID: " + id + " | Name: " + name + " | Email: " + email);
    }
}
