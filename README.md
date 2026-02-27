# Virtual Threads vs Platform Threads – Spring Boot Performance Comparison

This repository demonstrates and compares the performance characteristics of **Java Virtual Threads (Project Loom)** versus **traditional platform (OS) threads** in a **Spring Boot** application.

The application exposes a single API endpoint that dynamically switches the execution model using a request parameter. A load test with **10,000 parallel executions** is used to measure and compare behavior under high concurrency.

---

## Purpose

The goal of this project is to:

- Compare **virtual threads** and **platform threads** under heavy load
- Observe scalability, latency, and throughput differences
- Provide a simple and reproducible benchmark for execution models in Spring Boot

---

## Execution Models

The application supports two execution modes, selected via an API parameter.

### 1. Virtual Threads (Project Loom)

- Uses a **virtual-thread-per-task executor**
- Threads are lightweight and managed by the JVM
- Designed for massive concurrency with minimal resource overhead

### 2. Platform Threads (Traditional)

- Uses a **fixed-size thread pool**
- Backed by OS threads
- Concurrency is limited by thread pool size and system resources

---

## API Endpoint

GET /api/test?mode={mode}

perl
Copy code

### Query Parameter

| Parameter | Description |
|---------|-------------|
| `mode`  | Execution model to use (`virtual` or `platform`) |

### Example Requests

Virtual threads:
GET /api/test?mode=virtual

Platform threads:
GET /api/test?mode=platform


---

## Thread Selection Logic

Based on the `mode` parameter:

- `virtual` → Executes the request using a **Virtual Thread Executor**
- `platform` → Executes the request using a **Fixed Thread Pool Executor**

This allows direct, side-by-side comparison under identical workloads.

---

## Load Testing

- **Concurrency:** 10,000 parallel requests
- **Tool:** Any performance testing tool (e.g., JMeter, k6, Gatling, etc.)
- **Test Strategy:**
    - Run the same test twice
    - Once with `mode=platform`
    - Once with `mode=virtual`

---

## Metrics Observed

The comparison focuses on:

- Response time (average / p95 / p99)
- Throughput (requests per second)
- Error rate
- Thread utilization
- CPU and memory usage

---

## Results

The performance results highlight the differences between execution models under high concurrency.

Observations include:

- Virtual threads handling significantly more concurrent requests
- Reduced thread starvation
- Improved latency under load
- Better resource utilization compared to fixed thread pools

> Exact results depend on hardware, JVM version, and workload characteristics.

---

## Requirements

- Java **21+** (Virtual Threads enabled)
- Spring Boot **3.x**
- Maven or Gradle

---

## How to Run

1. Clone the repository
2. Build the project
3. Start the Spring Boot application
4. Execute load tests using the API endpoint with different `mode` values

---


## References

- Project Loom: https://openjdk.org/projects/loom/
- Spring Boot Virtual Threads Support (Spring Boot 3.2+)
