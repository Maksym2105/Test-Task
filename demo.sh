#!/bin/bash

echo "Testing Multi-Database User Aggregation Service API..."
echo "=================================================="

# Wait for the application to start
echo "Waiting for application to start..."
sleep 10

# Test health endpoint
echo -e "\n1. Testing health endpoint:"
curl -s http://localhost:8080/health | jq '.' 2>/dev/null || curl -s http://localhost:8080/health

# Test users endpoint
echo -e "\n2. Testing users endpoint:"
curl -s http://localhost:8080/api/v1/users | jq '.' 2>/dev/null || curl -s http://localhost:8080/api/v1/users

# Test OpenAPI documentation
echo -e "\n3. OpenAPI Documentation available at:"
echo "   - Swagger UI: http://localhost:8080/swagger-ui.html"
echo "   - API Docs: http://localhost:8080/api-docs"

echo -e "\nDemo completed!"
