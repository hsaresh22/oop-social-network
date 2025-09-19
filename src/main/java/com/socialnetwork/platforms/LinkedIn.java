package com.socialnetwork.platforms;

import com.socialnetwork.users.User;
import com.socialnetwork.users.BusinessUser;

/**
 * LinkedIn class demonstrates INHERITANCE from SocialMediaPlatform.
 * Represents LinkedIn with its professional networking focus.
 * 
 * INHERITANCE: Extends SocialMediaPlatform and inherits common functionality
 * POLYMORPHISM: Provides LinkedIn-specific implementations of abstract methods
 */
public class LinkedIn extends SocialMediaPlatform {
    private boolean isProfessionalNetwork;
    private String primaryFeature;
    private int jobPostings;
    
    public LinkedIn() {
        super("LinkedIn"); // Call parent constructor
        this.isProfessionalNetwork = true;
        this.primaryFeature = "Professional Networking";
        this.jobPostings = 0;
    }
    
    // POLYMORPHISM: Override abstract method with LinkedIn-specific implementation
    @Override
    public void connectUsers(User user1, User user2) {
        System.out.println("[CONNECT] LinkedIn: " + user1.getUsername() + " and " + 
                          user2.getUsername() + " are now connected professionally!");
        
        // LinkedIn-specific connection logic
        System.out.println("[PROFESSIONAL] Professional relationship established");
        System.out.println("[SKILLS] They can now endorse each other's skills");
        
        if (user1 instanceof BusinessUser || user2 instanceof BusinessUser) {
            System.out.println("[BUSINESS] Business networking opportunity created");
        }
        
        user1.sendFriendRequest(user2);
    }
    
    // POLYMORPHISM: Override abstract method with LinkedIn-specific implementation
    @Override
    public void shareContent(User user, String content) {
        System.out.println("[LINKEDIN] LinkedIn Post by " + user.getUsername() + ":");
        System.out.println("\"" + content + "\"");
        System.out.println("[NETWORK] Shared to professional network");
        
        // LinkedIn-specific sharing features
        System.out.println("[ENGAGEMENT] Professional engagement tracking");
        System.out.println("[AUDIENCE] Audience: Professional connections and industry peers");
        System.out.println("[IMPACT] Career impact: High visibility in professional circles");
    }
    
    // POLYMORPHISM: Override abstract method with LinkedIn-specific implementation
    @Override
    public void displayPlatformInfo() {
        System.out.println("\n[LINKEDIN] === LINKEDIN PLATFORM INFO ===");
        System.out.println("Platform: " + getPlatformName());
        System.out.println("Type: " + getPlatformType());
        System.out.println("Total Users: " + getTotalUsers());
        System.out.println("Primary Feature: " + primaryFeature);
        System.out.println("Professional Network: " + (isProfessionalNetwork ? "Yes" : "No"));
        System.out.println("Job Postings: " + jobPostings);
        System.out.println("Status: " + (isActive() ? "Active" : "Inactive"));
        System.out.println("Key Features:");
        System.out.println("  - Professional Connections");
        System.out.println("  - Job Search & Recruitment");
        System.out.println("  - Industry News");
        System.out.println("  - Skill Endorsements");
        System.out.println("  - Company Pages");
        System.out.println("  - Professional Content Sharing");
    }
    
    // POLYMORPHISM: Override abstract method
    @Override
    public String getPlatformType() {
        return "Professional Networking Platform";
    }
    
    // LinkedIn-specific methods
    public void postJob(BusinessUser company, String jobTitle, String description) {
        jobPostings++;
        System.out.println("[JOB] " + company.getCompanyName() + 
                          " posted job: " + jobTitle);
        System.out.println("Description: " + description);
        System.out.println("Job ID: #" + jobPostings);
        System.out.println("[POSTED] Posted to LinkedIn Jobs board");
    }
    
    public void endorseSkill(User endorser, User endorsed, String skill) {
        System.out.println("[STAR] " + endorser.getUsername() + 
                          " endorsed " + endorsed.getUsername() + 
                          " for: " + skill);
        System.out.println("[CREDIBILITY] Professional credibility increased");
    }
    
    public void writeRecommendation(User recommender, User recommended) {
        System.out.println("[WRITE] " + recommender.getUsername() + 
                          " wrote a professional recommendation for " + 
                          recommended.getUsername());
        System.out.println("[PROFILE] Career profile enhanced");
    }
    
    public void followCompany(User user, BusinessUser company) {
        System.out.println("[FOLLOW] " + user.getUsername() + 
                          " started following " + company.getCompanyName());
        System.out.println("[UPDATES] Will receive company updates and job notifications");
    }
    
    public void shareArticle(User user, String articleTitle, String content) {
        System.out.println("[ARTICLE] " + user.getUsername() + 
                          " published article: " + articleTitle);
        System.out.println("[ENGAGEMENT] Professional audience engagement expected");
        shareContent(user, content);
    }
    
    // Override the inherited addUser method to add LinkedIn-specific welcome
    @Override
    public void addUser(User user) {
        super.addUser(user); // Call parent implementation
        System.out.println("[WELCOME] Welcome to LinkedIn, " + user.getUsername() + "!");
        System.out.println("[TIP] Tip: Complete your profile and connect with colleagues");
        
        if (user instanceof BusinessUser) {
            BusinessUser business = (BusinessUser) user;
            System.out.println("[BUSINESS] Business features available for " + 
                              business.getCompanyName());
        }
    }
    
    public int getJobPostings() {
        return jobPostings;
    }
}