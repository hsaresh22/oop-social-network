package com.socialnetwork.posts;

import com.socialnetwork.users.User;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Abstract base class for all posts in the social network.
 * Demonstrates INHERITANCE and ABSTRACTION principles.
 * 
 * ABSTRACTION: Defines common post behavior while leaving specific display to subclasses
 * ENCAPSULATION: Private fields with controlled access through methods
 */
public abstract class Post {
    // ENCAPSULATION: Private fields to protect data integrity
    private String content;
    private User author;
    private LocalDateTime timestamp;
    private int likes;
    private int shares;
    
    // Protected constructor - only subclasses can create instances
    protected Post(String content, User author) {
        this.content = content;
        this.author = author;
        this.timestamp = LocalDateTime.now();
        this.likes = 0;
        this.shares = 0;
    }
    
    // ENCAPSULATION: Public interface methods
    public String getContent() {
        return content;
    }
    
    public User getAuthor() {
        return author;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    
    public int getLikes() {
        return likes;
    }
    
    public int getShares() {
        return shares;
    }
    
    // Common post operations
    public void like() {
        this.likes++;
        System.out.println("Post liked! Total likes: " + likes);
    }
    
    public void share() {
        this.shares++;
        System.out.println("Post shared! Total shares: " + shares);
    }
    
    // ABSTRACTION: Abstract method that subclasses must implement
    // This enables POLYMORPHISM - different post types display differently
    public abstract void display();
    
    // ABSTRACTION: Abstract method for post-specific information
    public abstract String getPostType();
    
    // Common method that uses the abstract display method
    public void showPost() {
        System.out.println("\n" + "=".repeat(50));
        display(); // POLYMORPHISM: Calls the appropriate subclass implementation
        System.out.println("Posted by: " + author.getUsername() + " (" + author.getUserType() + ")");
        System.out.println("Time: " + timestamp.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
        System.out.println("<3 " + likes + " likes | [SHARE] " + shares + " shares");
        System.out.println("=".repeat(50));
    }
}