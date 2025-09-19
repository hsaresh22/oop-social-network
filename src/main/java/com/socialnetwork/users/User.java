package com.socialnetwork.users;

import java.util.ArrayList;
import java.util.List;

/**
 * Abstract base class for all users in the social network.
 * Demonstrates INHERITANCE and ENCAPSULATION principles.
 * 
 * ENCAPSULATION: Private fields with protected access methods
 * INHERITANCE: Serves as base class for different user types
 */
public abstract class User {
    // ENCAPSULATION: Private fields to protect data integrity
    private String username;
    private String passwordHash; // Encapsulated - cannot be accessed directly
    private List<User> friends;
    private List<User> pendingRequests;
    
    // Protected constructor - only subclasses can create instances
    protected User(String username) {
        this.username = username;
        this.passwordHash = generatePasswordHash(); // Simulated
        this.friends = new ArrayList<>();
        this.pendingRequests = new ArrayList<>();
    }
    
    // ENCAPSULATION: Public interface methods to interact with private data
    public String getUsername() {
        return username;
    }
    
    // Protected method - accessible by subclasses
    protected String getPasswordHash() {
        return passwordHash;
    }
    
    public List<User> getFriends() {
        return new ArrayList<>(friends); // Return copy to maintain encapsulation
    }
    
    public void sendFriendRequest(User user) {
        if (!friends.contains(user) && !user.pendingRequests.contains(this)) {
            user.pendingRequests.add(this);
            System.out.println(this.username + " sent friend request to " + user.username);
        }
    }
    
    public void acceptFriendRequest(User user) {
        if (pendingRequests.contains(user)) {
            friends.add(user);
            user.friends.add(this);
            pendingRequests.remove(user);
            System.out.println(this.username + " accepted friend request from " + user.username);
        }
    }
    
    // ABSTRACTION: Abstract method that must be implemented by subclasses
    public abstract void displayProfile();
    
    // ABSTRACTION: Abstract method for user-specific actions
    public abstract String getUserType();
    
    // Private helper method - demonstrates encapsulation
    private String generatePasswordHash() {
        return "hashed_" + username + "_password";
    }
    
    @Override
    public String toString() {
        return getUserType() + ": " + username;
    }
}