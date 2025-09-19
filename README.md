# Social Network OOP Demo Project

## Overview

This Java project demonstrates the four fundamental Object-Oriented Programming (OOP) principles through a social network simulation:

1. **Inheritance** - User and Post class hierarchies
2. **Polymorphism** - Method overriding and runtime method resolution
3. **Encapsulation** - Data hiding and controlled access
4. **Abstraction** - Abstract classes and interfaces

## Project Structure

```
src/main/java/com/socialnetwork/
├── SocialNetworkDemo.java          # Main demonstration class
├── users/
│   ├── User.java                   # Abstract base class (Inheritance, Encapsulation)
│   ├── RegularUser.java           # Concrete implementation (Inheritance, Polymorphism)
│   ├── BusinessUser.java          # Concrete implementation (Inheritance, Polymorphism)
│   └── AdminUser.java             # Concrete implementation (Inheritance, Polymorphism)
├── posts/
│   ├── Post.java                   # Abstract base class (Inheritance, Encapsulation)
│   ├── TextPost.java              # Concrete implementation (Inheritance, Polymorphism)
│   ├── ImagePost.java             # Concrete implementation (Inheritance, Polymorphism)
│   └── VideoPost.java             # Concrete implementation (Inheritance, Polymorphism)
├── platforms/
│   ├── SocialMediaPlatform.java   # Abstract base class (Abstraction)
│   ├── Facebook.java              # Concrete implementation (Inheritance, Polymorphism)
│   └── LinkedIn.java              # Concrete implementation (Inheritance, Polymorphism)
└── feed/
    └── NewsFeed.java               # Demonstrates Polymorphism in action
```

## OOP Principles Demonstrated

### 1. Inheritance

-   **User hierarchy**: `User` → `RegularUser`, `BusinessUser`, `AdminUser`
-   **Post hierarchy**: `Post` → `TextPost`, `ImagePost`, `VideoPost`
-   **Platform hierarchy**: `SocialMediaPlatform` → `Facebook`, `LinkedIn`

### 2. Polymorphism

-   Method overriding: Each subclass provides its own implementation of `display()`, `getUserType()`, `getPostType()`
-   Runtime polymorphism: Same method calls produce different outputs based on object type
-   Demonstrated in `NewsFeed.displayPosts()` method

### 3. Encapsulation

-   Private fields with public getter/setter methods
-   Data validation and protection
-   Internal implementation details hidden from external classes

### 4. Abstraction

-   Abstract classes: `User`, `Post`, `SocialMediaPlatform`
-   Abstract methods that must be implemented by subclasses
-   Common interface hiding implementation complexity

## Key Features

### User Types

-   **RegularUser**: Basic social networking features
-   **BusinessUser**: Additional business-specific features (company info, verification)
-   **AdminUser**: Administrative privileges (moderation, user management)

### Post Types

-   **TextPost**: Simple text content with word count analytics
-   **ImagePost**: Image sharing with metadata and filters
-   **VideoPost**: Video content with duration and quality settings

### Platform Types

-   **Facebook**: Social networking with friends, business pages, events
-   **LinkedIn**: Professional networking with job postings, endorsements

## How to Run

1. Compile the project:

```bash
javac -d out src/main/java/com/socialnetwork/*.java src/main/java/com/socialnetwork/*/*.java
```

2. Run the demonstration:

```bash
java -cp out com.socialnetwork.SocialNetworkDemo
```

## Learning Objectives

By studying this project, you will understand:

1. **How inheritance promotes code reuse** - Common functionality in base classes
2. **How polymorphism enables flexible design** - Same interface, different behaviors
3. **How encapsulation protects data integrity** - Controlled access to object state
4. **How abstraction simplifies complex systems** - Hide implementation details behind clean interfaces

## Code Examples

### Inheritance Example

```java
// Base class
public abstract class User {
    private String username;
    public abstract void displayProfile();
}

// Derived class
public class RegularUser extends User {
    @Override
    public void displayProfile() {
        // Specific implementation for regular users
    }
}
```

### Polymorphism Example

```java
List<Post> posts = Arrays.asList(
    new TextPost("Hello!", user),
    new ImagePost("pic.jpg", "Caption", user),
    new VideoPost("video.mp4", "Description", user, 120)
);

// Same method, different behaviors
for (Post post : posts) {
    post.display(); // Calls the appropriate display() method
}
```

### Encapsulation Example

```java
public class User {
    private String passwordHash; // Private - cannot be accessed directly

    public void sendFriendRequest(User user) { // Public interface
        // Controlled access to functionality
    }
}
```

### Abstraction Example

```java
// Abstract base class
public abstract class SocialMediaPlatform {
    public abstract void connectUsers(User user1, User user2);
}

// Concrete implementations
SocialMediaPlatform facebook = new Facebook();
SocialMediaPlatform linkedin = new LinkedIn();

// Same interface, different implementations
facebook.connectUsers(user1, user2); // Facebook-specific connection
linkedin.connectUsers(user1, user2); // LinkedIn-specific connection
```

## Educational Value

This project serves as a comprehensive example of OOP principles in action, showing:

-   Real-world application of OOP concepts
-   How the four principles work together
-   Best practices for object-oriented design
-   Clean, maintainable code structure

Perfect for students learning OOP concepts or developers wanting to see practical implementations of object-oriented design patterns.
