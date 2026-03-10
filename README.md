# Dispatch Load Balancer

Spring Boot application that assigns delivery orders to vehicles based on:

• Vehicle capacity  
• Order priority  
• Minimum travel distance  

Distance calculation uses Haversine Formula.

## Tech Stack

Java 17
Spring Boot
JUnit
Postman

## APIs

POST /api/dispatch/orders
POST /api/dispatch/vehicles
GET /api/dispatch/plan

## Run

mvn spring-boot:run