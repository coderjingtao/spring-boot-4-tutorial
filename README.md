# Spring Boot 4 Tutorial

A comprehensive tutorial showcasing the latest features and capabilities of **Spring Boot 4 (RC1)** with **Java 25**. This project demonstrates modern Spring practices including REST APIs, resilience patterns, versioning strategies, and advanced data handling.

## 🚀 Features Implemented

### 1. **Resilient Methods & Retry Mechanism** 🔁

- **Module**: `driver` package
- **Key Classes**:
  - `DriverRetryListener`: Implements custom retry listening with lifecycle callbacks
  - `DriverAssignmentService`: Demonstrates exponential backoff retry strategy
- **Highlights**:
  - Retry policy with exponential backoff (up to 10 attempts)
  - Custom delay management (2000ms initial, up to 10000ms max, 1.5x multiplier)
  - Detailed logging of retry lifecycle: `beforeRetry()`, `onRetrySuccess()`, `onRetryFailure()`
  - Thread-safe retry tracking using `ThreadLocal` and `AtomicInteger`
- **Use Case**: Simulates driver assignment with random failures and automatic recovery

```java
// Example: Exponential backoff retry configuration
RetryPolicy.builder()
    .maxAttempts(10)
    .delay(Duration.ofMillis(2000))
    .multiplier(1.5)
    .maxDelay(Duration.ofMillis(10000))
    .includes(NoDriverAvailableException.class)
    .build();
```

### 2. **API Versioning** 📋

- **Module**: `users` package
- **Key Classes**:
  - `UserController`: Demonstrates multiple API versions
  - `UserDTOv1`, `UserDTOv2`: Version-specific DTOs
  - `UserMapper`: Maps domain objects to different DTO versions
- **Highlights**:
  - URL-based versioning using `version` parameter in `@RequestMapping`
  - Multiple endpoints returning different DTO structures based on version
  - Support for v1 and v2 API contracts simultaneously
- **Endpoints**:
  - `GET /api/v1/users` - Returns UserDTOv1 format
  - `GET /api/v2/users` - Returns UserDTOv2 format
  - `GET /api/v1/find-by-email?email=...` - Find user by email

```java
@GetMapping(value = "/{version}/users", version = "v1")
public List<UserDTOv1> findAllUsers() { ... }

@GetMapping(value = "/{version}/users", version = "v2")
public List<UserDTOv2> findAllUsers2() { ... }
```

### 3. **JSON View Filtering** 👁️

- **Module**: `donuts` package
- **Key Classes**:
  - `DonutController`: Implements multiple views on same data
  - `Donut`: Domain model with `@JsonView` annotations
  - `Views`: Defines view hierarchy (Summary, Public, Internal, Admin)
- **Highlights**:
  - Fine-grained control over JSON serialization based on context
  - Multiple views of the same entity without duplication
  - Role-based response filtering
- **Endpoints**:
  - `GET /api/v1/donuts/summary` - Summary view
  - `GET /api/v1/donuts/public` - Public view
  - `GET /api/v1/donuts/internal` - Internal view
  - `GET /api/v1/donuts/admin` - Admin view (most detailed)

```java
@GetMapping("/summary")
@JsonView(Views.Summary.class)
public List<Donut> getSummary() { ... }
```

### 4. **Virtual Threads & Structured Concurrency** (Demonstrated in Restaurant Service)

- **Module**: `restaurant` package
- **Key Classes**:
  - `RestaurantController`: Uses virtual threads for concurrent operations
  - `RestaurantService`: Manages restaurant and menu data
  - `RestaurantNotificationService`: Async notification handling
- **Highlights**:
  - Virtual threads for lightweight concurrency
  - Structured concurrency patterns
  - Efficient resource utilization with Java 25's Project Loom
- **Endpoints**:
  - `GET /api/v1/restaurants` - List all restaurants
  - `GET /api/v1/restaurants/{id}/menu` - Get restaurant menu with retries

### 5. **HTTP Client Integration** 🌐

- **Module**: `config` package
- **Key Classes**:
  - `HttpClientConfig`: Configuration for Spring Boot's RestClient
  - `PostController`: Demonstrates external API calls
- **Highlights**:
  - Modern RestClient API (Spring Boot 4)
  - Replaces older RestTemplate
  - Clean and functional API design
  - Connection pooling and timeout management

### 6. **Custom Web Configuration** ⚙️

- **Module**: `config` package
- **Key Classes**:
  - `WebConfig`: Custom Spring Web configuration
  - `HttpClientConfig`: HTTP client setup
- **Highlights**:
  - Custom interceptors and filters
  - Request/response customization
  - Content negotiation strategies

### 7. **Service Layer Architecture** 🏗️

- **Module**: `todos` package
- **Key Classes**:
  - `TodoService`: Interface for business logic
  - `TraditionalTodoService`: Implementation with mock data
- **Highlights**:
  - Clean separation of concerns
  - Interface-based design
  - Easy testing and mocking
- **Endpoints**:
  - `GET /api/v1/todos` - List all todos
  - `GET /api/v1/todos/{id}` - Get todo by ID

### 8. **Exception Handling & Custom Exceptions** ⚠️

- **Custom Exception Classes**:
  - `NoDriverAvailableException`: Thrown when no drivers available for retry
  - `RestaurantApiException`: Handles restaurant service errors
- **Highlights**:
  - Centralized exception handling
  - Meaningful error messages
  - Proper exception propagation and logging

### 9. **Data Loading & Initialization** 📦

- **Key Classes**:
  - `JsonDataLoader`: Loads JSON data from resources
  - `DataLoader`: Generic data loading pattern
- **Highlights**:
  - Loads data from JSON files in resources
  - Spring Boot initialization patterns (`@PostConstruct`)
  - Resource bundling and management
- **Data Files**:
  - `donuts-menu.json`
  - `menu-items.json`
  - `restaurants.json`

## 📋 Project Structure

```
src/main/java/com/codeandcry/restapi/
├── App.java                          # Main application with @EnableResilientMethods
├── config/
│   ├── HttpClientConfig.java         # RestClient configuration
│   └── WebConfig.java                # Web configuration
├── donuts/                           # JSON View filtering example
│   ├── Donut.java
│   ├── DonutController.java
│   ├── JsonDataLoader.java
│   └── Views.java
├── driver/                           # Retry mechanism example
│   ├── Driver.java
│   ├── DriverAssignmentService.java
│   ├── DriverController.java
│   ├── DriverRetryListener.java
│   └── NoDriverAvailableException.java
├── order/
│   └── Order.java
├── posts/                            # External API calls
│   ├── Post.java
│   └── PostController.java
├── restaurant/                       # Virtual threads & concurrency
│   ├── DataLoader.java
│   ├── MenuItem.java
│   ├── Restaurant.java
│   ├── RestaurantApiException.java
│   ├── RestaurantController.java
│   ├── RestaurantNotificationService.java
│   └── RestaurantService.java
├── todos/                            # Service layer pattern
│   ├── Todo.java
│   ├── TodoController.java
│   ├── TodoService.java
│   └── TraditionalTodoService.java
└── users/                            # API versioning example
    ├── User.java
    ├── UserController.java
    ├── UserDTOv1.java
    ├── UserDTOv2.java
    ├── UserMapper.java
    └── UserRepository.java
```

## 🛠️ Technology Stack

- **Java**: 25
- **Spring Boot**: 4.0.0-RC1
- **Build Tool**: Maven
- **Key Dependencies**:
  - `spring-boot-starter-webmvc`: Web framework
  - `spring-boot-restclient`: HTTP client
  - `spring-boot-starter-webmvc-test`: Testing framework

## 🎯 Core Spring Boot 4 Features Demonstrated

| Feature                | Module        | Description                                             |
| ---------------------- | ------------- | ------------------------------------------------------- |
| **Retry & Resilience** | driver        | Exponential backoff, retry listeners, custom exceptions |
| **API Versioning**     | users         | Multiple API versions with DTOs and mappers             |
| **JSON Views**         | donuts        | Role-based response serialization                       |
| **Virtual Threads**    | restaurant    | Lightweight concurrency with Project Loom               |
| **RestClient**         | posts, config | Modern HTTP client API                                  |
| **Service Layer**      | todos         | Clean architecture with interfaces                      |
| **Exception Handling** | Global        | Custom exceptions and error management                  |
| **Data Loading**       | Various       | Resource-based data initialization                      |

## 📝 Running the Application

```bash
# Build the project
./mvnw clean build

# Run the application
./mvnw spring-boot:run

# Run tests
./mvnw test
```

## 🧪 Testing

The project includes comprehensive tests for different modules:

- **`posts/PostControllerTest.java`**: Unit tests for post endpoints
- **`todos/TodoControllerLiveTest.java`**: Integration tests
- **`todos/TodoControllerMockTest.java`**: Mocked service tests
- **`todos/TodoControllerServerTest.java`**: Server integration tests

```bash
# Run all tests
./mvnw test

# Run specific test class
./mvnw test -Dtest=TodoControllerMockTest
```

## 🔍 Key Concepts

### Exponential Backoff Retry Strategy

Demonstrates how to implement resilience in distributed systems with configurable retry policies, delay multipliers, and maximum limits.

### API Versioning

Shows how to maintain backward compatibility while evolving API contracts using versioned DTOs and separate endpoints.

### Role-Based Serialization

Uses Jackson's `@JsonView` annotations to control which fields are included in JSON responses based on the requesting user's role.

### Virtual Threads

Leverages Java 25's Project Loom for creating millions of lightweight threads that don't consume OS threads directly.

## 📚 Resources

- [Spring Boot 4 Documentation](https://spring.io/projects/spring-boot)
- [Project Loom - Virtual Threads](https://openjdk.org/projects/loom/)
- [Java 25 Release Notes](https://jdk.java.net/25/)
- [RestClient Spring Boot 4](https://spring.io/blog/2023/06/23/introducing-spring-http-interface)

## 👨‍💻 Author

Joseph - Tutorial Developer

## 📄 License

MIT License

---

**Last Updated**: November 2025  
**Version**: 0.0.1-SNAPSHOT
