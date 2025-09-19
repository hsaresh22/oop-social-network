package com.socialnetwork.users;

/**
 * BusinessUser class demonstrates INHERITANCE from User base class.
 * Represents a business account with additional features like company information.
 */
public class BusinessUser extends User {
    private String companyName;
    private String industry;
    private boolean isVerified;
    
    public BusinessUser(String username, String companyName) {
        super(username); // Call parent constructor
        this.companyName = companyName;
        this.industry = "General";
        this.isVerified = false;
    }
    
    public BusinessUser(String username, String companyName, String industry) {
        this(username, companyName);
        this.industry = industry;
    }
    
    // POLYMORPHISM: Override abstract method from parent class
    @Override
    public void displayProfile() {
        System.out.println("=== Business User Profile ===");
        System.out.println("Username: " + getUsername());
        System.out.println("Company: " + companyName);
        System.out.println("Industry: " + industry);
        System.out.println("Verified: " + (isVerified ? "YES" : "NO"));
        System.out.println("Followers: " + getFriends().size());
    }
    
    // POLYMORPHISM: Override abstract method from parent class
    @Override
    public String getUserType() {
        return "Business User";
    }
    
    // Business-specific methods
    public void verifyAccount() {
        this.isVerified = true;
        System.out.println(companyName + " account has been verified!");
    }
    
    public void createBusinessPost(String content, String promotionType) {
        System.out.println("[" + promotionType + "] " + companyName + ": " + content);
    }
    
    public void sponsorPost(String content, double budget) {
        System.out.println("SPONSORED by " + companyName + " ($" + budget + "): " + content);
    }
    
    // ENCAPSULATION: Getters for private fields
    public String getCompanyName() {
        return companyName;
    }
    
    public String getIndustry() {
        return industry;
    }
    
    public boolean isVerified() {
        return isVerified;
    }
}