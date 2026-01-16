# URL Shortener Service

A simple and efficient URL shortening service built with Spring Boot and MongoDB.

## Tech Stack

*   **Java**: 25
*   **Framework**: Spring Boot 4.0.1
*   **Database**: MongoDB
*   **Build Tool**: Maven

## Key Features & API Reference

### 1. Shorten URL
*   **Endpoint**: `POST /shorten-url`
*   **Description**: Accepts a long URL and returns a shortened version with a unique, randomly generated Base62 ID.
*   **Request Body**:
    ```json
    {
      "url": "https://www.google.com"
    }
    ```
*   **Response**:
    ```json
    {
      "url": "http://localhost:8080/a1b2c"
    }
    ```

### 2. Redirection
*   **Endpoint**: `GET /{id}`
*   **Description**: Redirects users to the original URL if the ID exists.
*   **Status Codes**:
    *   `302 Found`: Redirect success.
    *   `404 Not Found`: ID does not exist or has expired.

### 3. Expiration Policy
*   **Time-To-Live (TTL)**: All short URLs are temporary and expire **1 minute** after creation. This is enforced via MongoDB's TTL index.

## Prerequisites

Before running the application, ensure you have the following installed:

*   [Java Development Kit (JDK) 25](https://jdk.java.net/25/)
*   [Maven](https://maven.apache.org/) (optional, as `mvnw` is included)
*   [MongoDB](https://www.mongodb.com/) (running on localhost:27017 by default)

## Getting Started

### Installation

1.  Clone the repository:
    ```bash
    git clone <repository-url>
    cd app
    ```

### Running the Application

You can run the application using the Maven wrapper:

```bash
./mvnw spring-boot:run
```

Or if you have Maven installed globally:

```bash
mvn spring-boot:run
```

The application will start on port `8080` (default).

### Building the Project

To build the project and generate the JAR file:

```bash
./mvnw clean package
```

The artifact will be created in the `target/` directory.
