package com.socialnetwork.posts;

import com.socialnetwork.users.User;

/**
 * VideoPost class demonstrates INHERITANCE from Post base class.
 * Represents a video-based social media post with duration and quality settings.
 * 
 * INHERITANCE: Extends Post class and adds video-specific functionality
 * ENCAPSULATION: Private fields for video-specific data
 */
public class VideoPost extends Post {
    // ENCAPSULATION: Private fields specific to video posts
    private String videoUrl;
    private int durationSeconds;
    private String resolution;
    private boolean autoPlay;
    
    public VideoPost(String videoUrl, String caption, User author, int durationSeconds) {
        super(caption, author); // Call parent constructor with caption as content
        this.videoUrl = videoUrl;
        this.durationSeconds = durationSeconds;
        this.resolution = "720p"; // Default resolution
        this.autoPlay = false;
    }
    
    public VideoPost(String videoUrl, String caption, User author, int durationSeconds, String resolution) {
        this(videoUrl, caption, author, durationSeconds);
        this.resolution = resolution;
    }
    
    // POLYMORPHISM: Override abstract method from parent class
    @Override
    public void display() {
        System.out.println("[VIDEO] VIDEO POST");
        System.out.println("Video: " + videoUrl);
        System.out.println("Duration: " + formatDuration(durationSeconds));
        System.out.println("Resolution: " + resolution);
        System.out.println("Caption: \"" + getContent() + "\"");
        System.out.println("Auto-play: " + (autoPlay ? "ON" : "OFF"));
    }
    
    // POLYMORPHISM: Override abstract method from parent class
    @Override
    public String getPostType() {
        return "Video Post";
    }
    
    // Video post specific methods
    public String getVideoUrl() {
        return videoUrl;
    }
    
    public int getDurationSeconds() {
        return durationSeconds;
    }
    
    public String getResolution() {
        return resolution;
    }
    
    public boolean isAutoPlay() {
        return autoPlay;
    }
    
    public void setAutoPlay(boolean autoPlay) {
        this.autoPlay = autoPlay;
    }
    
    public boolean isShortVideo() {
        return durationSeconds <= 60; // Videos under 1 minute
    }
    
    public boolean isHighDefinition() {
        return resolution.equals("1080p") || resolution.equals("4K");
    }
    
    public void playVideo() {
        System.out.println("[PLAY] Playing video: " + videoUrl);
        System.out.println("Duration: " + formatDuration(durationSeconds));
    }
    
    public void pauseVideo() {
        System.out.println("[PAUSE] Video paused");
    }
    
    // Private helper method to format duration
    private String formatDuration(int seconds) {
        int minutes = seconds / 60;
        int remainingSeconds = seconds % 60;
        return String.format("%02d:%02d", minutes, remainingSeconds);
    }
    
    // Method to display with video analytics
    public void displayWithAnalytics() {
        display();
        System.out.println("Video Type: " + (isShortVideo() ? "Short Video" : "Long Video"));
        System.out.println("Quality: " + (isHighDefinition() ? "HD" : "Standard"));
        System.out.println("Estimated Data Usage: " + estimateDataUsage() + " MB");
    }
    
    // Estimate data usage based on duration and resolution
    private double estimateDataUsage() {
        double baseRate = 0.5; // MB per second for 720p
        if (resolution.equals("1080p")) {
            baseRate = 1.0;
        } else if (resolution.equals("4K")) {
            baseRate = 4.0;
        }
        return durationSeconds * baseRate;
    }
}