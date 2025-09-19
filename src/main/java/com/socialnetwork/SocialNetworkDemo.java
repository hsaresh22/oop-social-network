package com.socialnetwork;

import com.socialnetwork.users.*;
import com.socialnetwork.posts.*;
import com.socialnetwork.platforms.*;
import com.socialnetwork.feed.NewsFeed;
import java.util.Arrays;
import java.util.List;

/**
 * SocialNetworkDemo - Main class demonstrating all OOP principles
 * 
 * This class demonstrates:
 * 1. INHERITANCE - Different user types and post types extending base classes
 * 2. POLYMORPHISM - Same methods working with different object types
 * 3. ENCAPSULATION - Data hiding and controlled access through methods
 * 4. ABSTRACTION - Abstract classes defining contracts for implementations
 * 
 * @author OOP Demo Project
 * @version 1.0
 */
public class SocialNetworkDemo {
    public static void main(String[] args) {
        System.out.println("[START] === SOCIAL NETWORK OOP DEMONSTRATION ===\n");
        
        // =================================================================
        // INHERITANCE DEMONSTRATION
        // =================================================================
        System.out.println("[LESSON] 1. INHERITANCE DEMONSTRATION");
        System.out.println("Creating different types of users that inherit from User base class:\n");
        
        // Create different types of users (Inheritance)
        RegularUser john = new RegularUser("john_doe");
        BusinessUser techCorp = new BusinessUser("techcorp", "Tech Corporation");
        AdminUser admin = new AdminUser("admin_sarah");
        
        // Show that all users inherit common User behavior
        System.out.println("All users inherit from User class:");
        System.out.println("- " + john.toString());
        System.out.println("- " + techCorp.toString());
        System.out.println("- " + admin.toString());
        
        // =================================================================
        // POLYMORPHISM DEMONSTRATION WITH POSTS
        // =================================================================
        System.out.println("\n[LESSON] 2. POLYMORPHISM DEMONSTRATION");
        System.out.println("Creating different types of posts that all inherit from Post base class:\n");
        
        // Create different types of posts (Polymorphism)
        List<Post> posts = Arrays.asList(
            new TextPost("Hello everyone!", john),
            new ImagePost("vacation.jpg", "Great vacation!", john),
            new VideoPost("demo.mp4", "Product Demo", techCorp, 120)
        );
        
        // Display all posts using polymorphism
        NewsFeed feed = new NewsFeed();
        feed.displayPosts(posts); // Same method, different outputs
        
        // =================================================================
        // ABSTRACTION DEMONSTRATION WITH PLATFORMS
        // =================================================================
        System.out.println("\n[LESSON] 3. ABSTRACTION DEMONSTRATION");
        System.out.println("Using different platforms through common SocialMediaPlatform interface:\n");
        
        // Use different platforms (Abstraction)
        SocialMediaPlatform facebook = new Facebook();
        SocialMediaPlatform linkedin = new LinkedIn();
        
        // Add users to platforms
        facebook.addUser(john);
        facebook.addUser(techCorp);
        linkedin.addUser(john);
        linkedin.addUser(techCorp);
        
        // Same method calls, different platform-specific behavior
        facebook.connectUsers(john, techCorp);
        linkedin.connectUsers(john, techCorp);
        
        // Display platform information using polymorphism
        facebook.displayPlatformInfo();
        linkedin.displayPlatformInfo();
        
        // =================================================================
        // ENCAPSULATION DEMONSTRATION
        // =================================================================
        System.out.println("\n[LESSON] 4. ENCAPSULATION DEMONSTRATION");
        System.out.println("Demonstrating data protection and controlled access:\n");
        
        // Encapsulation in action
        john.sendFriendRequest(techCorp); // Public interface
        // john.passwordHash = "hack"; // This would cause compilation error!
        
        System.out.println("[OK] User data is protected - private fields cannot be accessed directly");
        System.out.println("[OK] Public methods provide controlled access to user operations");
        System.out.println("[OK] Password hash is encapsulated and cannot be modified externally");
        
        // Show that we can only access data through public methods
        System.out.println("Accessing user data through public interface:");
        System.out.println("- John's username: " + john.getUsername());
        System.out.println("- John's friends count: " + john.getFriends().size());
        System.out.println("- Cannot access: passwordHash (private field)");
        
        // =================================================================
        // ADDITIONAL DEMONSTRATIONS
        // =================================================================
        demonstratePolymorphismInDetail(posts, feed);
        demonstrateInheritanceFeatures(john, techCorp, admin);
        demonstratePlatformAbstraction(facebook, linkedin, john, techCorp);
        
        System.out.println("\n[COMPLETE] === OOP DEMONSTRATION COMPLETE ===");
        System.out.println("All four OOP principles successfully demonstrated!");
    }
    
    /**
     * Detailed demonstration of polymorphism with different post types
     */
    private static void demonstratePolymorphismInDetail(List<Post> posts, NewsFeed feed) {
        System.out.println("\n[LESSON] DETAILED POLYMORPHISM DEMONSTRATION");
        System.out.println("Same methods, different behaviors based on object type:\n");
        
        // Show that the same method call produces different outputs
        for (Post post : posts) {
            System.out.println("Post type: " + post.getClass().getSimpleName());
            post.display(); // POLYMORPHISM: Different display() implementations
            System.out.println("Post classification: " + post.getPostType());
            System.out.println();
        }
        
        // Demonstrate polymorphism with filtering
        feed.displayPostsByType(posts, "Image");
        feed.displayPostsByAuthor(posts, "john_doe");
    }
    
    /**
     * Demonstration of inheritance-specific features
     */
    private static void demonstrateInheritanceFeatures(RegularUser john, BusinessUser techCorp, AdminUser admin) {
        System.out.println("\n[LESSON] INHERITANCE FEATURES DEMONSTRATION");
        System.out.println("Each user type has inherited and specific capabilities:\n");
        
        // Show inherited behavior (all users can display profile)
        john.displayProfile();
        techCorp.displayProfile();
        admin.displayProfile();
        
        // Show specific behavior for each type
        System.out.println("\nType-specific behaviors:");
        john.createPost("Just inherited some great OOP concepts!");
        techCorp.createBusinessPost("New product launch!", "PROMOTION");
        admin.moderatePost("POST123", "Inappropriate content");
    }
    
    /**
     * Demonstration of abstraction with platform-specific implementations
     */
    private static void demonstratePlatformAbstraction(SocialMediaPlatform facebook, 
                                                     SocialMediaPlatform linkedin, 
                                                     RegularUser john, 
                                                     BusinessUser techCorp) {
        System.out.println("\n[LESSON] ABSTRACTION WITH PLATFORM-SPECIFIC FEATURES");
        System.out.println("Same interface, platform-specific implementations:\n");
        
        // Cast to specific types to access unique features
        if (facebook instanceof Facebook) {
            Facebook fb = (Facebook) facebook;
            fb.createBusinessPage(techCorp);
            fb.createEvent(john, "OOP Learning Session");
        }
        
        if (linkedin instanceof LinkedIn) {
            LinkedIn ln = (LinkedIn) linkedin;
            ln.postJob(techCorp, "Java Developer", "Expert in OOP principles required");
            ln.endorseSkill(john, techCorp, "Object-Oriented Programming");
        }
        
        // Show that we can treat them uniformly through the abstract interface
        System.out.println("\nTreating platforms uniformly through abstraction:");
        facebook.shareContent(john, "Learning OOP is awesome!");
        linkedin.shareContent(john, "Professional development in OOP principles");
    }
}