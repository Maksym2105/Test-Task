package org.com.testtask.strategy;

import lombok.extern.slf4j.Slf4j;
import org.com.testtask.config.DataSourceConfig.DataSourceProperties;
import org.com.testtask.model.User;
import org.springframework.stereotype.Component;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Slf4j
@Component
public class PostgresStrategy implements DatabaseStrategy {

    @Override
    public boolean supports(String strategy) {
        return "postgres".equalsIgnoreCase(strategy);
    }

    @Override
    public List<User> fetchUsers(DataSourceProperties dataSource) {
        List<User> users = new ArrayList<>();

        try (Connection connection = DriverManager.getConnection(
                dataSource.getUrl(),
                dataSource.getUser(),
                dataSource.getPassword())) {

            String query = buildQuery(dataSource);
            log.debug("Executing query: {} for data source: {}", query, dataSource.getName());

            try (PreparedStatement statement = connection.prepareStatement(query);
                 ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    User user = mapResultSetToUser(resultSet, dataSource.getMapping());
                    users.add(user);
                }
            }

        } catch (SQLException e) {
            log.error("Error fetching users from data source: {}", dataSource.getName(), e);
        }

        return users;
    }

    @Override
    public String getStrategyName() {
        return "postgres";
    }

    private String buildQuery(DataSourceProperties dataSource) {
        String table = dataSource.getTable();
        String idColumn = dataSource.getMapping().get("id");
        String usernameColumn = dataSource.getMapping().get("username");
        String nameColumn = dataSource.getMapping().get("name");
        String surnameColumn = dataSource.getMapping().get("surname");

        return String.format("SELECT %s, %s, %s, %s FROM %s",
                idColumn, usernameColumn, nameColumn, surnameColumn, table);
    }

    private User mapResultSetToUser(ResultSet resultSet, Map<String, String> mapping) throws SQLException {
        return new User(
                resultSet.getString(mapping.get("id")),
                resultSet.getString(mapping.get("username")),
                resultSet.getString(mapping.get("name")),
                resultSet.getString(mapping.get("surname"))
        );
    }
}
