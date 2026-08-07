package com.alpha.benchmark_api.loader;

import java.util.List;

import org.neo4j.driver.Driver;
import org.neo4j.driver.Session;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.alpha.benchmark_api.model.Edge;

@Component
public class Neo4jDatasetLoader {

    private final Driver driver;

    public Neo4jDatasetLoader(
            @Qualifier("neo4jDriver") Driver driver) {

        this.driver = driver;
    }

    public void loadDataset(List<Edge> edges) {

        try (Session session = driver.session()) {

            System.out.println("--------------------------------");
            System.out.println("Clearing Existing Neo4j Graph...");
            System.out.println("--------------------------------");

//            session.run("MATCH (n) DETACH DELETE n");

            long start = System.currentTimeMillis();

            int count = 0;

            for (Edge edge : edges) {

                session.run("""
                        MERGE (a:User {id:$source})
                        MERGE (b:User {id:$destination})
                        MERGE (a)-[:CONNECTED]->(b)
                        """,
                        org.neo4j.driver.Values.parameters(
                                "source", edge.getSource(),
                                "destination", edge.getDestination()
                        ));

                count++;

                if (count % 1000 == 0) {
                    System.out.println(
                            "Inserted : " + count + " / " + edges.size());
                }
            }

            long end = System.currentTimeMillis();

            System.out.println("--------------------------------");
            System.out.println("Neo4j Dataset Loaded Successfully");
            System.out.println("Loading Time : " + (end - start) + " ms");
            System.out.println("--------------------------------");
        }
    }

    public void verifyDataset() {

        try (Session session = driver.session()) {

            long nodes = session.run("""
                    MATCH (n:User)
                    RETURN count(n) AS total
                    """)
                    .single()
                    .get("total")
                    .asLong();

            long relationships = session.run("""
                    MATCH ()-[r:CONNECTED]->()
                    RETURN count(r) AS total
                    """)
                    .single()
                    .get("total")
                    .asLong();

            System.out.println("--------------------------------");
            System.out.println("Neo4j Verification");
            System.out.println("Nodes         : " + nodes);
            System.out.println("Relationships : " + relationships);
            System.out.println("--------------------------------");
        }
    }
}