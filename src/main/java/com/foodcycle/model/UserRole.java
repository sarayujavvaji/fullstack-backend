package com.foodcycle.model;

public enum UserRole {
    ADMIN("Admin"),
    DONOR("Food Donor"),
    RECIPIENT("Recipient Organization"),
    ANALYST("Data Analyst");

    private final String displayName;

    UserRole(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static UserRole fromString(String role) {
        try {
            return UserRole.valueOf(role.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid role: " + role);
        }
    }
}
