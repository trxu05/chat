#!/bin/bash

echo "🚀 Starting Real-Time Chat Application..."
echo "=========================================="

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "❌ Java is not installed. Please install Java 17 or higher."
    exit 1
fi

# Check Java version
JAVA_VERSION=$(java -version 2>&1 | head -n 1 | cut -d'"' -f2 | cut -d'.' -f1)
if [ "$JAVA_VERSION" -lt 17 ]; then
    echo "❌ Java 17 or higher is required. Current version: $JAVA_VERSION"
    exit 1
fi

echo "✅ Java version check passed"

# Make Maven wrapper executable
chmod +x ./mvnw

# Run the application
echo "🏗️  Building and starting the application..."
./mvnw spring-boot:run

echo "🎉 Application started! Open http://localhost:8080 in your browser"
