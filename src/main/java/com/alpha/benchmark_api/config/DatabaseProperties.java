package com.alpha.benchmark_api.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "databases")
public class DatabaseProperties {

    private DatabaseConfig cognodb = new DatabaseConfig();
    private DatabaseConfig neo4j = new DatabaseConfig();

    public DatabaseConfig getCognodb() {
        return cognodb;
    }

    public void setCognodb(DatabaseConfig cognodb) {
        this.cognodb = cognodb;
    }

    public DatabaseConfig getNeo4j() {
        return neo4j;
    }

    public void setNeo4j(DatabaseConfig neo4j) {
        this.neo4j = neo4j;
    }

    public static class DatabaseConfig {

        private String uri;
        private String username;
        private String password;

        public String getUri() {
            return uri;
        }

        public void setUri(String uri) {
            this.uri = uri;
        }

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }
    }
}