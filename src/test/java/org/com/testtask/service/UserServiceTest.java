package org.com.testtask.service;

import org.com.testtask.config.DataSourceConfig;
import org.com.testtask.config.DataSourceConfig.DataSourceProperties;
import org.com.testtask.model.User;
import org.com.testtask.strategy.DatabaseStrategy;
import org.com.testtask.strategy.DatabaseStrategyFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    
    @Mock
    private DataSourceConfig dataSourceConfig;
    
    @Mock
    private DatabaseStrategyFactory strategyFactory;
    
    @Mock
    private DatabaseStrategy mockStrategy;
    
    private UserService userService;
    
    @BeforeEach
    void setUp() {
        userService = new UserService(dataSourceConfig, strategyFactory);
    }
    
    @Test
    void testGetAllUsers() {
        // Given
        DataSourceProperties dataSource1 = createDataSourceProperties("db1", "postgres");
        DataSourceProperties dataSource2 = createDataSourceProperties("db2", "mysql");
        
        List<DataSourceProperties> dataSources = Arrays.asList(dataSource1, dataSource2);
        when(dataSourceConfig.getSources()).thenReturn(dataSources);
        
        when(strategyFactory.getStrategy("postgres")).thenReturn(mockStrategy);
        when(strategyFactory.getStrategy("mysql")).thenReturn(mockStrategy);
        
        List<User> users1 = Arrays.asList(
            new User("1", "user1", "John", "Doe"),
            new User("2", "user2", "Jane", "Smith")
        );
        List<User> users2 = Arrays.asList(
            new User("3", "user3", "Bob", "Johnson"),
            new User("4", "user4", "Alice", "Brown")
        );
        
        when(mockStrategy.fetchUsers(dataSource1)).thenReturn(users1);
        when(mockStrategy.fetchUsers(dataSource2)).thenReturn(users2);
        
        // When
        List<User> result = userService.getAllUsers();
        
        // Then
        assertNotNull(result);
        assertEquals(4, result.size());
        assertTrue(result.stream().anyMatch(u -> u.getId().equals("1")));
        assertTrue(result.stream().anyMatch(u -> u.getId().equals("3")));
    }
    
    private DataSourceProperties createDataSourceProperties(String name, String strategy) {
        DataSourceProperties props = new DataSourceProperties();
        props.setName(name);
        props.setStrategy(strategy);
        props.setUrl("jdbc:test://localhost:5432/test");
        props.setTable("users");
        props.setUser("testuser");
        props.setPassword("testpass");
        
        Map<String, String> mapping = new HashMap<>();
        mapping.put("id", "user_id");
        mapping.put("username", "login");
        mapping.put("name", "first_name");
        mapping.put("surname", "last_name");
        props.setMapping(mapping);
        
        return props;
    }
}
