package org.example.com;

public class Notification {

    public void send(User user, String message) {
        System.out.println("[Notification] To " + user.getName() + " (" + user.getEmail() + "): " + message);
    }
}
