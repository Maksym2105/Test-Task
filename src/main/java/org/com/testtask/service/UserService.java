package org.com.testtask.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.com.testtask.config.DataSourceConfig;
import org.com.testtask.config.DataSourceConfig.DataSourceProperties;
import org.com.testtask.model.User;
import org.com.testtask.strategy.DatabaseStrategy;
import org.com.testtask.strategy.DatabaseStrategyFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private final DataSourceConfig dataSourceConfig;
    private final DatabaseStrategyFactory strategyFactory;
    private final Executor executor = Executors.newFixedThreadPool(10);

    public List<User> getAllUsers() {
        List<User> allUsers = new ArrayList<>();
        List<CompletableFuture<List<User>>> futures = new ArrayList<>();

        for (DataSourceProperties dataSource : dataSourceConfig.getSources()) {
            CompletableFuture<List<User>> future = CompletableFuture.supplyAsync(() -> {
                try {
                    DatabaseStrategy strategy = strategyFactory.getStrategy(dataSource.getStrategy());
                    log.info("Fetching users from data source: {} using strategy: {}",
                            dataSource.getName(), strategy.getStrategyName());
                    return strategy.fetchUsers(dataSource);
                } catch (Exception e) {
                    log.error("Error fetching users from data source: {}", dataSource.getName(), e);
                    return new ArrayList<User>();
                }
            }, executor);

            futures.add(future);
        }

        for (CompletableFuture<List<User>> future : futures) {
            try {
                List<User> users = future.get();
                allUsers.addAll(users);
            } catch (Exception e) {
                log.error("Error waiting for data source completion", e);
            }
        }

        log.info("Aggregated {} users from {} data sources", allUsers.size(), dataSourceConfig.getSources().size());
        return allUsers;
    }
}
