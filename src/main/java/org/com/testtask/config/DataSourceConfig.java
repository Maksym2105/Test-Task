package org.com.testtask.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Data
@Component
@ConfigurationProperties(prefix = "data-sources")
public class DataSourceConfig {

    private List<DataSourceProperties> sources;

    @Data
    public static class DataSourceProperties {
        private String name;
        private String strategy = "postgres";
        private String url;
        private String table;
        private String user;
        private String password;
        private Map<String, String> mapping;
    }
}
