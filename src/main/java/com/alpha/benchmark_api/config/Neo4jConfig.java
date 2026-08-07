package com.alpha.benchmark_api.config;

import org.neo4j.driver.AuthTokens;
import org.neo4j.driver.Driver;
import org.neo4j.driver.GraphDatabase;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

	@Configuration
	public class Neo4jConfig {

		@Bean
		@Qualifier("neo4jDriver")
		public Driver neo4jDriver(DatabaseProperties properties) {

			return GraphDatabase.driver(properties.getNeo4j().getUri(),
					AuthTokens.basic(properties.getNeo4j().getUsername(), properties.getNeo4j().getPassword()));
		
	}
}