package com.socialnetwork.platforms;

import com.socialnetwork.users.User;

/**
 * Abstract base class for all social media platforms.
 * Demonstrates ABSTRACTION principle by defining common platform behavior
 * while allowing specific implementations for different platforms.
 * 
 * ABSTRACTION: Defines the contract that all platforms must follow
 * INHERITANCE: Serves as base class for specific platform implementations
 */
public abstract class SocialMediaPlatform {
    // ENCAPSULATION: Protected fields accessible by subclasses
    protected String platformName;
    protected int totalUsers;
    protected boolean isActive;
    
    // Protected constructor - only subclasses can create instances
    protected SocialMediaPlatform(String platformName) {
        this.platformName = platformName;
        this.totalUsers = 0;
        this.isActive = true;
    }
    
    // ENCAPSULATION: Public interface methods
    public String getPlatformName() {
        return platformName;
    }
    
    public int getTotalUsers() {
        return totalUsers;
    }
    
    public boolean isActive() {
        return isActive;
    }
    
    // Common platform operations
    public void addUser(User user) {
        totalUsers++;
        System.out.println(user.getUsername() + " joined " + platformName + 
                          " (Total users: " + totalUsers + ")");
    }
    
    public void deactivatePlatform() {
        this.isActive = false;
        System.out.println(platformName + " has been deactivated");
    }
    
    // ABSTRACTION: Abstract methods that subclasses must implement
    // This enables POLYMORPHISM - different platforms connect users differently
    public abstract void connectUsers(User user1, User user2);
    
    public abstract void shareContent(User user, String content);
    
    public abstract void displayPlatformInfo();
    
    // ABSTRACTION: Abstract method for platform-specific features
    public abstract String getPlatformType();
    
    // Template method pattern - common structure with platform-specific implementations
    public final void performUserConnection(User user1, User user2) {
        System.out.println("\n--- " + platformName + " Connection Process ---");
        validateUsers(user1, user2);
        connectUsers(user1, user2); // POLYMORPHISM: Calls platform-specific implementation
        logConnection(user1, user2);
    }
    
    // Common validation logic
    private void validateUsers(User user1, User user2) {
        if (user1 == null || user2 == null) {
            throw new IllegalArgumentException("Users cannot be null");
        }
        if (user1.equals(user2)) {
            throw new IllegalArgumentException("User cannot connect to themselves");
        }
        System.out.println("[VALID] Users validated for " + platformName);
    }
    
    // Common logging logic
    private void logConnection(User user1, User user2) {
        System.out.println("[LOG] Connection logged in " + platformName + " database");
    }
    
    @Override
    public String toString() {
        return platformName + " (" + getPlatformType() + ") - " + totalUsers + " users";
    }
}