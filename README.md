# Kafka Avro Spring Boot Demo

This project demonstrates a simple Kafka producer and consumer using Spring Boot, Apache Avro, and Confluent Schema Registry.

## Project Structure

- **`kafka_producer`**: Spring Boot application that exposes a REST API to publish user data to Kafka. Runs on port `8082`.
- **`kafka_consumer`**: Spring Boot application that listens to the `users-topic` and logs consumed messages. Runs on port `8083`.
- **`docker-compose.yml`**: Infrastructure setup including Zookeeper, Kafka Broker, Schema Registry, and Kafka UI.

## Prerequisites

- Java 21
- Podman / Docker
- Podman-compose / Docker-compose

## Getting Started

### 1. Start Infrastructure

```bash
podman compose up -d
```

### 2. Build Projects

```bash
# In kafka_producer directory
./gradlew.bat clean build

# In kafka_consumer directory
./gradlew.bat clean build
```

### 3. Run Applications

```bash
# In kafka_producer directory
./gradlew.bat bootRun

# In kafka_consumer directory
./gradlew.bat bootRun
```

### 4. Test the Endpoint

You can use the `test-requests.http` file with the VS Code REST Client extension or run the following curl command:

```bash
curl -X POST http://localhost:8082/api/users \
     -H "Content-Type: application/json" \
     -d '{
           "id": "1001",
           "firstName": "Alice",
           "lastName": "Liddell",
           "email": "alice@wonderland.com"
         }'
```

## Schema Registry Strategy

This project uses the `RecordNameStrategy` for the Schema Registry. This means the schema is registered under the full name of the Avro record (`com.perficient.model.User`), allowing for easier schema sharing across different topics.
