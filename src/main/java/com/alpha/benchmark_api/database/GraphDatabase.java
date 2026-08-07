package com.alpha.benchmark_api.database;
import java.util.List;

import com.alpha.benchmark_api.model.BenchmarkResult;
import com.alpha.benchmark_api.model.Edge;

public interface GraphDatabase {

    String getName();

    void connect();

    void loadDataset(List<Edge> edges);

    BenchmarkResult runTraversalBenchmark();

    BenchmarkResult runLookupBenchmark();

    BenchmarkResult runAggregationBenchmark();

    BenchmarkResult runMixedWorkloadBenchmark();

    void close();
}