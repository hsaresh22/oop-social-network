package com.socialnetwork.users;

/**
 * RegularUser class demonstrates INHERITANCE from User base class.
 * Represents a standard user with basic social networking features.
 */
public class RegularUser extends User {
    private int postCount;
    
    public RegularUser(String username) {
        super(username); // Call parent constructor
        this.postCount = 0;
    }
    
    // POLYMORPHISM: Override abstract method from parent class
    @Override
    public void displayProfile() {
        System.out.println("=== Regular User Profile ===");
        System.out.println("Username: " + getUsername());
        System.out.println("User Type: Regular User");
        System.out.println("Posts: " + postCount);
        System.out.println("Friends: " + getFriends().size());
    }
    
    // POLYMORPHISM: Override abstract method from parent class
    @Override
    public String getUserType() {
        return "Regular User";
    }
    
    // Regular user specific method
    public void incrementPostCount() {
        this.postCount++;
    }
    
    public int getPostCount() {
        return postCount;
    }
    
    // Regular users can create basic posts
    public void createPost(String content) {
        System.out.println(getUsername() + " created a post: " + content);
        incrementPostCount();
    }
}