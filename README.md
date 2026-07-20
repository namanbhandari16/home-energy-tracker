# Home Energy Tracker

This project is a scalable, microservices-based blueprint for tracking and analyzing domestic electricity consumption. The architecture is designed to ingest telemetry from smart devices, process that data asynchronously, persist time-series metrics, and automatically trigger alerts for abnormal usage. Everything is routed through a centralized API Gateway equipped with built-in fault tolerance, security protocols, and comprehensive observability.

## The Challenge and Solution

Processing raw events from smart meters and plugs generates massive data volumes that require a robust infrastructure. A monolithic approach struggles with this load, so this system demonstrates how to decouple the architecture. 

It handles high-throughput ingestion and asynchronous processing while utilizing purpose-built storage solutions: time-series databases for continuous measurements and relational databases for domain metadata. The application successfully bridges these technologies—using REST APIs for user interaction, Apache Kafka for event brokering, InfluxDB for time-series data, and MySQL for relational storage—resulting in accurate dashboards, cost projections, and proactive notifications.

## Core Capabilities

*   **Granular Monitoring:** Track and analyze the energy consumption (in watts) of individual devices over specific timeframes.
*   **Threshold Notifications:** Automatically detect and alert users when immediate or aggregate power consumption surpasses defined limits.
*   **Secure Routing:** Protect all backend services by funneling public traffic through a single API Gateway, validated via JWT authentication.
*   **System Observability:** Monitor circuit-breaker health, request latency, and application errors in real-time using Prometheus scraping and Grafana dashboards.

## System Architecture

Built on **Java 21** and the **Spring Boot** ecosystem, the application is divided into highly cohesive, independently deployable microservices. The architecture leverages a hybrid communication model: synchronous HTTP requests for client-to-gateway interactions, and asynchronous Kafka messaging for decoupled backend processing.

### Key Architectural Patterns

*   **API Gateway:** Powered by Spring Cloud Gateway, it acts as the single HTTP entry point, handling route management and OpenAPI documentation aggregation.
*   **Service Communication:** Backend services communicate via REST, while event-driven data pipelines (Ingestion → Usage → Alerts) rely on Apache Kafka.
*   **Fault Tolerance:** Network resilience is enforced at the gateway layer using **Resilience4j** circuit breakers and fallback strategies.
*   **Security:** Endpoints are secured using an OAuth2 Resource Server configuration, paired with a local Keycloak instance (via Docker Compose) for identity and access management.
*   **Observability:** Integrated with Spring Boot Actuator and Micrometer to expose metrics to Prometheus, visualized seamlessly in Grafana.
*   **Configuration:** Services manage their own local `application.properties` files, removing the need for an external config server in this repository.

### Data Flow & Component Interaction

1.  **Client Requests:** All user and device traffic hits the **API Gateway**.
2.  **Domain Routing:** The gateway routes traffic to the appropriate backend microservices (User, Device, Ingestion, or Insight). 
3.  **Event Streaming:** The **Ingestion** service receives device telemetry and immediately publishes it to a Kafka topic.
4.  **Data Processing:** The **Usage** service consumes these Kafka streams, writes the metrics to **InfluxDB**, and evaluates the data against user limits to potentially publish alert events.
5.  **Notifications:** An **Alert** service consumes flagged events and dispatches notifications (using tools like Mailpit for local development).
6.  **AI Integration:** An optional **Insight** service (powered by Spring AI) can generate intelligent summaries of user consumption, safely routed back through the gateway.
