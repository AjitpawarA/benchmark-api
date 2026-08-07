package com.alpha.benchmark_api.benchmark;

import org.neo4j.driver.Driver;
import org.neo4j.driver.Session;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.alpha.benchmark_api.metrics.MetricsCalculator;

@Component
public class Neo4jAggregationBenchmark extends AbstractBenchmark {

    public Neo4jAggregationBenchmark(
            @Qualifier("neo4jDriver") Driver driver,
            MetricsCalculator metricsCalculator) {

        super(driver, metricsCalculator);
    }

    @Override
    protected void runQuery(Session session) {

        session.run("""
                MATCH (:User)-[:CONNECTED]->()
                RETURN count(*) AS total
                """).list();
    }

    @Override
    protected String getBenchmarkName() {
        return "Aggregation";
    }
}