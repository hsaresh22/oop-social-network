package com.socialnetwork.feed;

import com.socialnetwork.posts.Post;
import java.util.List;
import java.util.ArrayList;

/**
 * NewsFeed class demonstrates POLYMORPHISM in action.
 * Shows how the same method can work with different types of posts
 * without knowing their specific implementation details.
 * 
 * POLYMORPHISM: displayPosts() method works with any Post subclass
 * ENCAPSULATION: Private methods for internal feed management
 */
public class NewsFeed {
    // ENCAPSULATION: Private field to store feed data
    private List<Post> cachedPosts;
    private String feedType;
    
    public NewsFeed() {
        this.cachedPosts = new ArrayList<>();
        this.feedType = "General Feed";
    }
    
    public NewsFeed(String feedType) {
        this();
        this.feedType = feedType;
    }
    
    /**
     * POLYMORPHISM DEMONSTRATION:
     * This method accepts a list of Post objects, but each Post can be
     * a TextPost, ImagePost, or VideoPost. The display() method called
     * will be the appropriate one for each specific post type.
     */
    public void displayPosts(List<Post> posts) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("[FEED] " + feedType.toUpperCase() + " - SOCIAL MEDIA FEED");
        System.out.println("=".repeat(60));
        
        if (posts == null || posts.isEmpty()) {
            System.out.println("[EMPTY] No posts to display");
            return;
        }
        
        System.out.println("[COUNT] Displaying " + posts.size() + " posts:\n");
        
        // POLYMORPHISM IN ACTION:
        // Each post.showPost() calls the appropriate display() method
        // based on the actual type of the post object
        for (int i = 0; i < posts.size(); i++) {
            Post post = posts.get(i);
            System.out.println("[POST] Post #" + (i + 1) + " - " + post.getPostType());
            post.showPost(); // POLYMORPHISM: Calls the correct display method
            
            // Demonstrate additional polymorphic behavior
            demonstratePostInteraction(post);
            
            if (i < posts.size() - 1) {
                System.out.println("\n" + "-".repeat(30) + "\n");
            }
        }
        
        // Cache posts for later use
        cachePostsToFeed(posts);
        displayFeedStatistics(posts);
    }
    
    /**
     * POLYMORPHISM: This method works with any Post type
     * Each post type may behave differently when liked/shared
     */
    private void demonstratePostInteraction(Post post) {
        // Simulate some user interactions
        post.like();
        
        // Different post types might have different sharing behaviors
        // but we don't need to know the specific type here
        if (post.getLikes() > 0) {
            post.share();
        }
    }
    
    /**
     * Display various posts in different sorting orders
     * Demonstrates polymorphism with different post arrangements
     */
    public void displayPostsByAuthor(List<Post> posts, String authorUsername) {
        System.out.println("\n[SEARCH] Filtering posts by author: " + authorUsername);
        
        List<Post> filteredPosts = new ArrayList<>();
        for (Post post : posts) {
            if (post.getAuthor().getUsername().equals(authorUsername)) {
                filteredPosts.add(post);
            }
        }
        
        if (filteredPosts.isEmpty()) {
            System.out.println("[EMPTY] No posts found for " + authorUsername);
        } else {
            displayPosts(filteredPosts); // Recursive call with filtered list
        }
    }
    
    /**
     * Display posts of a specific type
     * Demonstrates polymorphism with type filtering
     */
    public void displayPostsByType(List<Post> posts, String postType) {
        System.out.println("\n[SEARCH] Filtering posts by type: " + postType);
        
        List<Post> filteredPosts = new ArrayList<>();
        for (Post post : posts) {
            if (post.getPostType().toLowerCase().contains(postType.toLowerCase())) {
                filteredPosts.add(post);
            }
        }
        
        if (filteredPosts.isEmpty()) {
            System.out.println("[EMPTY] No " + postType + " posts found");
        } else {
            displayPosts(filteredPosts); // Polymorphism: works with any Post subtype
        }
    }
    
    // ENCAPSULATION: Private method for internal operations
    private void cachePostsToFeed(List<Post> posts) {
        cachedPosts.clear();
        cachedPosts.addAll(posts);
    }
    
    // Display analytics about the feed
    private void displayFeedStatistics(List<Post> posts) {
        System.out.println("\n[STATS] === FEED STATISTICS ===");
        System.out.println("Total Posts: " + posts.size());
        
        // Count posts by type using polymorphism
        int textPosts = 0, imagePosts = 0, videoPosts = 0;
        int totalLikes = 0, totalShares = 0;
        
        for (Post post : posts) {
            // POLYMORPHISM: getPostType() returns different values for different classes
            String type = post.getPostType().toLowerCase();
            if (type.contains("text")) textPosts++;
            else if (type.contains("image")) imagePosts++;
            else if (type.contains("video")) videoPosts++;
            
            totalLikes += post.getLikes();
            totalShares += post.getShares();
        }
        
        System.out.println("Text Posts: " + textPosts);
        System.out.println("Image Posts: " + imagePosts);
        System.out.println("Video Posts: " + videoPosts);
        System.out.println("Total Likes: " + totalLikes);
        System.out.println("Total Shares: " + totalShares);
        System.out.println("Engagement Rate: " + 
                          String.format("%.1f%%", (totalLikes + totalShares) * 100.0 / posts.size()));
    }
    
    // Get cached posts
    public List<Post> getCachedPosts() {
        return new ArrayList<>(cachedPosts); // Return copy for encapsulation
    }
    
    public String getFeedType() {
        return feedType;
    }
    
    // Method to refresh feed with new posts
    public void refreshFeed(List<Post> newPosts) {
        System.out.println("\n[REFRESH] Refreshing " + feedType + "...");
        displayPosts(newPosts);
    }
}