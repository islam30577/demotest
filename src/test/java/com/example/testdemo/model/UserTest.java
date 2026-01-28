package com.example.testdemo.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserTest {
    
    @Test
    public void testUserCreation() {
        User user = new User("testuser", "test@example.com", "password123");
        
        assertEquals("testuser", user.getUsername());
        assertEquals("test@example.com", user.getEmail());
        assertEquals("password123", user.getPassword());
        assertEquals("USER", user.getRole());
    }
    
    @Test
    public void testUserSetters() {
        User user = new User();
        user.setId(1L);
        user.setUsername("john");
        user.setEmail("john@doe.com");
        user.setPassword("secret");
        user.setRole("ADMIN");
        
        assertEquals(1L, user.getId());
        assertEquals("john", user.getUsername());
        assertEquals("john@doe.com", user.getEmail());
        assertEquals("secret", user.getPassword());
        assertEquals("ADMIN", user.getRole());
    }
    
    @Test
    public void testEqualsAndHashCode() {
        User user1 = new User("user1", "user1@test.com", "pass");
        User user2 = new User("user1", "user1@test.com", "pass");
        
        user1.setId(1L);
        user2.setId(1L);
        
        assertEquals(user1, user2);
        assertEquals(user1.hashCode(), user2.hashCode());
    }
}