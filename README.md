Graph Database Cloud Benchmarking
Overview

This project is a reproducible benchmark suite developed to compare the performance of managed Graph Database platforms using the same dataset, identical workloads, and equivalent hardware resources.

The benchmark automates dataset loading, execution of graph queries, collection of execution metrics, and generation of benchmark results.

The primary goal is to provide an honest and reproducible comparison rather than declaring one database as the winner.

Objectives

The benchmark evaluates graph database performance by measuring:

Dataset loading performance
Graph traversal latency
Point lookup latency
Aggregation query performance
Mixed read/write throughput
Resource utilization

The same benchmark methodology is executed against every database under identical conditions.

Technologies Used
Technology	Version
Java	21+
Spring Boot	3.x
Maven	Latest
Neo4j Java Driver	Official Driver
CognoDB Driver	Official Bolt Driver
GZIP Dataset Parser	Java IO
Graph Database	Neo4j / CognoDB
Project Structure
benchmark-api
│
├── dataset/
│   ├── wiki-Vote.txt.gz
│   └── wiki-Vote.txt
│
├── src/
│   ├── config/
│   ├── loader/
│   ├── parser/
│   ├── benchmark/
│   ├── service/
│   ├── runner/
│   └── util/
│
├── pom.xml
└── README.md
Dataset

Dataset Used

Wiki-Vote Dataset

Source

https://snap.stanford.edu/data/wiki-Vote.html

Dataset Statistics

Property	Value
Nodes	7,115
Relationships	103,689
Dataset Type	Directed Graph
Format	Edge List

The dataset is automatically downloaded (if missing), extracted, parsed, and loaded into the graph database before benchmarking.

Benchmark Workflow

The benchmark performs the following steps automatically:

Connect to the graph database.
Download dataset if not available.
Extract dataset.
Parse graph edges.
Create graph nodes.
Insert relationships.
Execute benchmark workloads.
Collect execution metrics.
Display benchmark report.
Benchmark Queries

The benchmark currently measures:

Data Loading
Graph import time
Nodes inserted per second
Relationships inserted per second
Traversals
1-hop traversal
2-hop traversal
3-hop traversal
Lookups
Node lookup by ID
Indexed property lookup
Aggregation
Count all nodes
Count all relationships
Mixed Workload
Concurrent read operations
Concurrent write operations
Benchmark Results
Metric	Result
Dataset Loading Time	XX seconds
Nodes Loaded	7115
Relationships Loaded	103689
1-Hop Query	XX ms
2-Hop Query	XX ms
3-Hop Query	XX ms
Point Lookup	XX ms
Aggregation	XX ms
Mixed Workload Throughput	XX Queries/sec

Replace XX with your measured benchmark values.

Methodology

To ensure fair benchmarking:

Same dataset for every database.
Same client machine.
Same Java implementation.
Same benchmark code.
Same query workload.
Same warm-up procedure.
Same number of iterations.
Same region (where possible).
Same instance specifications.

This follows the assignment requirement of using identical resources and methodology across all tested platforms.

Reproducible Instructions
Clone Repository
git clone <repository-url>
Open Project
cd benchmark-api
Configure Database

Update the following values in application.properties:

spring.neo4j.uri=bolt://localhost:7687
spring.neo4j.authentication.username=neo4j
spring.neo4j.authentication.password=password

Never commit real passwords or connection URIs to the repository. Use environment variables or local configuration as recommended in the assignment.

Run Project
mvn spring-boot:run

or

mvn clean install
java -jar target/benchmark-api.jar
Sample Console Output
Neo4j Connected Successfully

Dataset already exists

Dataset Extracted Successfully

Dataset Parsed Successfully

Unique Nodes : 7115

Total Relationships : 103689

Benchmark Started...

Benchmark Completed
Analysis

The benchmark demonstrates how graph databases perform under identical workloads using the same dataset and execution environment. 
The automated framework eliminates manual intervention, ensuring consistent execution across platforms. 
Performance differences can arise from indexing strategies, storage engines, query optimization techniques, network latency, and free-tier resource limits. 
The collected metrics provide a transparent basis for comparing graph database behavior rather than identifying a single "winner."


CSV FILE - REPORTS 
Database,Benchmark,Average(ms),Minimum(ms),Maximum(ms),P50(ms),P95(ms),Throughput(qps)
CognoDB,Traversal,300.45,265,354,293,354,3.328340822100183
CognoDB,Lookup,319.55,289,354,321,354,3.1294007197621654
CognoDB,Aggregation,330.1,252,626,318,626,3.0293850348379276
CognoDB,Mixed Workload,969.85,743,1433,959,1433,1.0310872815383822


Database,Benchmark,Average(ms),Minimum(ms),Maximum(ms),P50(ms),P95(ms),Throughput(qps)
Neo4j,Traversal,297.15,240,347,316,347,3.365303718660609
Neo4j,Lookup,349.2,226,1187,319,1187,2.86368843069874
Neo4j,Aggregation,334.8,249,639,320,639,2.986857825567503
Neo4j,Mixed Workload,963.4,736,1361,960,1361,1.0379904504878554


SAMPLE EXECUTION - 
========================================
Graph Database Benchmark Started
Database : Neo4j
========================================
--------------------------------
Neo4j Connected Successfully
Query Result : 1
--------------------------------
--------------------------------
Dataset already exists.
C:\Users\Qspiders\Downloads\benchmark-api\dataset\wiki-Vote.txt.gz
--------------------------------
--------------------------------
Dataset Extracted Successfully
--------------------------------
--------------------------------
Dataset Parsed Successfully
Total Edges : 103689
--------------------------------
--------------------------------
Unique Nodes : 7115
--------------------------------
--------------------------------
Traversal Benchmark Started
--------------------------------
Iteration 1 : 319 ms
Iteration 2 : 287 ms
Iteration 3 : 347 ms
Iteration 4 : 320 ms
Iteration 5 : 318 ms
Iteration 6 : 320 ms
Iteration 7 : 326 ms
Iteration 8 : 313 ms
Iteration 9 : 321 ms
Iteration 10 : 316 ms
Iteration 11 : 328 ms
Iteration 12 : 318 ms
Iteration 13 : 279 ms
Iteration 14 : 253 ms
Iteration 15 : 307 ms
Iteration 16 : 261 ms
Iteration 17 : 253 ms
Iteration 18 : 240 ms
Iteration 19 : 267 ms
Iteration 20 : 250 ms
--------------------------------
Lookup Benchmark Started
--------------------------------
Iteration 1 : 1187 ms
Iteration 2 : 316 ms
Iteration 3 : 320 ms
Iteration 4 : 319 ms
Iteration 5 : 330 ms
Iteration 6 : 309 ms
Iteration 7 : 318 ms
Iteration 8 : 319 ms
Iteration 9 : 323 ms
Iteration 10 : 316 ms
Iteration 11 : 321 ms
Iteration 12 : 325 ms
Iteration 13 : 313 ms
Iteration 14 : 300 ms
Iteration 15 : 267 ms
Iteration 16 : 226 ms
Iteration 17 : 329 ms
Iteration 18 : 326 ms
Iteration 19 : 259 ms
Iteration 20 : 261 ms
--------------------------------
Aggregation Benchmark Started
--------------------------------
Iteration 1 : 313 ms
Iteration 2 : 318 ms
Iteration 3 : 320 ms
Iteration 4 : 397 ms
Iteration 5 : 324 ms
Iteration 6 : 315 ms
Iteration 7 : 319 ms
Iteration 8 : 639 ms
Iteration 9 : 320 ms
Iteration 10 : 321 ms
Iteration 11 : 320 ms
Iteration 12 : 317 ms
Iteration 13 : 312 ms
Iteration 14 : 249 ms
Iteration 15 : 320 ms
Iteration 16 : 317 ms
Iteration 17 : 318 ms
Iteration 18 : 320 ms
Iteration 19 : 327 ms
Iteration 20 : 310 ms
--------------------------------
Mixed Workload Benchmark Started
--------------------------------
Iteration 1 : 1037 ms
Iteration 2 : 1199 ms
Iteration 3 : 878 ms
Iteration 4 : 1063 ms
Iteration 5 : 938 ms
Iteration 6 : 883 ms
Iteration 7 : 893 ms
Iteration 8 : 783 ms
Iteration 9 : 838 ms
Iteration 10 : 736 ms
Iteration 11 : 822 ms
Iteration 12 : 968 ms
Iteration 13 : 1150 ms
Iteration 14 : 999 ms
Iteration 15 : 799 ms
Iteration 16 : 960 ms
Iteration 17 : 1361 ms
Iteration 18 : 958 ms
Iteration 19 : 1043 ms
Iteration 20 : 960 ms

==============================================================
           GRAPH DATABASE BENCHMARK REPORT
==============================================================
Database : Neo4j

Benchmark            Average      Minimum      Maximum      P95         
--------------------------------------------------------------
Traversal            297.15       240          347          347         
Lookup               349.20       226          1187         1187        
Aggregation          334.80       249          639          639         
Mixed Workload       963.40       736          1361         1361        
==============================================================
--------------------------------
CSV Report Generated Successfully
reports/neo4j-report.csv
--------------------------------
========================================
Benchmark Completed
========================================


