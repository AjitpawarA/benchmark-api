package com.alpha.benchmark_api.report;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import org.springframework.stereotype.Component;

import com.alpha.benchmark_api.model.BenchmarkResult;

@Component
public class CsvReportGenerator {

    public void generate(String databaseName,
                         List<BenchmarkResult> results) {

        try {

            File folder = new File("reports");

            if (!folder.exists()) {
                folder.mkdirs();
            }

            String fileName = "reports/" + databaseName.toLowerCase() + "-report.csv";

            FileWriter writer = new FileWriter(fileName);

            writer.append("Database,");
            writer.append("Benchmark,");
            writer.append("Average(ms),");
            writer.append("Minimum(ms),");
            writer.append("Maximum(ms),");
            writer.append("P50(ms),");
            writer.append("P95(ms),");
            writer.append("Throughput(qps)");
            writer.append("\n");

            for (BenchmarkResult result : results) {

                writer.append(databaseName).append(",");

                writer.append(result.getBenchmarkName()).append(",");

                writer.append(String.valueOf(result.getAverageTime())).append(",");

                writer.append(String.valueOf(result.getMinimumTime())).append(",");

                writer.append(String.valueOf(result.getMaximumTime())).append(",");

                writer.append(String.valueOf(result.getP50())).append(",");

                writer.append(String.valueOf(result.getP95())).append(",");

                writer.append(String.valueOf(result.getThroughput()));

                writer.append("\n");
            }

            writer.flush();

            writer.close();

            System.out.println("--------------------------------");
            System.out.println("CSV Report Generated Successfully");
            System.out.println(fileName);
            System.out.println("--------------------------------");

        } catch (IOException e) {

            e.printStackTrace();

        }

    }

}