package com.alpha.benchmark_api.service;

import org.neo4j.driver.Driver;
import org.neo4j.driver.Session;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class Neo4jService {

    private final Driver driver;

    public Neo4jService(
            @Qualifier("neo4jDriver")
            Driver driver) {

        this.driver = driver;
    }

    public void testConnection() {

        try (Session session = driver.session()) {

            Integer result = session.run("RETURN 1 AS value")
                    .single()
                    .get("value")
                    .asInt();

            System.out.println("--------------------------------");
            System.out.println("Neo4j Connected Successfully");
            System.out.println("Query Result : " + result);
            System.out.println("--------------------------------");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Driver getDriver() {
        return driver;
    }
}