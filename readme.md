# Spring Boot Long Query Demonstration

This project demonstrates how to handle long-running database queries in Spring Boot applications, particularly focusing on transaction timeouts and proper exception handling.

## Overview

The application provides a simple REST API to retrieve employee data from a MySQL database. It intentionally introduces a delay in the database query to simulate a long-running operation, which triggers a transaction timeout. This demonstrates how to properly handle such scenarios in production applications.

## Technologies Used

- Java 21
- Spring Boot 3.5.9
- Spring Data JPA
- MySQL Database
- Lombok
- Maven

## Prerequisites

- JDK 21
- Maven 3.6+
- MySQL 8.0+

## Database Setup

1. Create a MySQL database named `test_db`:
   ```sql
   CREATE DATABASE test_db;
   ```

2. Create the employee table:
   ```sql
   CREATE TABLE t_employee (
     id BIGINT PRIMARY KEY,
     gender VARCHAR(10),
     firstname VARCHAR(100),
     lastname VARCHAR(100)
   );
   ```

3. Insert some sample data:
   ```sql
   INSERT INTO t_employee (id, gender, firstname, lastname) VALUES
   (1, 'Male', 'John', 'Doe'),
   (2, 'Female', 'Jane', 'Smith'),
   (3, 'Male', 'Bob', 'Johnson'),
   (4, 'Female', 'Alice', 'Williams'),
   (5, 'Male', 'Charlie', 'Brown');
   ```

## Configuration

The application is configured to connect to a MySQL database. You can modify the database connection settings in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/test_db
spring.datasource.driverClassName=com.mysql.cj.jdbc.Driver
spring.datasource.username=root
spring.datasource.password=password
```

## Building and Running

1. Clone the repository:
   ```bash
   git clone https://github.com/yourusername/spring-boot-long-query.git
   cd spring-boot-long-query
   ```

2. Build the application:
   ```bash
   mvn clean package
   ```

3. Run the application:
   ```bash
   java -jar target/spring-boot-long-query-1.0-SNAPSHOT.jar
   ```

   Alternatively, you can use Maven to run the application:
   ```bash
   mvn spring:boot run
   ```

## API Endpoints

The application exposes a single endpoint:

- `GET /` - Retrieves a list of employees (limited to 5)

## Demonstration of Long Query Handling

The application demonstrates handling of long-running queries through:

1. **Transaction Timeout**: The service is configured with a 5-second transaction timeout (`@Transactional(timeout=5)`).

2. **Simulated Long Query**: The service intentionally introduces a 10-second delay using `select sleep(10)` before executing the actual query.

3. **Exception Handling**: When the query exceeds the transaction timeout, a `SQLTimeoutException` is thrown and handled by the `GlobalExceptionHandler`, which returns a user-friendly 504 Gateway Timeout response.

## Testing the Application

1. Start the application
2. Access the endpoint at http://localhost:8080/
3. Observe that the request times out after 5 seconds
4. Check the logs to see the timeout exception and the handled response

## Key Components

- `EmployeeController`: REST controller that exposes the API endpoint
- `EmployeeService`: Service that performs the database query with an intentional delay
- `Employee`: JPA entity representing the employee data model
- `GlobalExceptionHandler`: Exception handler that provides a clean response for database timeouts

## Author

Muhammad Edwin