package com.alpha.benchmark_api.report;

import java.util.List;

import org.springframework.stereotype.Component;

import com.alpha.benchmark_api.model.BenchmarkResult;

@Component
public class ConsoleReportGenerator {

    public void print(String database,
                      List<BenchmarkResult> results) {

        System.out.println();
        System.out.println("==============================================================");
        System.out.println("           GRAPH DATABASE BENCHMARK REPORT");
        System.out.println("==============================================================");
        System.out.println("Database : " + database);
        System.out.println();

        System.out.printf("%-20s %-12s %-12s %-12s %-12s%n",
                "Benchmark",
                "Average",
                "Minimum",
                "Maximum",
                "P95");

        System.out.println("--------------------------------------------------------------");

        for (BenchmarkResult result : results) {

            System.out.printf(
                    "%-20s %-12.2f %-12d %-12d %-12d%n",
                    result.getBenchmarkName(),
                    result.getAverageTime(),
                    result.getMinimumTime(),
                    result.getMaximumTime(),
                    result.getP95());

        }

        System.out.println("==============================================================");
    }

}