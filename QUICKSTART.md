# Quick Start Guide

Get up and running with the Java Legacy Benchmark Suite in 5 minutes!

## Prerequisites

- Java 17 or higher
- Maven 3.8 or higher

## Quick Start

### 1. Build the Project

```bash
cd Java-Legacy-Benchmark-Suite
mvn clean install
```

### 2. Run the Online Services API

```bash
cd online-services
mvn spring-boot:run
```

The API will start at: `http://localhost:8080/portfolio`

### 3. Test the API

#### Create a Portfolio
```bash
curl -X POST http://localhost:8080/portfolio/api/portfolios \
  -H "Content-Type: application/json" \
  -H "X-User-Id: USER001" \
  -d '{
    "portfolioId": "PORT0001",
    "accountType": "STK",
    "branchId": "01",
    "clientId": "1234567890",
    "portfolioName": "My First Portfolio",
    "currencyCode": "USD",
    "riskLevel": "M"
  }'
```

#### Get Portfolio
```bash
curl http://localhost:8080/portfolio/api/portfolios/PORT0001
```

#### Process a Transaction
```bash
curl -X POST http://localhost:8080/portfolio/api/transactions \
  -H "Content-Type: application/json" \
  -H "X-User-Id: USER001" \
  -d '{
    "portfolioId": "PORT0001",
    "investmentId": "AAPL",
    "transactionType": "BUY",
    "quantity": 10,
    "price": 150.00,
    "amount": 1500.00,
    "currencyCode": "USD"
  }'
```

#### Get Transaction History
```bash
curl http://localhost:8080/portfolio/api/transactions/portfolio/PORT0001
```

### 4. Access H2 Database Console

Open your browser and go to: `http://localhost:8080/portfolio/h2-console`

- **JDBC URL**: `jdbc:h2:mem:portfoliodb`
- **Username**: `sa`
- **Password**: (leave empty)

### 5. Run Batch Jobs

```bash
cd batch-processing
mvn spring-boot:run
```

## Next Steps

- Read the [README.md](README.md) for detailed documentation
- Check [ARCHITECTURE.md](ARCHITECTURE.md) for system architecture
- Review [CONTRIBUTING.md](CONTRIBUTING.md) if you want to contribute

## Common Issues

### Port 8080 Already in Use

Change the port in `online-services/src/main/resources/application.yml`:
```yaml
server:
  port: 8081  # Change to any available port
```

### Build Failures

Make sure you have Java 17 or higher:
```bash
java -version
```

Clean and rebuild:
```bash
mvn clean install -U
```

## Sample Data

After starting the application, you can load sample data using the REST API or by accessing the H2 console and running SQL scripts.

## Support

For issues or questions, please open an issue on GitHub.
