package com.socialnetwork.platforms;

import com.socialnetwork.users.User;
import com.socialnetwork.users.BusinessUser;

/**
 * Facebook class demonstrates INHERITANCE from SocialMediaPlatform.
 * Represents Facebook with its specific features and connection style.
 * 
 * INHERITANCE: Extends SocialMediaPlatform and inherits common functionality
 * POLYMORPHISM: Provides Facebook-specific implementations of abstract methods
 */
public class Facebook extends SocialMediaPlatform {
    private boolean allowsBusinessPages;
    private String primaryFeature;
    
    public Facebook() {
        super("Facebook"); // Call parent constructor
        this.allowsBusinessPages = true;
        this.primaryFeature = "Social Networking";
    }
    
    // POLYMORPHISM: Override abstract method with Facebook-specific implementation
    @Override
    public void connectUsers(User user1, User user2) {
        System.out.println("[CONNECT] Facebook: " + user1.getUsername() + " and " + 
                          user2.getUsername() + " are now friends!");
        
        // Facebook-specific connection logic
        if (user1 instanceof BusinessUser || user2 instanceof BusinessUser) {
            System.out.println("[BUSINESS] Business connection established - access to business features enabled");
        }
        
        System.out.println("[CHAT] They can now see each other's posts and message privately");
        user1.sendFriendRequest(user2);
    }
    
    // POLYMORPHISM: Override abstract method with Facebook-specific implementation
    @Override
    public void shareContent(User user, String content) {
        System.out.println("[FACEBOOK] Facebook Share by " + user.getUsername() + ":");
        System.out.println("\"" + content + "\"");
        System.out.println("[FRIENDS] Shared to timeline and visible to friends");
        
        // Facebook-specific sharing features
        System.out.println("[ANALYTICS] Post analytics available");
        System.out.println("[TARGET] Targeted audience: Friends and followers");
    }
    
    // POLYMORPHISM: Override abstract method with Facebook-specific implementation
    @Override
    public void displayPlatformInfo() {
        System.out.println("\n[FACEBOOK] === FACEBOOK PLATFORM INFO ===");
        System.out.println("Platform: " + getPlatformName());
        System.out.println("Type: " + getPlatformType());
        System.out.println("Total Users: " + getTotalUsers());
        System.out.println("Primary Feature: " + primaryFeature);
        System.out.println("Business Pages: " + (allowsBusinessPages ? "Supported" : "Not Supported"));
        System.out.println("Status: " + (isActive() ? "Active" : "Inactive"));
        System.out.println("Key Features:");
        System.out.println("  - News Feed");
        System.out.println("  - Friend Connections");
        System.out.println("  - Business Pages");
        System.out.println("  - Marketplace");
        System.out.println("  - Groups and Events");
    }
    
    // POLYMORPHISM: Override abstract method
    @Override
    public String getPlatformType() {
        return "Social Networking Platform";
    }
    
    // Facebook-specific methods
    public void createBusinessPage(BusinessUser business) {
        if (allowsBusinessPages) {
            System.out.println("[BUSINESS] Created Facebook Business Page for: " + 
                              business.getCompanyName());
            System.out.println("[ANALYTICS] Business analytics and advertising tools enabled");
        } else {
            System.out.println("[ERROR] Business pages not supported on this platform");
        }
    }
    
    public void createEvent(User organizer, String eventName) {
        System.out.println("[EVENT] " + organizer.getUsername() + 
                          " created Facebook event: " + eventName);
        System.out.println("[RSVP] Event page created with RSVP functionality");
    }
    
    public void joinGroup(User user, String groupName) {
        System.out.println("[GROUP] " + user.getUsername() + 
                          " joined Facebook group: " + groupName);
    }
    
    // Override the inherited addUser method to add Facebook-specific welcome
    @Override
    public void addUser(User user) {
        super.addUser(user); // Call parent implementation
        System.out.println("[WELCOME] Welcome to Facebook, " + user.getUsername() + "!");
        System.out.println("[TIP] Tip: Start by finding friends and joining groups");
    }
}