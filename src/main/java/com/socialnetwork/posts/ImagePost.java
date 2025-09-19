package com.socialnetwork.posts;

import com.socialnetwork.users.User;

/**
 * ImagePost class demonstrates INHERITANCE from Post base class.
 * Represents an image-based social media post with caption.
 * 
 * INHERITANCE: Extends Post class and adds image-specific functionality
 * ENCAPSULATION: Private fields for image-specific data
 */
public class ImagePost extends Post {
    // ENCAPSULATION: Private fields specific to image posts
    private String imageUrl;
    private String altText;
    private String imageFormat;
    
    public ImagePost(String imageUrl, String caption, User author) {
        super(caption, author); // Call parent constructor with caption as content
        this.imageUrl = imageUrl;
        this.altText = "Image posted by " + author.getUsername();
        this.imageFormat = extractImageFormat(imageUrl);
    }
    
    public ImagePost(String imageUrl, String caption, User author, String altText) {
        this(imageUrl, caption, author);
        this.altText = altText;
    }
    
    // POLYMORPHISM: Override abstract method from parent class
    @Override
    public void display() {
        System.out.println("[IMAGE] IMAGE POST");
        System.out.println("Image: " + imageUrl + " (" + imageFormat.toUpperCase() + ")");
        System.out.println("Caption: \"" + getContent() + "\"");
        System.out.println("Alt text: " + altText);
    }
    
    // POLYMORPHISM: Override abstract method from parent class
    @Override
    public String getPostType() {
        return "Image Post";
    }
    
    // Image post specific methods
    public String getImageUrl() {
        return imageUrl;
    }
    
    public String getAltText() {
        return altText;
    }
    
    public String getImageFormat() {
        return imageFormat;
    }
    
    public boolean isHighQuality() {
        return imageFormat.equals("png") || imageFormat.equals("tiff");
    }
    
    public void addImageFilter(String filterName) {
        System.out.println("Applied " + filterName + " filter to image: " + imageUrl);
    }
    
    // Private helper method to extract image format
    private String extractImageFormat(String url) {
        int lastDot = url.lastIndexOf('.');
        if (lastDot != -1 && lastDot < url.length() - 1) {
            return url.substring(lastDot + 1).toLowerCase();
        }
        return "unknown";
    }
    
    // Method to display with image metadata
    public void displayWithMetadata() {
        display();
        System.out.println("Format: " + imageFormat.toUpperCase());
        System.out.println("High Quality: " + (isHighQuality() ? "Yes" : "No"));
    }
}