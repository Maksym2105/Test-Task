package org.com.testtask.service;

import org.com.testtask.config.TestConfig;
import org.com.testtask.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Testcontainers
@Import(TestConfig.class)
@ActiveProfiles("test")
class UserServiceIntegrationTest {
    
    @Autowired
    private UserService userService;
    
    @Test
    void testGetAllUsersFromMultipleDatabases() throws Exception {
        // This test will verify that the service can aggregate users from multiple databases
        // The actual database setup and data insertion would be handled by Testcontainers
        
        List<User> users = userService.getAllUsers();
        
        // Verify that users are returned
        assertNotNull(users);
        assertTrue(users.size() > 0);
        
        // Verify user structure
        for (User user : users) {
            assertNotNull(user.getId());
            assertNotNull(user.getUsername());
            assertNotNull(user.getName());
            assertNotNull(user.getSurname());
        }
        
        // Log the results for debugging
        System.out.println("Retrieved " + users.size() + " users:");
        users.forEach(user -> System.out.println(user.toString()));
    }
}
