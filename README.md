# Java Legacy Benchmark Suite: Investment Portfolio Management System

![Project Status: Active](https://img.shields.io/badge/Project%20Status-Active-green.svg)
![Java](https://img.shields.io/badge/Java-17-blue.svg)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-brightgreen.svg)

A production-grade Java rewrite of the COBOL Investment Portfolio Management System, demonstrating modern enterprise Java architecture and design patterns for legacy system modernization.

## Project Overview

This project is a complete Java rewrite of the COBOL Legacy Benchmark Suite, transforming mainframe COBOL code into a modern Spring Boot microservices architecture. It serves as a reference implementation for COBOL-to-Java modernization efforts.

### Purpose

- **Modernization Reference**: Provides a comprehensive example of transforming COBOL mainframe applications to Java
- **Architecture Showcase**: Demonstrates modern Java enterprise patterns (Spring Boot, JPA, REST APIs, Batch Processing)
- **Side-by-Side Comparison**: Allows comparison between COBOL and Java implementations of the same business logic
- **Training and Education**: Serves as a learning resource for teams modernizing legacy systems

## Key Features

- **Modern Architecture**: Multi-module Maven project with clear separation of concerns
- **Spring Boot Framework**: Leverages Spring ecosystem for dependency injection, data access, and batch processing
- **RESTful APIs**: Replaces CICS online transactions with REST endpoints
- **JPA/Hibernate**: Modern database access replacing embedded SQL and VSAM files
- **Spring Batch**: Batch processing framework replacing JCL jobs
- **Comprehensive Testing**: Unit and integration tests for all components
- **Production-Ready**: Includes error handling, audit logging, validation, and monitoring

## Architecture

### Technology Stack

| Layer | Technology |
|-------|-----------|
| **Framework** | Spring Boot 3.2.0 |
| **Language** | Java 17 |
| **Database** | H2 (embedded), compatible with DB2 |
| **Data Access** | Spring Data JPA / Hibernate |
| **Batch Processing** | Spring Batch 5.1.0 |
| **REST API** | Spring Web MVC |
| **Security** | Spring Security |
| **Build Tool** | Maven 3.8+ |
| **Logging** | SLF4J / Logback |

### Project Structure

```
java-legacy-benchmark-suite/
├── common-model/              # Domain models, DTOs, and enums
│   └── src/main/java/com/investment/portfolio/
│       ├── model/            # Enums (TransactionType, PortfolioStatus, etc.)
│       └── dto/              # Data Transfer Objects
│
├── database/                  # JPA entities and repositories
│   └── src/main/java/com/investment/portfolio/
│       ├── entity/           # JPA entities (PortfolioMaster, TransactionHistory, etc.)
│       └── repository/       # Spring Data repositories
│
├── portfolio-management/      # Business logic services
│   └── src/main/java/com/investment/portfolio/service/
│       ├── PortfolioService.java      # PORTMSTR functionality
│       ├── TransactionService.java    # PORTTRAN functionality
│       ├── ValidationService.java     # PORTVALD functionality
│       ├── AuditService.java         # AUDPROC functionality
│       └── ErrorService.java         # ERRPROC functionality
│
├── batch-processing/          # Batch jobs (Spring Batch)
│   └── src/main/java/com/investment/portfolio/batch/
│       ├── BatchConfiguration.java    # Job definitions
│       └── BatchApplication.java      # Entry point
│
├── online-services/           # REST API (replaces CICS)
│   └── src/main/java/com/investment/portfolio/api/
│       ├── PortfolioController.java   # INQPORT endpoints
│       ├── TransactionController.java # INQHIST endpoints
│       └── OnlineApplication.java     # Entry point
│
├── reporting/                 # Report generation
│   └── src/main/java/com/investment/portfolio/reporting/
│       └── ReportService.java        # RPTPOS00, RPTAUD00, RPTSTA00
│
├── utilities/                 # System utilities
│   └── src/main/java/com/investment/portfolio/util/
│       ├── SystemMonitorService.java # UTLMON00
│       └── DataValidationService.java # UTLVAL00
│
└── test-suite/               # Integration and unit tests
```

## COBOL to Java Mapping

### Program Mapping

| COBOL Program | Java Component | Description |
|--------------|----------------|-------------|
| **PORTMSTR** | PortfolioService | Portfolio CRUD operations |
| **PORTTRAN** | TransactionService | Transaction processing (BUY/SELL/TRANSFER/FEE) |
| **PORTVALD** | ValidationService | Business rule validation |
| **AUDPROC** | AuditService | Audit trail logging |
| **ERRPROC** | ErrorService | Error handling and logging |
| **INQPORT** | PortfolioController | Portfolio inquiry API |
| **INQHIST** | TransactionController | Transaction history API |
| **HISTLD00** | Spring Batch Job | History data loading |
| **POSUPDT** | Spring Batch Job | Position updates |
| **RPTPOS00** | ReportService.generatePositionReport() | Position reports |
| **RPTAUD00** | ReportService.generateAuditReport() | Audit reports |
| **RPTSTA00** | ReportService.generateStatisticsReport() | Statistics reports |
| **UTLMON00** | SystemMonitorService | System monitoring |
| **UTLVAL00** | DataValidationService | Data validation |

### Data Structure Mapping

| COBOL Component | Java Component | Description |
|----------------|----------------|-------------|
| **PORTFLIO.cpy** | PortfolioMaster (JPA Entity) | Portfolio record |
| **TRNREC.cpy** | TransactionHistory (JPA Entity) | Transaction record |
| **POSREC.cpy** | InvestmentPosition (JPA Entity) | Position record |
| **AUDITLOG.cpy** | AuditLog (JPA Entity) | Audit trail record |
| **ERRHAND.cpy** | ErrorLog (JPA Entity) | Error log record |
| **VSAM PORTMSTR** | H2/JPA Table: PORTFOLIO_MASTER | Portfolio master file |
| **VSAM TRANHIST** | H2/JPA Table: TRANSACTION_HISTORY | Transaction history file |
| **VSAM POSHIST** | H2/JPA Table: INVESTMENT_POSITIONS | Position history file |
| **DB2 Tables** | JPA Entities with H2 | Relational database access |

### Pattern Mapping

| COBOL Pattern | Java Pattern |
|--------------|--------------|
| **Copybooks** | Common Model (DTOs, Enums) |
| **CALL subroutine** | Service dependency injection |
| **File I/O (READ/WRITE)** | JPA Repository methods |
| **Embedded SQL** | Spring Data JPA / JPQL |
| **CICS Transactions** | REST API endpoints |
| **JCL Batch Jobs** | Spring Batch jobs |
| **Return Codes** | Exceptions and ReturnCode enum |
| **Audit Trail** | AOP / Service methods |
| **Error Handling** | Try-catch with ErrorService |

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.8 or higher
- Git

### Building the Project

```bash
# Clone the repository
git clone <repository-url>
cd Java-Legacy-Benchmark-Suite

# Build all modules
mvn clean install

# Build specific module
cd online-services
mvn clean package
```

### Running the Applications

#### Online Services (REST API)

```bash
cd online-services
mvn spring-boot:run
```

The API will be available at: `http://localhost:8080/portfolio`

API endpoints:
- `GET /api/portfolios/{id}` - Get portfolio by ID
- `POST /api/portfolios` - Create new portfolio
- `PUT /api/portfolios/{id}` - Update portfolio
- `DELETE /api/portfolios/{id}` - Close portfolio
- `GET /api/transactions/portfolio/{id}` - Get transaction history
- `POST /api/transactions` - Process new transaction

#### Batch Processing

```bash
cd batch-processing
mvn spring-boot:run
```

Available batch jobs:
- `transactionProcessingJob` - Process pending transactions
- `positionUpdateJob` - Update position records
- `historyLoaderJob` - Load history data

#### H2 Console

Access the H2 database console at: `http://localhost:8080/portfolio/h2-console`

- **JDBC URL**: `jdbc:h2:mem:portfoliodb`
- **Username**: `sa`
- **Password**: (empty)

## API Examples

### Create Portfolio

```bash
curl -X POST http://localhost:8080/portfolio/api/portfolios \
  -H "Content-Type: application/json" \
  -H "X-User-Id: USER001" \
  -d '{
    "portfolioId": "PORT0001",
    "accountType": "STK",
    "branchId": "01",
    "clientId": "1234567890",
    "portfolioName": "Tech Growth Portfolio",
    "currencyCode": "USD",
    "riskLevel": "H",
    "status": "ACTIVE"
  }'
```

### Get Portfolio

```bash
curl http://localhost:8080/portfolio/api/portfolios/PORT0001
```

### Process Transaction

```bash
curl -X POST http://localhost:8080/portfolio/api/transactions \
  -H "Content-Type: application/json" \
  -H "X-User-Id: USER001" \
  -d '{
    "portfolioId": "PORT0001",
    "investmentId": "AAPL",
    "transactionType": "BUY",
    "quantity": 100,
    "price": 150.00,
    "amount": 15000.00,
    "currencyCode": "USD"
  }'
```

### Get Transaction History

```bash
curl "http://localhost:8080/portfolio/api/transactions/portfolio/PORT0001"
```

## Database Schema

### PORTFOLIO_MASTER
```sql
CREATE TABLE PORTFOLIO_MASTER (
    portfolio_id VARCHAR(8) PRIMARY KEY,
    account_type VARCHAR(2),
    branch_id VARCHAR(2),
    client_id VARCHAR(10),
    portfolio_name VARCHAR(50),
    currency_code VARCHAR(3),
    risk_level VARCHAR(1),
    status VARCHAR(1),
    open_date DATE,
    close_date DATE,
    total_value DECIMAL(18,2),
    total_cost DECIMAL(18,2),
    last_maint_date TIMESTAMP,
    last_maint_user VARCHAR(8)
);
```

### INVESTMENT_POSITIONS
```sql
CREATE TABLE INVESTMENT_POSITIONS (
    portfolio_id VARCHAR(8),
    investment_id VARCHAR(10),
    position_date DATE,
    quantity DECIMAL(18,4),
    cost_basis DECIMAL(18,2),
    market_value DECIMAL(18,2),
    currency_code VARCHAR(3),
    last_maint_date TIMESTAMP,
    last_maint_user VARCHAR(8),
    PRIMARY KEY (portfolio_id, investment_id, position_date)
);
```

### TRANSACTION_HISTORY
```sql
CREATE TABLE TRANSACTION_HISTORY (
    transaction_id VARCHAR(20) PRIMARY KEY,
    portfolio_id VARCHAR(8),
    transaction_date DATE,
    transaction_time TIME,
    investment_id VARCHAR(10),
    transaction_type VARCHAR(2),
    quantity DECIMAL(18,4),
    price DECIMAL(18,4),
    amount DECIMAL(18,2),
    currency_code VARCHAR(3),
    status VARCHAR(1),
    process_date TIMESTAMP,
    process_user VARCHAR(8)
);
```

## Business Logic

### Transaction Processing

The system supports four transaction types:

1. **BUY (BU)**: Purchase investment
   - Increases position quantity
   - Increases portfolio cost and value

2. **SELL (SL)**: Sell investment
   - Decreases position quantity
   - Decreases portfolio cost and value
   - Validates sufficient quantity

3. **TRANSFER (TR)**: Transfer between portfolios
   - Moves investment from one portfolio to another

4. **FEE (FE)**: Deduct fee
   - Decreases portfolio value

### Audit Trail

All operations are logged to the `AUDIT_LOG` table with:
- Timestamp and user information
- Before and after images of data
- Operation type (CREATE, UPDATE, DELETE)
- Success/failure status

### Error Handling

Errors are logged to the `ERRLOG` table with:
- Error severity (INFO, WARNING, ERROR, SEVERE, CRITICAL)
- Error type (System, Application, Data)
- Detailed error messages
- Stack traces and context

## Testing

### Run Unit Tests

```bash
mvn test
```

### Run Integration Tests

```bash
mvn verify
```

### Test Coverage

```bash
mvn jacoco:report
```

## Configuration

### Database Configuration

Edit `application.yml` to configure database:

```yaml
spring:
  datasource:
    url: jdbc:h2:mem:portfoliodb
    # For DB2:
    # url: jdbc:db2://localhost:50000/portfoliodb
    # driver-class-name: com.ibm.db2.jcc.DB2Driver
```

### Security Configuration

Basic authentication is enabled by default:
- Username: `admin`
- Password: `admin`

For production, configure proper authentication in `SecurityConfig.java`.

## Deployment

### Building for Production

```bash
mvn clean package -Pprod
```

### Docker Deployment

```bash
# Build Docker image
docker build -t investment-portfolio-api:latest online-services/

# Run container
docker run -p 8080:8080 investment-portfolio-api:latest
```

## Comparison with COBOL

### Advantages of Java Implementation

1. **Modern Architecture**: Microservices, REST APIs, cloud-ready
2. **Developer Productivity**: Rich ecosystem, IDEs, debugging tools
3. **Scalability**: Horizontal scaling, load balancing
4. **Integration**: Easy integration with modern systems
5. **Maintainability**: Clear separation of concerns, modular design
6. **Testing**: Comprehensive testing frameworks
7. **Performance**: Multi-threading, async processing

### COBOL Characteristics Preserved

1. **Business Logic**: Identical transaction processing rules
2. **Data Validation**: Same validation rules as PORTVALD
3. **Audit Trail**: Complete audit logging like AUDPROC
4. **Error Handling**: Comprehensive error logging like ERRPROC
5. **Batch Processing**: Similar batch job structure
6. **Transaction Types**: BUY, SELL, TRANSFER, FEE preserved

## Development Standards

- **Code Style**: Google Java Style Guide
- **Testing**: Minimum 80% code coverage
- **Documentation**: Javadoc for all public APIs
- **Logging**: SLF4J with structured logging
- **Error Handling**: Never swallow exceptions
- **Security**: Input validation, SQL injection prevention

## Future Enhancements

- [ ] Kafka integration for event-driven architecture
- [ ] Redis caching for performance optimization
- [ ] OAuth2/JWT authentication
- [ ] Swagger/OpenAPI documentation
- [ ] Kubernetes deployment configurations
- [ ] Performance monitoring with Micrometer/Prometheus
- [ ] GraphQL API alternative
- [ ] Real-time WebSocket notifications

## Contributing

Contributions are welcome! Please see the [Contributing Guidelines](CONTRIBUTING.md) for more information.

## License

[Appropriate License]

## Acknowledgments

- Original COBOL implementation: COBOL-Legacy-Benchmark-Suite
- Developed as a reference for COBOL-to-Java modernization
- Uses Spring Framework and Spring Boot ecosystem

## Support

For questions or issues, please open an issue on GitHub.

---

**Note**: This is a reference implementation for educational and benchmarking purposes. While production-ready in architecture, additional hardening and customization would be needed for actual deployment.
