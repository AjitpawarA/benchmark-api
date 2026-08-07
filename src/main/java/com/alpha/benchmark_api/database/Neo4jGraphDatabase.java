package com.alpha.benchmark_api.database;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.alpha.benchmark_api.benchmark.Neo4jAggregationBenchmark;
import com.alpha.benchmark_api.benchmark.Neo4jLookupBenchmark;
import com.alpha.benchmark_api.benchmark.Neo4jMixedWorkloadBenchmark;
import com.alpha.benchmark_api.benchmark.Neo4jTraversalBenchmark;
import com.alpha.benchmark_api.loader.Neo4jDatasetLoader;
import com.alpha.benchmark_api.model.BenchmarkResult;
import com.alpha.benchmark_api.model.Edge;
import com.alpha.benchmark_api.service.Neo4jService;

@Primary
@Component
public class Neo4jGraphDatabase implements GraphDatabase {

    private final Neo4jService neo4jService;

    private final Neo4jDatasetLoader datasetLoader;

    private final Neo4jTraversalBenchmark traversalBenchmark;

    private final Neo4jLookupBenchmark lookupBenchmark;

    private final Neo4jAggregationBenchmark aggregationBenchmark;

    private final Neo4jMixedWorkloadBenchmark mixedWorkloadBenchmark;

    public Neo4jGraphDatabase(
            Neo4jService neo4jService,
            Neo4jDatasetLoader datasetLoader,
            Neo4jTraversalBenchmark traversalBenchmark,
            Neo4jLookupBenchmark lookupBenchmark,
            Neo4jAggregationBenchmark aggregationBenchmark,
            Neo4jMixedWorkloadBenchmark mixedWorkloadBenchmark) {

        this.neo4jService = neo4jService;
        this.datasetLoader = datasetLoader;
        this.traversalBenchmark = traversalBenchmark;
        this.lookupBenchmark = lookupBenchmark;
        this.aggregationBenchmark = aggregationBenchmark;
        this.mixedWorkloadBenchmark = mixedWorkloadBenchmark;
    }

    @Override
    public String getName() {
        return "Neo4j";
    }

    @Override
    public void connect() {
        neo4jService.testConnection();
    }


    @Override
    public BenchmarkResult runTraversalBenchmark() {
        return traversalBenchmark.execute();
    }

    @Override
    public BenchmarkResult runLookupBenchmark() {
        return lookupBenchmark.execute();
    }

    @Override
    public BenchmarkResult runAggregationBenchmark() {
        return aggregationBenchmark.execute();
    }

    @Override
    public BenchmarkResult runMixedWorkloadBenchmark() {
        return mixedWorkloadBenchmark.execute();
    }

    @Override
    public void close() {
        neo4jService.getDriver().close();
    }
    @Override
    public void loadDataset(List<Edge> edges) {

        datasetLoader.loadDataset(edges);

        datasetLoader.verifyDataset();

    }
}