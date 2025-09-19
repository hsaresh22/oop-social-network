package com.socialnetwork.users;

import java.util.ArrayList;
import java.util.List;

/**
 * AdminUser class demonstrates INHERITANCE from User base class.
 * Represents an administrator with special privileges and capabilities.
 */
public class AdminUser extends User {
    private List<String> permissions;
    private int moderatedPosts;
    
    public AdminUser(String username) {
        super(username); // Call parent constructor
        this.permissions = new ArrayList<>();
        this.moderatedPosts = 0;
        initializeAdminPermissions();
    }
    
    // POLYMORPHISM: Override abstract method from parent class
    @Override
    public void displayProfile() {
        System.out.println("=== Admin User Profile ===");
        System.out.println("Username: " + getUsername());
        System.out.println("User Type: Administrator");
        System.out.println("Permissions: " + permissions.size());
        System.out.println("Posts Moderated: " + moderatedPosts);
        System.out.println("Admin Level: Senior");
    }
    
    // POLYMORPHISM: Override abstract method from parent class
    @Override
    public String getUserType() {
        return "Admin User";
    }
    
    // Admin-specific methods demonstrating additional responsibilities
    public void moderatePost(String postId, String reason) {
        System.out.println("Admin " + getUsername() + " moderated post " + postId + 
                          " for reason: " + reason);
        moderatedPosts++;
    }
    
    public void banUser(User user, String reason) {
        System.out.println("Admin " + getUsername() + " banned user " + 
                          user.getUsername() + " for: " + reason);
    }
    
    public void createAnnouncement(String message) {
        System.out.println("[ANNOUNCEMENT] PLATFORM ANNOUNCEMENT by " + getUsername() + ": " + message);
    }
    
    public void viewUserStatistics() {
        System.out.println("=== Admin Dashboard ===");
        System.out.println("Moderated Posts: " + moderatedPosts);
        System.out.println("Active Permissions: " + permissions.size());
    }
    
    // Private helper method for initialization
    private void initializeAdminPermissions() {
        permissions.add("MODERATE_POSTS");
        permissions.add("BAN_USERS");
        permissions.add("VIEW_ANALYTICS");
        permissions.add("MANAGE_CONTENT");
        permissions.add("SEND_ANNOUNCEMENTS");
    }
    
    // ENCAPSULATION: Getter for permissions (returns copy)
    public List<String> getPermissions() {
        return new ArrayList<>(permissions);
    }
    
    public int getModeratedPosts() {
        return moderatedPosts;
    }
}