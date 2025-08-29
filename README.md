# Fraud Detection Service

This service provides a REST API for fraud detection using a SOAP web service.

## API Endpoints

### Evaluate Fraud

**Endpoint:** `POST /api/fraud/evaluate`

**Description:** Evaluates a transaction for potential fraud.

**Request Body:**
```json
{
  "transactionKey": "TRX123456789",
  "transactionType": "PAYMENT",
  "amount": 1000.00,
  "accountNumber": "ACC987654321",
  "partyName": "John Doe"
}
```

**Response Body:**
```json
{
  "returnCode": 0,
  "message": "Success",
  "additionalData": null,
  "actimizeAnalyticsScore": 75.5,
  "actimizeTransactionScore": 80.2,
  "isAlertGenerated": false,
  "modelScoreCd": "LOW_RISK",
  "operationKey": "OP123456",
  "transactionKey": "TRX123456789",
  "userAnalyticsScore": 65.3
}
```

## Sample Request

A sample request JSON is provided in `src/main/resources/sample-request.json`.

## Implementation Details

The service uses Spring Boot to expose a REST API that calls a SOAP web service for fraud detection. The SOAP service is defined in the WSDL file at `src/main/resources/wsdl/fraud.wsdl`.

The implementation consists of:

1. **FraudController**: REST controller that exposes the API endpoint
2. **FraudService**: Service that calls the SOAP web service
3. **FraudRequest**: Request object for the REST API
4. **FraudEvaluationResult**: Response object for the REST API

The SOAP client classes are generated from the WSDL file using the JAX-WS Maven plugin.

## Running the Service

To run the service, use the following command:

```
mvn spring-boot:run
```

The service will be available at `http://localhost:8080`.

## Testing the API

You can test the API using curl:

```
curl -X POST -H "Content-Type: application/json" -d @src/main/resources/sample-request.json http://localhost:8080/api/fraud/evaluate
```

Or using a tool like Postman.