# Architecture Documentation

## System Architecture

### Overview

The Java Legacy Benchmark Suite follows a multi-tier architecture:

```
┌─────────────────────────────────────────────────────────┐
│                    Presentation Layer                    │
│                  (REST API Controllers)                  │
└───────────────────┬─────────────────────────────────────┘
                    │
┌───────────────────▼─────────────────────────────────────┐
│                     Service Layer                        │
│        (Business Logic & Transaction Management)         │
└───────────────────┬─────────────────────────────────────┘
                    │
┌───────────────────▼─────────────────────────────────────┐
│                  Repository Layer                        │
│              (Spring Data JPA Repositories)              │
└───────────────────┬─────────────────────────────────────┘
                    │
┌───────────────────▼─────────────────────────────────────┐
│                    Database Layer                        │
│                  (H2 / DB2 Database)                     │
└─────────────────────────────────────────────────────────┘
```

## Module Dependencies

```
common-model
    ↑
    ├── database
    │       ↑
    │       ├── portfolio-management
    │       │       ↑
    │       │       ├── online-services
    │       │       ├── batch-processing
    │       │       ├── reporting
    │       │       └── utilities
    │       │
    │       └── test-suite
    │
    └── (all modules depend on common-model)
```

## Design Patterns

### 1. Repository Pattern
- **Purpose**: Abstract data access logic
- **Implementation**: Spring Data JPA repositories
- **Example**: `PortfolioMasterRepository`

### 2. Service Layer Pattern
- **Purpose**: Encapsulate business logic
- **Implementation**: `@Service` annotated classes
- **Example**: `PortfolioService`, `TransactionService`

### 3. DTO Pattern
- **Purpose**: Transfer data between layers
- **Implementation**: DTOs in common-model
- **Example**: `PortfolioDto`, `TransactionDto`

### 4. Strategy Pattern
- **Purpose**: Different transaction processing strategies
- **Implementation**: Transaction type enum with processing logic
- **Example**: BUY, SELL, TRANSFER, FEE processing

### 5. Aspect-Oriented Programming (AOP)
- **Purpose**: Cross-cutting concerns (audit, logging)
- **Implementation**: `@Transactional` annotations, audit service
- **Example**: `AuditService` logging operations

## Transaction Management

### ACID Properties

All database operations maintain ACID properties:
- **Atomicity**: Spring `@Transactional` ensures all-or-nothing execution
- **Consistency**: Validation services ensure data integrity
- **Isolation**: Database isolation levels prevent concurrent issues
- **Durability**: JPA persistence ensures data is saved

### Transaction Boundaries

- Service methods are transactional boundaries
- Read-only operations marked with `@Transactional(readOnly = true)`
- Audit and error logging use `REQUIRES_NEW` propagation

## Security Architecture

### Authentication
- Basic authentication (development)
- Configurable for OAuth2/JWT (production)

### Authorization
- Role-based access control
- Method-level security annotations

### Data Protection
- Input validation at controller and service layers
- SQL injection prevention via JPA/JPQL
- Audit trail for all operations

## Scalability Considerations

### Horizontal Scaling
- Stateless REST APIs allow multiple instances
- Database connection pooling
- Caching layer can be added (Redis)

### Performance Optimization
- JPA query optimization
- Batch processing for bulk operations
- Pagination for large result sets
- Lazy loading for entity relationships

## Monitoring and Observability

### Logging
- SLF4J with Logback
- Structured logging with contextual information
- Log levels: DEBUG, INFO, WARN, ERROR

### Metrics
- Micrometer integration ready
- Custom business metrics
- JVM and application metrics

### Health Checks
- Spring Boot Actuator endpoints
- Database connectivity checks
- Custom health indicators

## Deployment Architecture

### Development
```
Developer Workstation
    ↓
Local H2 Database
    ↓
Embedded Tomcat (port 8080)
```

### Production
```
Load Balancer
    ↓
Multiple Spring Boot Instances
    ↓
Connection Pool
    ↓
DB2 Database Cluster
```

## Migration Path from COBOL

### Phase 1: Parallel Run
- COBOL and Java systems run side-by-side
- Data synchronization between systems
- Comparison of outputs

### Phase 2: Gradual Cutover
- Route increasing traffic to Java system
- Monitor performance and errors
- Rollback capability maintained

### Phase 3: Full Migration
- Complete cutover to Java system
- COBOL system decommissioned
- Data migration completed

## Technology Choices

### Why Spring Boot?
- Comprehensive ecosystem
- Production-ready features (Actuator, Security)
- Easy integration with existing systems
- Large community and enterprise support

### Why H2/DB2?
- H2 for development (embedded, fast)
- DB2 for production (enterprise-grade, COBOL compatible)
- Easy switching via configuration

### Why JPA/Hibernate?
- Standard Java persistence API
- Database portability
- Automatic schema generation (development)
- Query optimization

### Why Spring Batch?
- Robust batch processing framework
- Chunk-oriented processing
- Transaction management
- Restart/recovery capabilities

## Future Enhancements

1. **Event-Driven Architecture**: Kafka integration for async processing
2. **CQRS**: Separate read and write models for scalability
3. **GraphQL**: Alternative API for flexible queries
4. **Microservices**: Split into smaller, independent services
5. **Containerization**: Docker and Kubernetes deployment
