package com.alpha.benchmark_api.manager;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.alpha.benchmark_api.database.GraphDatabase;
import com.alpha.benchmark_api.dataset.DatasetDownloader;
import com.alpha.benchmark_api.dataset.DatasetExtractor;
import com.alpha.benchmark_api.dataset.DatasetParser;
import com.alpha.benchmark_api.model.BenchmarkResult;
import com.alpha.benchmark_api.model.Edge;
import com.alpha.benchmark_api.report.ConsoleReportGenerator;
import com.alpha.benchmark_api.report.CsvReportGenerator;
import com.alpha.benchmark_api.util.NodeIdProvider;

@Service
public class BenchmarkManager {

	@Qualifier("cognoGraphDatabase")
	private final GraphDatabase graphDatabase;

	private final DatasetDownloader datasetDownloader;
	private final DatasetExtractor datasetExtractor;
	private final DatasetParser datasetParser;

	private final NodeIdProvider nodeIdProvider;

	private final CsvReportGenerator csvReportGenerator;
	private final ConsoleReportGenerator consoleReportGenerator;

	@Value("${benchmark.load-dataset:false}")
	private boolean loadDataset;

	public BenchmarkManager(GraphDatabase graphDatabase, DatasetDownloader datasetDownloader,
			DatasetExtractor datasetExtractor, DatasetParser datasetParser, NodeIdProvider nodeIdProvider,
			CsvReportGenerator csvReportGenerator, ConsoleReportGenerator consoleReportGenerator) {

		this.graphDatabase = graphDatabase;
		this.datasetDownloader = datasetDownloader;
		this.datasetExtractor = datasetExtractor;
		this.datasetParser = datasetParser;
		this.nodeIdProvider = nodeIdProvider;
		this.csvReportGenerator = csvReportGenerator;
		this.consoleReportGenerator = consoleReportGenerator;
	}

	public void execute() {

		System.out.println("========================================");
		System.out.println("Graph Database Benchmark Started");
		System.out.println("Database : " + graphDatabase.getName());
		System.out.println("========================================");

		// Connect
		graphDatabase.connect();

		// Download/Extract/Parse Dataset
		datasetDownloader.downloadDataset();

		datasetExtractor.extract();

		List<Edge> edges = datasetParser.parse();

		nodeIdProvider.initialize(edges);

//         Load Dataset only when required
		if (loadDataset) {

			graphDatabase.loadDataset(edges);

		}

		// Execute Benchmarks
		List<BenchmarkResult> results = executeBenchmarks();

		// Reports
		consoleReportGenerator.print(graphDatabase.getName(), results);

		csvReportGenerator.generate(graphDatabase.getName(), results);

		// Close Connection
		graphDatabase.close();

		System.out.println("========================================");
		System.out.println("Benchmark Completed");
		System.out.println("========================================");
	}

	private List<BenchmarkResult> executeBenchmarks() {

		List<BenchmarkResult> results = new ArrayList<>();

		results.add(graphDatabase.runTraversalBenchmark());

		results.add(graphDatabase.runLookupBenchmark());

		results.add(graphDatabase.runAggregationBenchmark());

		results.add(graphDatabase.runMixedWorkloadBenchmark());

		return results;
	}
}