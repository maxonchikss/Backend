# Vinyl Marketplace

A RESTful web application for managing a vinyl record marketplace, built with Java, Spring Boot, and Docker.

## Tech Stack

- **Backend:** Java 17, Spring Boot, Spring Session JDBC
- **Database:** MySQL 8.4
- **Reverse Proxy:** Nginx
- **Containerization:** Docker, Docker Compose
- **Charts:** JFreeChart
- **Data Generation:** JavaFaker
- **Build:** Maven

## Architecture

The project follows **Clean Architecture** principles with four isolated layers:

presentation/ → REST controllers (MVC pattern)
application/ → Business logic (services)
domain/ → Core models and repository interfaces
infrastructure/ → JDBC repository implementations


**Dependency rule:** `presentation → application → domain ← infrastructure`

## Features

- **CRUD REST API** for artists and vinyl records
- **Session management** stored in MySQL with personalized content (theme, language, username)
- **PDF upload/download** with binary data stored in the database
- **Statistics page** with line, bar, and pie charts generated from sales data
- **Watermark** on every chart image
- **Reverse proxy** via Nginx for static files and API routing

## Quick Start

```bash
# Build and run all services
docker compose up --build -d

# Generate sample sales data
curl http://localhost:8080/api/stats/generate

# Open in browser
open http://localhost:8080/statistics.html
```

## API Endpoints
```
Method
Endpoint
Description
GET
/api/artists
List all artists
POST
/api/artists
Create artist
GET
/api/records
List all records
POST
/api/records
Create record
POST
/api/session/login
Login and create session
POST
/api/session/preferences
Set theme and language
GET
/api/session/content
Get personalized content
POST
/api/pdf/upload
Upload PDF file
GET
/api/pdf/{id}
Download PDF
GET
/api/stats/generate
Generate sales fixtures
GET
/api/stats/line
Line chart (PNG)

```
## Project Structure
```
src/main/java/com/example/userapp/
├── domain/
│   ├── model/          Artist, VinylRecord, Sale, PdfFile
│   └── repository/     Repository interfaces (ports)
├── application/
│   └── service/        Business logic services
├── infrastructure/
│   └── repository/     JDBC implementations (adapters)
└── presentation/
└── controller/     REST controllers
```
