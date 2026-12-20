#!/bin/bash
echo "================================================"
echo "  Building and Running Spring Boot Demo..."
echo "================================================"
cd "$(dirname "$0")"
./mvnw spring-boot:run
