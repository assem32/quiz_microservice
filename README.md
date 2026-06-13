# Quiz App

A highly scalable, decoupled quiz platform designed to handle quiz generation, storage, and real-time evaluation. Built using a microservices pattern to ensure independent deployability, fault isolation, and seamless maintenance.

## System Architecture & Technologies

The system is split into specialized, autonomous services to move away from a monolithic bottleneck and ensure clear separation of concerns.
- Netflix Eureka Server: Act as the dynamic Service Registry. Microservices automatically register their network locations at startup, removing the need for fragile, hardcoded IP addresses.
- Spring Cloud Gateway: Serves as the single entry point for all client traffic. It handles automated routing, request validation.
- Client-Side Load Balancing: Automatically distributed across available service instances via Spring Cloud's integrated routing to ensure high availability and prevent single-point congestion.
- Core Services (Decoupled Stack):
  `Quiz-Service`: Manages core business logic for generating dynamically structured quizes.
  `Question-Service`: Manages question, categories, and CRUD operations.
