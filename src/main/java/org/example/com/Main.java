package org.example.com;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Smart Task Management System ===");
        System.out.println("1. Login as Admin");
        System.out.println("2. Login as Rider");
        System.out.print("Choose: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice == 1) {
            Admin admin = (Admin) UserFactory.createUser("admin", "Alice", "alice@mail.com");
            System.out.println("Logged in as Admin: " + admin.getName());

            Rider rider = (Rider) UserFactory.createUser("rider", "Bob", "bob@mail.com");
            System.out.println("Rider created: " + rider.getName());

            System.out.print("Enter task title: ");
            String title = scanner.nextLine();
            System.out.print("Enter task description: ");
            String desc = scanner.nextLine();

            Task task = new Task(1, title, desc);
            admin.assignTask(rider, task);

            BurnoutMonitor monitor = new BurnoutMonitor();
            monitor.check(rider);

        } else if (choice == 2) {
            Rider rider = (Rider) UserFactory.createUser("rider", "Bob", "bob@mail.com");
            System.out.println("Logged in as Rider: " + rider.getName());
            rider.viewTasks();
        } else {
            System.out.println("Invalid choice.");
        }

        scanner.close();
    }
}
