package org.example.com;

public class BurnoutMonitor {
    private static final int BURNOUT_THRESHOLD = 5;

    public void check(Rider rider) {
        int taskCount = rider.getTasks().size();
        System.out.println("[BurnoutMonitor] " + rider.getName() + " has " + taskCount + " task(s).");

        if (taskCount >= BURNOUT_THRESHOLD) {
            System.out.println("[BurnoutMonitor] WARNING: " + rider.getName() + " is at risk of burnout!");
            Notification notification = new Notification();
            notification.send(rider, "Burnout alert! You have " + taskCount + " tasks. Please take a break.");
        } else {
            System.out.println("[BurnoutMonitor] " + rider.getName() + " is within safe workload limits.");
        }
    }
}
