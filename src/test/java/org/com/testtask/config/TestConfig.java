package org.com.testtask.config;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.containers.OracleContainer;

@TestConfiguration
public class TestConfig {
    
    @Bean
    @Primary
    public PostgreSQLContainer<?> postgresContainer() {
        PostgreSQLContainer<?> container = new PostgreSQLContainer<>("postgres:15")
                .withDatabaseName("test_users_db")
                .withUsername("testuser")
                .withPassword("testpass");
        container.start();
        return container;
    }
    
    @Bean
    @Primary
    public MySQLContainer<?> mysqlContainer() {
        MySQLContainer<?> container = new MySQLContainer<>("mysql:8.0")
                .withDatabaseName("test_legacy_users")
                .withUsername("testuser")
                .withPassword("testpass");
        container.start();
        return container;
    }
    
    @Bean
    @Primary
    public OracleContainer oracleContainer() {
        OracleContainer container = new OracleContainer("gvenzl/oracle-xe:21")
                .withUsername("testuser")
                .withPassword("testpass");
        container.start();
        return container;
    }
}
