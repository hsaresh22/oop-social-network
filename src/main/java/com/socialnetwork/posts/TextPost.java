package com.socialnetwork.posts;

import com.socialnetwork.users.User;

/**
 * TextPost class demonstrates INHERITANCE from Post base class.
 * Represents a simple text-based social media post.
 * 
 * INHERITANCE: Extends Post class and inherits all its properties and methods
 * POLYMORPHISM: Provides specific implementation of abstract display() method
 */
public class TextPost extends Post {
    
    public TextPost(String content, User author) {
        super(content, author); // Call parent constructor
    }
    
    // POLYMORPHISM: Override abstract method from parent class
    @Override
    public void display() {
        System.out.println("[TEXT] TEXT POST");
        System.out.println("\"" + getContent() + "\"");
    }
    
    // POLYMORPHISM: Override abstract method from parent class
    @Override
    public String getPostType() {
        return "Text Post";
    }
    
    // Text post specific method
    public int getWordCount() {
        return getContent().split("\\s+").length;
    }
    
    public boolean isLongPost() {
        return getWordCount() > 50;
    }
    
    // Override the display for enhanced text post features
    public void displayWithAnalytics() {
        display();
        System.out.println("Word count: " + getWordCount());
        System.out.println("Long post: " + (isLongPost() ? "Yes" : "No"));
    }
}