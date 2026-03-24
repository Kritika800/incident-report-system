# Incident Analysis System

## Overview
A backend system built with **Java (Spring Boot)** to process and classify large documents into predefined incident topics (e.g., Delhi Bomb Blast, Kanpur Bomb Blast).

## Tech Stack
* **Language:** Java 17
* **Framework:** Spring Boot 3.x
* **Database:** H2 (In-memory)
* **Build Tool:** Gradle
* **Libraries:** Apache PDFBox (for PDF processing), Spring Data JPA

## How to Run
1. Clone the repository.
2. Run `./gradlew bootRun` in your terminal.
3. Access the H2 Console at `http://localhost:8081/h2-console` (JDBC URL: `jdbc:h2:mem:incidentdb`).

## API Endpoints
* `POST /api/topics` - Create new topics with keywords.
* `POST /api/documents/upload` - Upload text/PDF for classification.
* `GET /api/documents/{id}/summary` - Get topic distribution results.

