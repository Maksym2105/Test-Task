package org.com.testtask.strategy;

import org.com.testtask.config.DataSourceConfig.DataSourceProperties;
import org.com.testtask.model.User;

import java.util.List;

public interface DatabaseStrategy {

    boolean supports(String strategy);

    List<User> fetchUsers(DataSourceProperties dataSource);

    String getStrategyName();
}
