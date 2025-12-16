\# Emergency System – Microservices Demo



A simple event-driven emergency management system built with Spring Boot and Kafka.



\## Overview

The system simulates handling emergency incidents and assigning responders using a microservices architecture.



\## Architecture

\- \*\*incident-service\*\* (8081): manages incidents (OPEN → ASSIGNED → CLOSED) and publishes state-change events.

\- \*\*responder-service\*\* (8082): manages responders and availability.

\- \*\*Kafka\*\*: event bus for incident state changes.

\- \*\*PostgreSQL\*\*: persists incidents and audit logs.



\## Running

```bash

docker-compose up



