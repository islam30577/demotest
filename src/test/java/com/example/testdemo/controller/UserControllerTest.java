package com.example.testdemo.controller;

import com.example.testdemo.model.User;
import com.example.testdemo.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import java.util.Arrays;
import java.util.Optional;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
@AutoConfigureMockMvc(addFilters = true) // Важно для Security
public class UserControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private UserService userService;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    @Test
    public void testGetAllUsers() throws Exception {
        User user1 = new User("user1", "user1@test.com", "pass1");
        User user2 = new User("user2", "user2@test.com", "pass2");
        
        when(userService.getAllUsers()).thenReturn(Arrays.asList(user1, user2));
        
        mockMvc.perform(get("/api/users"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.length()").value(2))
               .andExpect(jsonPath("$[0].username").value("user1"))
               .andExpect(jsonPath("$[1].username").value("user2"));
    }
    
    @Test
    public void testGetUserById_Found() throws Exception {
        User user = new User("testuser", "test@example.com", "password");
        user.setId(1L);
        
        when(userService.getUserById(1L)).thenReturn(Optional.of(user));
        
        mockMvc.perform(get("/api/users/1"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.id").value(1))
               .andExpect(jsonPath("$.username").value("testuser"));
    }
    
    @Test
    public void testGetUserById_NotFound() throws Exception {
        when(userService.getUserById(999L)).thenReturn(Optional.empty());
        
        mockMvc.perform(get("/api/users/999"))
               .andExpect(status().isNotFound());
    }
    
    @Test
    public void testCreateUser_Success() throws Exception {
        User user = new User("newuser", "new@example.com", "password");
        user.setId(1L);
        
        when(userService.userExists("newuser")).thenReturn(false);
        when(userService.createUser(any(User.class))).thenReturn(user);
        
        mockMvc.perform(post("/api/users")
               .contentType(MediaType.APPLICATION_JSON)
               .content(objectMapper.writeValueAsString(user)))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.id").value(1))
               .andExpect(jsonPath("$.username").value("newuser"));
    }
    
    @Test
    public void testCreateUser_UsernameExists() throws Exception {
        User user = new User("existing", "test@example.com", "pass");
        
        when(userService.userExists("existing")).thenReturn(true);
        
        mockMvc.perform(post("/api/users")
               .contentType(MediaType.APPLICATION_JSON)
               .content(objectMapper.writeValueAsString(user)))
               .andExpect(status().isBadRequest());
    }
    
    @Test
    public void testDeleteUser_Success() throws Exception {
        when(userService.deleteUser(1L)).thenReturn(true);
        
        mockMvc.perform(delete("/api/users/1"))
               .andExpect(status().isOk());
    }
    
    @Test
    public void testDeleteUser_NotFound() throws Exception {
        when(userService.deleteUser(999L)).thenReturn(false);
        
        mockMvc.perform(delete("/api/users/999"))
               .andExpect(status().isNotFound());
    }
}