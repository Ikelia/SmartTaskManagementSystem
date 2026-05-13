package org.example.com;

public class UserFactory {

    public static User createUser(String role, String name, String email) {
        switch (role.toLowerCase()) {
            case "admin":
                return new Admin(name, email);
            case "rider":
                return new Rider(name, email);
            default:
                throw new IllegalArgumentException("Unknown role: " + role);
        }
    }
}
