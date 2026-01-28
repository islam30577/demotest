package com.example.testdemo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
class TestdemoApplicationTests {
    
    @Test
    void contextLoads() {
       
    }
    
    @Test
    void testApplicationStarts() {
        
        TestdemoApplication.main(new String[]{});
    }
}