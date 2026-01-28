package com.example.testdemo.repository;

import com.example.testdemo.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import java.util.Optional;
import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class UserRepositoryTest {
    
    @Autowired
    private TestEntityManager entityManager;
    
    @Autowired
    private UserRepository userRepository;
    
    @Test
    public void testSaveUser() {
        User user = new User("testuser", "test@example.com", "password");
        User saved = userRepository.save(user);
        
        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isGreaterThan(0);
        assertThat(saved.getUsername()).isEqualTo("testuser");
    }
    
    @Test
    public void testFindByUsername() {
        User user = new User("johndoe", "john@example.com", "pass123");
        entityManager.persist(user);
        entityManager.flush();
        
        Optional<User> found = userRepository.findByUsername("johndoe");
        
        assertThat(found).isPresent();
        assertThat(found.get().getEmail()).isEqualTo("john@example.com");
    }
    
    @Test
    public void testFindByUsername_NotFound() {
        Optional<User> found = userRepository.findByUsername("nonexistent");
        assertThat(found).isEmpty();
    }
    
    @Test
    public void testExistsByUsername() {
        User user = new User("existing", "existing@test.com", "pass");
        entityManager.persist(user);
        entityManager.flush();
        
        boolean exists = userRepository.existsByUsername("existing");
        assertThat(exists).isTrue();
        
        boolean notExists = userRepository.existsByUsername("notexist");
        assertThat(notExists).isFalse();
    }
    
    @Test
    public void testDeleteUser() {
        User user = new User("todelete", "delete@test.com", "pass");
        entityManager.persist(user);
        entityManager.flush();
        
        userRepository.delete(user);
        
        Optional<User> deleted = userRepository.findByUsername("todelete");
        assertThat(deleted).isEmpty();
    }
}