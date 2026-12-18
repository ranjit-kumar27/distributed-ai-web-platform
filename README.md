
# ⚡ Ddistributed-ai-web-platform

An AI-powered SaaS platform that transforms natural language prompts into fully functional, runnable web applications with live previews.

Inspired by platforms like Bolt.new, this project is built from the ground up, covering the complete application generation lifecycle — from LLM orchestration and AI-powered code generation to containerized execution in isolated Kubernetes pods..


## 🛠️ Tech Stack

**Backend**
 
![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4-brightgreen?style=for-the-badge&logo=springboot&logoColor=white)

**AI Integration**

![Spring AI](https://img.shields.io/badge/Spring_AI-LLM_Orchestration-6DB33F?style=for-the-badge&logo=spring&logoColor=white)

**Messaging**

![Apache Kafka](https://img.shields.io/badge/Apache_Kafka-Choreography_Saga-231F20?style=for-the-badge&logo=apachekafka&logoColor=white)

**Frontend**

![React](https://img.shields.io/badge/React-TypeScript-3178C6?style=for-the-badge&logo=react&logoColor=white)

**Containerization & Orchestration**

![Kubernetes](https://img.shields.io/badge/Kubernetes-GKE-326CE5?style=for-the-badge&logo=kubernetes&logoColor=white)

**DevOps**

![CI/CD](https://img.shields.io/badge/CI%2FCD-GitHub_Actions-2088FF?style=for-the-badge&logo=githubactions&logoColor=white)


## Architectural Evolution

This project evolved through two architectural phases, starting as a monolithic application and later being redesigned as a distributed microservices platform.

### Phase 1: The Monolithic Foundation — Taskly App Builder

The original implementation of the AI-powered application builder, developed using a monolithic architecture to validate the product idea and establish the complete application generation workflow.

**Repository:** [Taskly App Builder](https://github.com/ranjit-kumar27/taskly-app-builder)

### Phase 2: Transitioning to Distributed Microservices

The redesigned implementation, built using six independent Java microservices to address distributed-systems challenges such as eventual consistency, reliable messaging, service-to-service authentication, and Kubernetes-based workload isolation.

## Microservices

| Component | Responsibilities |
|---|---|
| **API Gateway** | Acts as the single entry point for client requests. Handles request routing, JWT validation at the gateway level, and forwarding requests to the appropriate downstream services. |
| **Config Service** | Provides centralized externalized configuration management, allowing configuration properties to be maintained independently of individual service deployments. |
| **Account Service** | Manages user authentication, billing, and subscription lifecycles. Integrates with Stripe webhooks to maintain subscription state based on verified payment events rather than client-provided information. |
| **Intelligence Service** | Integrates with Large Language Models (LLMs) to process user requests, generate code, and stream AI-generated responses to the client. |
| **Workspace Service** | Owns project and project-member management, object storage integration through MinIO, and the end-to-end lifecycle of live-preview deployments. |
| **Discovery Service** | Provides service registration and discovery through Netflix Eureka in local development environments. Eureka is excluded from production deployments, where Kubernetes DNS provides native service discovery. |
| **common-lib** | Shared internal library providing reusable security and exception-handling components to maintain consistency across microservices. |

The following diagram illustrates the overall architecture of the AI Website Building Platform, including microservices communication, AI orchestration, event-driven messaging, storage infrastructure, and Kubernetes-based preview environments.

<p align="center">
  <img src="docs/system-architecture.webp"
       alt="AI Website Building Platform Architecture"
       width="100%" />
</p>


