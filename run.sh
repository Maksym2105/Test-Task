#!/bin/bash

echo "Building and running Multi-Database User Aggregation Service..."

# Build the application
echo "Building with Maven..."
mvn clean package -DskipTests

if [ $? -eq 0 ]; then
    echo "Build successful! Starting application..."
    java -jar target/TestTask-0.0.1-SNAPSHOT.jar
else
    echo "Build failed! Please check the errors above."
    exit 1
fi
