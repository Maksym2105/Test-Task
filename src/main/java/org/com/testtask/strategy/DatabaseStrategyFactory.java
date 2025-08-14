package org.com.testtask.strategy;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DatabaseStrategyFactory {

    private final List<DatabaseStrategy> strategies;

    public DatabaseStrategy getStrategy(String strategyName) {
        return strategies.stream()
                .filter(strategy -> strategy.supports(strategyName))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unsupported database strategy: " + strategyName));
    }
}
