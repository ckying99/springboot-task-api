#!/bin/zsh
export JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-17.jdk/Contents/Home
cd "$(dirname "$0")"

# Kill any existing instance on port 9090
lsof -ti:9090 | xargs kill 2>/dev/null

./mvnw spring-boot:run -Dspring-boot.run.arguments=--server.port=9090
