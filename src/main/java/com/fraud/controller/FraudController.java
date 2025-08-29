package com.fraud.controller;

import com.fraud.client.ObjectFactory;
import com.fraud.client.TFWSEvaluateGenericV2GenericType;
import com.fraud.service.FraudEvaluationResult;
import com.fraud.service.FraudService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for fraud evaluation.
 */
@RestController
@RequestMapping("/api/fraud")
public class FraudController {

    private final FraudService fraudService;
    private final ObjectFactory objectFactory;

    @Autowired
    public FraudController(FraudService fraudService) {
        this.fraudService = fraudService;
        this.objectFactory = new ObjectFactory();
    }

    /**
     * Endpoint for evaluating fraud.
     *
     * @param request The fraud evaluation request
     * @return The fraud evaluation result
     */
    @PostMapping("/evaluate")
    public ResponseEntity<FraudEvaluationResult> evaluateFraud(@RequestBody FraudRequest request) {
        // Convert the REST request to a SOAP request
        TFWSEvaluateGenericV2GenericType soapRequest = convertToSoapRequest(request);

        // Call the service
        FraudEvaluationResult result = fraudService.evaluateFraud(soapRequest);

        // Return the result
        return ResponseEntity.ok(result);
    }

    /**
     * Converts a REST request to a SOAP request.
     *
     * @param request The REST request
     * @return The SOAP request
     */
    private TFWSEvaluateGenericV2GenericType convertToSoapRequest(FraudRequest request) {
        TFWSEvaluateGenericV2GenericType soapRequest = new TFWSEvaluateGenericV2GenericType();

        // Set the base transaction fields
        if (request.getTransactionKey() != null || request.getTransactionType() != null) {
            soapRequest.setBaseTransaction(objectFactory.createTFWSEvaluateGenericV2GenericTypeBaseTransaction(
                createBaseTransaction(request.getTransactionKey(), request.getTransactionType())));
        }

        // Set the amount if provided
        if (request.getAmount() != null) {
            com.fraud.client.IFMAmountTypeV3 amountType = new com.fraud.client.IFMAmountTypeV3();
            amountType.setOriginalAmount(objectFactory.createIFMAmountTypeV3OriginalAmount(request.getAmount()));
            soapRequest.setAmount(objectFactory.createTFWSEvaluateGenericV2GenericTypeAmount(amountType));
        }

        // Set the account reference if account number is provided
        if (request.getAccountNumber() != null) {
            com.fraud.client.IFMAccountReferenceTypeV4 accountRef = new com.fraud.client.IFMAccountReferenceTypeV4();
            accountRef.setAccountName(objectFactory.createIFMAccountReferenceTypeV4AccountName(request.getAccountNumber()));
            soapRequest.setAccountReference(objectFactory.createTFWSEvaluateGenericV2GenericTypeAccountReference(accountRef));
        }

        // Set the party reference if party name is provided
        if (request.getPartyName() != null) {
            com.fraud.client.IFMPartyReferenceTypeV4 partyRef = new com.fraud.client.IFMPartyReferenceTypeV4();
            partyRef.setName(objectFactory.createIFMPartyReferenceTypeV4Name(request.getPartyName()));
            soapRequest.setPartyReference(objectFactory.createTFWSEvaluateGenericV2GenericTypePartyReference(partyRef));
        }

        return soapRequest;
    }

    /**
     * Creates a base transaction object.
     *
     * @param transactionKey The transaction key
     * @param transactionType The transaction type
     * @return The base transaction object
     */
    private com.fraud.client.IFMBaseTransactionTypeV3 createBaseTransaction(String transactionKey, String transactionType) {
        com.fraud.client.IFMBaseTransactionTypeV3 baseTransaction = new com.fraud.client.IFMBaseTransactionTypeV3();

        if (transactionKey != null) {
            baseTransaction.setTransactionKey(objectFactory.createIFMBaseTransactionTypeV3TransactionKey(transactionKey));
        }

        if (transactionType != null) {
            baseTransaction.setTransactionType(objectFactory.createIFMBaseTransactionTypeV3TransactionType(transactionType));
        }

        return baseTransaction;
    }
}
