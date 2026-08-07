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
