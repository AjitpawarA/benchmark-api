package com.alpha.benchmark_api.database;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.alpha.benchmark_api.benchmark.AggregationBenchmark;
import com.alpha.benchmark_api.benchmark.LookupBenchmark;
import com.alpha.benchmark_api.benchmark.MixedWorkloadBenchmark;
import com.alpha.benchmark_api.benchmark.TraversalBenchmark;
import com.alpha.benchmark_api.loader.CognoDatasetLoader;
import com.alpha.benchmark_api.model.BenchmarkResult;
import com.alpha.benchmark_api.model.Edge;
import com.alpha.benchmark_api.service.CognoService;


@Component
public class CognoGraphDatabase implements GraphDatabase {

    private final CognoService cognoService;
    private final CognoDatasetLoader datasetLoader;

    private final TraversalBenchmark traversalBenchmark;
    private final LookupBenchmark lookupBenchmark;
    private final AggregationBenchmark aggregationBenchmark;
    private final MixedWorkloadBenchmark mixedBenchmark;

    public CognoGraphDatabase(
            CognoService cognoService,
            CognoDatasetLoader datasetLoader,
            TraversalBenchmark traversalBenchmark,
            LookupBenchmark lookupBenchmark,
            AggregationBenchmark aggregationBenchmark,
            MixedWorkloadBenchmark mixedBenchmark) {

        this.cognoService = cognoService;
        this.datasetLoader = datasetLoader;
        this.traversalBenchmark = traversalBenchmark;
        this.lookupBenchmark = lookupBenchmark;
        this.aggregationBenchmark = aggregationBenchmark;
        this.mixedBenchmark = mixedBenchmark;
    }

    @Override
    public String getName() {
        return "CognoDB";
    }

    @Override
    public void connect() {
        cognoService.testConnection();
    }

    @Override
    public void loadDataset(List<Edge> edges) {
        datasetLoader.loadDataset(edges);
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
        return mixedBenchmark.execute();
    }

    @Override
    public void close() {
    }
}