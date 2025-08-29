
package com.fraud.client;

import java.math.BigDecimal;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.fraud.client package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private static final QName _FFWSEvaluateGenericV22GenericTupleTypeGeneric_QNAME = new QName("http://eh.actimize.com", "generic");
    private static final QName _FFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleTypeName_QNAME = new QName("http://eh.actimize.com", "name");
    private static final QName _FFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleTypeValue_QNAME = new QName("http://eh.actimize.com", "value");
    private static final QName _FFWSEvaluateGenericV22CustomFieldsSetSetTypeCustomFieldsSetInnerSet_QNAME = new QName("http://eh.actimize.com", "customFieldsSet_InnerSet");
    private static final QName _FFWSEvaluateGenericV22ActionResultsSetSetTypeActionResultsSetInnerSet_QNAME = new QName("http://eh.actimize.com", "actionResultsSet_InnerSet");
    private static final QName _FFWSEvaluateGenericV22CustomOutTupleTypeActimizeAnalyticsScore_QNAME = new QName("http://eh.actimize.com", "actimizeAnalyticsScore");
    private static final QName _FFWSEvaluateGenericV22CustomOutTupleTypeActimizeTransactionScore_QNAME = new QName("http://eh.actimize.com", "actimizeTransactionScore");
    private static final QName _FFWSEvaluateGenericV22CustomOutTupleTypeActionResultsSet_QNAME = new QName("http://eh.actimize.com", "actionResultsSet");
    private static final QName _FFWSEvaluateGenericV22CustomOutTupleTypeCustomFieldsSet_QNAME = new QName("http://eh.actimize.com", "customFieldsSet");
    private static final QName _FFWSEvaluateGenericV22CustomOutTupleTypeIsAlertGenerated_QNAME = new QName("http://eh.actimize.com", "isAlertGenerated");
    private static final QName _FFWSEvaluateGenericV22CustomOutTupleTypeModelScoreCd_QNAME = new QName("http://eh.actimize.com", "modelScoreCd");
    private static final QName _FFWSEvaluateGenericV22CustomOutTupleTypeOperationKey_QNAME = new QName("http://eh.actimize.com", "operationKey");
    private static final QName _FFWSEvaluateGenericV22CustomOutTupleTypeTransactionKey_QNAME = new QName("http://eh.actimize.com", "transactionKey");
    private static final QName _FFWSEvaluateGenericV22CustomOutTupleTypeUserAnalyticsScore_QNAME = new QName("http://eh.actimize.com", "userAnalyticsScore");
    private static final QName _EHResultAdditionalData_QNAME = new QName("http://eh.actimize.com", "additionalData");
    private static final QName _EHResultMessage_QNAME = new QName("http://eh.actimize.com", "message");
    private static final QName _EHResultReturnCode_QNAME = new QName("http://eh.actimize.com", "returnCode");
    private static final QName _IFMAccountOwnershipTypeV1BankingInd_QNAME = new QName("http://eh.actimize.com", "bankingInd");
    private static final QName _IFMAccountOwnershipTypeV1CreditCardInd_QNAME = new QName("http://eh.actimize.com", "creditCardInd");
    private static final QName _IFMAccountOwnershipTypeV1InsuranceInd_QNAME = new QName("http://eh.actimize.com", "insuranceInd");
    private static final QName _IFMAccountOwnershipTypeV1InvestmentsInd_QNAME = new QName("http://eh.actimize.com", "investmentsInd");
    private static final QName _IFMAccountOwnershipTypeV1LoanInd_QNAME = new QName("http://eh.actimize.com", "loanInd");
    private static final QName _IFMAccountOwnershipTypeV1LongSavingsInd_QNAME = new QName("http://eh.actimize.com", "longSavingsInd");
    private static final QName _IFMAccountOwnershipTypeV1MortgageInd_QNAME = new QName("http://eh.actimize.com", "mortgageInd");
    private static final QName _IFMAccountOwnershipTypeV1SavingsInd_QNAME = new QName("http://eh.actimize.com", "savingsInd");
    private static final QName _IFMPartyReferenceTypeV4AccountOwnershipReference_QNAME = new QName("http://eh.actimize.com", "accountOwnershipReference");
    private static final QName _IFMPartyReferenceTypeV4AddressData_QNAME = new QName("http://eh.actimize.com", "addressData");
    private static final QName _IFMPartyReferenceTypeV4BirthIncorpDate_QNAME = new QName("http://eh.actimize.com", "birthIncorpDate");
    private static final QName _IFMPartyReferenceTypeV4ContactReference_QNAME = new QName("http://eh.actimize.com", "contactReference");
    private static final QName _IFMPartyReferenceTypeV4EffectiveDate_QNAME = new QName("http://eh.actimize.com", "effectiveDate");
    private static final QName _IFMPartyReferenceTypeV4IndustryCode_QNAME = new QName("http://eh.actimize.com", "industryCode");
    private static final QName _IFMPartyReferenceTypeV4IndustryName_QNAME = new QName("http://eh.actimize.com", "industryName");
    private static final QName _IFMPartyReferenceTypeV4IndustrySectorCode_QNAME = new QName("http://eh.actimize.com", "industrySectorCode");
    private static final QName _IFMPartyReferenceTypeV4IndustrySectorName_QNAME = new QName("http://eh.actimize.com", "industrySectorName");
    private static final QName _IFMPartyReferenceTypeV4IsOurEmployee_QNAME = new QName("http://eh.actimize.com", "isOurEmployee");
    private static final QName _IFMPartyReferenceTypeV4LastName_QNAME = new QName("http://eh.actimize.com", "lastName");
    private static final QName _IFMPartyReferenceTypeV4OnlineServiceJoinDate_QNAME = new QName("http://eh.actimize.com", "onlineServiceJoinDate");
    private static final QName _IFMPartyReferenceTypeV4PartyType_QNAME = new QName("http://eh.actimize.com", "partyType");
    private static final QName _IFMPartyReferenceTypeV4ReferenceUpdateDates_QNAME = new QName("http://eh.actimize.com", "referenceUpdateDates");
    private static final QName _IFMPartyReferenceTypeV4TaxId_QNAME = new QName("http://eh.actimize.com", "taxId");
    private static final QName _IFMPartyRelationReferenceTypeV1PartyRelationType_QNAME = new QName("http://eh.actimize.com", "partyRelationType");
    private static final QName _IFMPartyRelationReferenceTypeV1StartDate_QNAME = new QName("http://eh.actimize.com", "startDate");
    private static final QName _IFMAccountReferenceTypeV4AccountName_QNAME = new QName("http://eh.actimize.com", "accountName");
    private static final QName _IFMAccountReferenceTypeV4AccountStatementGenerationDayOfMonth_QNAME = new QName("http://eh.actimize.com", "accountStatementGenerationDayOfMonth");
    private static final QName _IFMAccountReferenceTypeV4AccountType_QNAME = new QName("http://eh.actimize.com", "accountType");
    private static final QName _IFMAccountReferenceTypeV4HoldingBranchKey_QNAME = new QName("http://eh.actimize.com", "holdingBranchKey");
    private static final QName _IFMAccountReferenceTypeV4IsEmployeeOwned_QNAME = new QName("http://eh.actimize.com", "isEmployeeOwned");
    private static final QName _IFMAccountReferenceTypeV4IsPositivePay_QNAME = new QName("http://eh.actimize.com", "isPositivePay");
    private static final QName _IFMAccountReferenceTypeV4IsSweepAccount_QNAME = new QName("http://eh.actimize.com", "isSweepAccount");
    private static final QName _IFMAccountReferenceTypeV4NumberOfRelatedParties_QNAME = new QName("http://eh.actimize.com", "numberOfRelatedParties");
    private static final QName _IFMAccountReferenceTypeV4OpenDate_QNAME = new QName("http://eh.actimize.com", "openDate");
    private static final QName _IFMAccountReferenceTypeV4OpeningBranchKey_QNAME = new QName("http://eh.actimize.com", "openingBranchKey");
    private static final QName _IFMAccountReferenceTypeV4OpeningChannelCd_QNAME = new QName("http://eh.actimize.com", "openingChannelCd");
    private static final QName _IFMAccountReferenceTypeV4OverdraftLimit_QNAME = new QName("http://eh.actimize.com", "overdraftLimit");
    private static final QName _IFMAccountReferenceTypeV4PartyRelationReference_QNAME = new QName("http://eh.actimize.com", "partyRelationReference");
    private static final QName _IFMAccountReferenceTypeV4PrimaryPartyKey_QNAME = new QName("http://eh.actimize.com", "primaryPartyKey");
    private static final QName _IFMAccountReferenceTypeV4ReferenceUpdateDate_QNAME = new QName("http://eh.actimize.com", "referenceUpdateDate");
    private static final QName _IFMAccountReferenceTypeV4RenewalDate_QNAME = new QName("http://eh.actimize.com", "renewalDate");
    private static final QName _IFMAccountReferenceTypeV4Status_QNAME = new QName("http://eh.actimize.com", "status");
    private static final QName _IFMTrxPartyDataTypeV3BirthIncorpCity_QNAME = new QName("http://eh.actimize.com", "birthIncorpCity");
    private static final QName _IFMTrxPartyDataTypeV3BirthIncorpCountryCd_QNAME = new QName("http://eh.actimize.com", "birthIncorpCountryCd");
    private static final QName _IFMTrxPartyDataTypeV3PaymentsSchemePartyId_QNAME = new QName("http://eh.actimize.com", "paymentsSchemePartyId");
    private static final QName _IFMMobileDeviceTypeV2AndroidId_QNAME = new QName("http://eh.actimize.com", "androidId");
    private static final QName _IFMMobileDeviceTypeV2AppVersion_QNAME = new QName("http://eh.actimize.com", "appVersion");
    private static final QName _IFMMobileDeviceTypeV2AppleIdentifierForVendor_QNAME = new QName("http://eh.actimize.com", "appleIdentifierForVendor");
    private static final QName _IFMMobileDeviceTypeV2CellId_QNAME = new QName("http://eh.actimize.com", "cellId");
    private static final QName _IFMMobileDeviceTypeV2CellTowerCode_QNAME = new QName("http://eh.actimize.com", "cellTowerCode");
    private static final QName _IFMMobileDeviceTypeV2ConnectionTypeCd_QNAME = new QName("http://eh.actimize.com", "connectionTypeCd");
    private static final QName _IFMMobileDeviceTypeV2DeviceId_QNAME = new QName("http://eh.actimize.com", "deviceId");
    private static final QName _IFMMobileDeviceTypeV2DeviceModel_QNAME = new QName("http://eh.actimize.com", "deviceModel");
    private static final QName _IFMMobileDeviceTypeV2DeviceName_QNAME = new QName("http://eh.actimize.com", "deviceName");
    private static final QName _IFMMobileDeviceTypeV2GpsCoordinates_QNAME = new QName("http://eh.actimize.com", "gpsCoordinates");
    private static final QName _IFMMobileDeviceTypeV2Imei_QNAME = new QName("http://eh.actimize.com", "imei");
    private static final QName _IFMMobileDeviceTypeV2Imsi_QNAME = new QName("http://eh.actimize.com", "imsi");
    private static final QName _IFMMobileDeviceTypeV2InstalledAppList_QNAME = new QName("http://eh.actimize.com", "installedAppList");
    private static final QName _IFMMobileDeviceTypeV2IsRootedJailBroken_QNAME = new QName("http://eh.actimize.com", "isRootedJailBroken");
    private static final QName _IFMMobileDeviceTypeV2ItuMobileCountryCode_QNAME = new QName("http://eh.actimize.com", "ituMobileCountryCode");
    private static final QName _IFMMobileDeviceTypeV2ItuMobileNetworkCode_QNAME = new QName("http://eh.actimize.com", "ituMobileNetworkCode");
    private static final QName _IFMMobileDeviceTypeV2MalwareInd_QNAME = new QName("http://eh.actimize.com", "malwareInd");
    private static final QName _IFMMobileDeviceTypeV2MalwareReasonCode_QNAME = new QName("http://eh.actimize.com", "malwareReasonCode");
    private static final QName _IFMMobileDeviceTypeV2MobileDeviceData_QNAME = new QName("http://eh.actimize.com", "mobileDeviceData");
    private static final QName _IFMMobileDeviceTypeV2NetworkName_QNAME = new QName("http://eh.actimize.com", "networkName");
    private static final QName _IFMMobileDeviceTypeV2Os_QNAME = new QName("http://eh.actimize.com", "os");
    private static final QName _IFMMobileDeviceTypeV2OsVersion_QNAME = new QName("http://eh.actimize.com", "osVersion");
    private static final QName _IFMMobileDeviceTypeV2PhoneNumber_QNAME = new QName("http://eh.actimize.com", "phoneNumber");
    private static final QName _IFMMobileDeviceTypeV2RootedJailBrokenReasonCode_QNAME = new QName("http://eh.actimize.com", "rootedJailBrokenReasonCode");
    private static final QName _IFMMobileDeviceTypeV2ScreenResolution_QNAME = new QName("http://eh.actimize.com", "screenResolution");
    private static final QName _IFMMobileDeviceTypeV2SimISOcountryCode_QNAME = new QName("http://eh.actimize.com", "simISOcountryCode");
    private static final QName _IFMMobileDeviceTypeV2TimeZone_QNAME = new QName("http://eh.actimize.com", "timeZone");
    private static final QName _IFMPaymentSystemInformationTypeV1Identifier_QNAME = new QName("http://eh.actimize.com", "identifier");
    private static final QName _IFMPaymentSystemInformationTypeV1RoutingNumber_QNAME = new QName("http://eh.actimize.com", "routingNumber");
    private static final QName _IFMPaymentSystemInformationTypeV1RoutingType_QNAME = new QName("http://eh.actimize.com", "routingType");
    private static final QName _IFMUserDefinedComplexTypesV1DataOfUserDefinedType_QNAME = new QName("http://eh.actimize.com", "dataOfUserDefinedType");
    private static final QName _IFMTrxServicesChangeTransactionTypeV2DefaultUDMUUpdateInd_QNAME = new QName("http://eh.actimize.com", "defaultUDMUUpdateInd");
    private static final QName _IFMTrxServicesChangeTransactionTypeV2EntityStaticDataId_QNAME = new QName("http://eh.actimize.com", "entityStaticDataId");
    private static final QName _IFMTrxServicesChangeTransactionTypeV2NewValue_QNAME = new QName("http://eh.actimize.com", "newValue");
    private static final QName _IFMTrxServicesChangeTransactionTypeV2OldValue_QNAME = new QName("http://eh.actimize.com", "oldValue");
    private static final QName _IFMExternalSystemScoreDataV3ExternalSystem1ReasonCode_QNAME = new QName("http://eh.actimize.com", "externalSystem1ReasonCode");
    private static final QName _IFMExternalSystemScoreDataV3ExternalSystem1Score_QNAME = new QName("http://eh.actimize.com", "externalSystem1Score");
    private static final QName _IFMExternalSystemScoreDataV3ExternalSystem2ReasonCode_QNAME = new QName("http://eh.actimize.com", "externalSystem2ReasonCode");
    private static final QName _IFMExternalSystemScoreDataV3ExternalSystem2Score_QNAME = new QName("http://eh.actimize.com", "externalSystem2Score");
    private static final QName _IFMExternalSystemScoreDataV3ExternalSystem3ReasonCode_QNAME = new QName("http://eh.actimize.com", "externalSystem3ReasonCode");
    private static final QName _IFMExternalSystemScoreDataV3ExternalSystem3Score_QNAME = new QName("http://eh.actimize.com", "externalSystem3Score");
    private static final QName _IFMExternalSystemScoreDataV3ExternalSystemCheckSignatureVerificationScore_QNAME = new QName("http://eh.actimize.com", "externalSystemCheckSignatureVerificationScore");
    private static final QName _IFMExternalSystemScoreDataV3ExternalSystemCheckVerificationScore_QNAME = new QName("http://eh.actimize.com", "externalSystemCheckVerificationScore");
    private static final QName _IFMExternalSystemScoreDataV3IsLowExternalSystem1ScoreMostRisky_QNAME = new QName("http://eh.actimize.com", "isLowExternalSystem1ScoreMostRisky");
    private static final QName _IFMExternalSystemScoreDataV3IsLowExternalSystem2ScoreMostRisky_QNAME = new QName("http://eh.actimize.com", "isLowExternalSystem2ScoreMostRisky");
    private static final QName _IFMExternalSystemScoreDataV3IsLowExternalSystem3ScoreMostRisky_QNAME = new QName("http://eh.actimize.com", "isLowExternalSystem3ScoreMostRisky");
    private static final QName _IFMExternalSystemScoreDataV3PartyOnBoardingScore_QNAME = new QName("http://eh.actimize.com", "partyOnBoardingScore");
    private static final QName _IFMExternalSystemScoreDataV3PartyOnBoardingThresholdScore_QNAME = new QName("http://eh.actimize.com", "partyOnBoardingThresholdScore");
    private static final QName _IFMBulkPaymentMetadataTypeV1CreditEntryCount_QNAME = new QName("http://eh.actimize.com", "creditEntryCount");
    private static final QName _IFMBulkPaymentMetadataTypeV1DebitEntryCount_QNAME = new QName("http://eh.actimize.com", "debitEntryCount");
    private static final QName _IFMBulkPaymentMetadataTypeV1EntriesDetailCount_QNAME = new QName("http://eh.actimize.com", "entriesDetailCount");
    private static final QName _IFMBulkPaymentMetadataTypeV1EntryAndAddendaCount_QNAME = new QName("http://eh.actimize.com", "entryAndAddendaCount");
    private static final QName _IFMBulkPaymentMetadataTypeV1HashTotal_QNAME = new QName("http://eh.actimize.com", "hashTotal");
    private static final QName _IFMBulkPaymentMetadataTypeV1TotalCreditEntryDollarAmount_QNAME = new QName("http://eh.actimize.com", "totalCreditEntryDollarAmount");
    private static final QName _IFMBulkPaymentMetadataTypeV1TotalDebitEntryDollarAmount_QNAME = new QName("http://eh.actimize.com", "totalDebitEntryDollarAmount");
    private static final QName _IFMMonetaryTransactionATypeV3BatchId_QNAME = new QName("http://eh.actimize.com", "batchId");
    private static final QName _IFMMonetaryTransactionATypeV3IsOriginated_QNAME = new QName("http://eh.actimize.com", "isOriginated");
    private static final QName _IFMMonetaryTransactionATypeV3LogicalFileSequenceId_QNAME = new QName("http://eh.actimize.com", "logicalFileSequenceId");
    private static final QName _IFMMonetaryTransactionATypeV3LogicalInputFileCreationDateTime_QNAME = new QName("http://eh.actimize.com", "logicalInputFileCreationDateTime");
    private static final QName _IFMMonetaryTransactionATypeV3LogicalInputFileCreationNormalizedDateTime_QNAME = new QName("http://eh.actimize.com", "logicalInputFileCreationNormalizedDateTime");
    private static final QName _IFMMerchantTransactionTypeV1AmexRefNumber_QNAME = new QName("http://eh.actimize.com", "amexRefNumber");
    private static final QName _IFMMerchantTransactionTypeV1Bin_QNAME = new QName("http://eh.actimize.com", "bin");
    private static final QName _IFMMerchantTransactionTypeV1CardIssuerReferenceData_QNAME = new QName("http://eh.actimize.com", "cardIssuerReferenceData");
    private static final QName _IFMMerchantTransactionTypeV1EcommerceSecurityCd_QNAME = new QName("http://eh.actimize.com", "ecommerceSecurityCd");
    private static final QName _IFMMerchantTransactionTypeV1ElectronicTerminalType_QNAME = new QName("http://eh.actimize.com", "electronicTerminalType");
    private static final QName _IFMMerchantTransactionTypeV1PaymentTypeIndicator_QNAME = new QName("http://eh.actimize.com", "paymentTypeIndicator");
    private static final QName _IFMMerchantTransactionTypeV1ProductTypeCd_QNAME = new QName("http://eh.actimize.com", "productTypeCd");
    private static final QName _IFMMerchantTransactionTypeV1ReferenceData_QNAME = new QName("http://eh.actimize.com", "referenceData");
    private static final QName _IFMServicesTransactionTypeV1EntityTypeCd_QNAME = new QName("http://eh.actimize.com", "entityTypeCd");
    private static final QName _IFMServicesTransactionTypeV1IsRelationTypePrimary_QNAME = new QName("http://eh.actimize.com", "isRelationTypePrimary");
    private static final QName _IFMServicesTransactionTypeV1ReasonCd_QNAME = new QName("http://eh.actimize.com", "reasonCd");
    private static final QName _IFMServicesTransactionTypeV1RelationTypeCd_QNAME = new QName("http://eh.actimize.com", "relationTypeCd");
    private static final QName _IFMServicesTransactionTypeV1TransactionTypeCd_QNAME = new QName("http://eh.actimize.com", "transactionTypeCd");
    private static final QName _IFMRequestForInformationTypeV1IncorrectInformationCode1_QNAME = new QName("http://eh.actimize.com", "incorrectInformationCode1");
    private static final QName _IFMRequestForInformationTypeV1IncorrectInformationCode10_QNAME = new QName("http://eh.actimize.com", "incorrectInformationCode10");
    private static final QName _IFMRequestForInformationTypeV1IncorrectInformationCode2_QNAME = new QName("http://eh.actimize.com", "incorrectInformationCode2");
    private static final QName _IFMRequestForInformationTypeV1IncorrectInformationCode3_QNAME = new QName("http://eh.actimize.com", "incorrectInformationCode3");
    private static final QName _IFMRequestForInformationTypeV1IncorrectInformationCode4_QNAME = new QName("http://eh.actimize.com", "incorrectInformationCode4");
    private static final QName _IFMRequestForInformationTypeV1IncorrectInformationCode5_QNAME = new QName("http://eh.actimize.com", "incorrectInformationCode5");
    private static final QName _IFMRequestForInformationTypeV1IncorrectInformationCode6_QNAME = new QName("http://eh.actimize.com", "incorrectInformationCode6");
    private static final QName _IFMRequestForInformationTypeV1IncorrectInformationCode7_QNAME = new QName("http://eh.actimize.com", "incorrectInformationCode7");
    private static final QName _IFMRequestForInformationTypeV1IncorrectInformationCode8_QNAME = new QName("http://eh.actimize.com", "incorrectInformationCode8");
    private static final QName _IFMRequestForInformationTypeV1IncorrectInformationCode9_QNAME = new QName("http://eh.actimize.com", "incorrectInformationCode9");
    private static final QName _IFMRequestForInformationTypeV1IncorrectInformationNarrative1_QNAME = new QName("http://eh.actimize.com", "incorrectInformationNarrative1");
    private static final QName _IFMRequestForInformationTypeV1IncorrectInformationNarrative10_QNAME = new QName("http://eh.actimize.com", "incorrectInformationNarrative10");
    private static final QName _IFMRequestForInformationTypeV1IncorrectInformationNarrative2_QNAME = new QName("http://eh.actimize.com", "incorrectInformationNarrative2");
    private static final QName _IFMRequestForInformationTypeV1IncorrectInformationNarrative3_QNAME = new QName("http://eh.actimize.com", "incorrectInformationNarrative3");
    private static final QName _IFMRequestForInformationTypeV1IncorrectInformationNarrative4_QNAME = new QName("http://eh.actimize.com", "incorrectInformationNarrative4");
    private static final QName _IFMRequestForInformationTypeV1IncorrectInformationNarrative5_QNAME = new QName("http://eh.actimize.com", "incorrectInformationNarrative5");
    private static final QName _IFMRequestForInformationTypeV1IncorrectInformationNarrative6_QNAME = new QName("http://eh.actimize.com", "incorrectInformationNarrative6");
    private static final QName _IFMRequestForInformationTypeV1IncorrectInformationNarrative7_QNAME = new QName("http://eh.actimize.com", "incorrectInformationNarrative7");
    private static final QName _IFMRequestForInformationTypeV1IncorrectInformationNarrative8_QNAME = new QName("http://eh.actimize.com", "incorrectInformationNarrative8");
    private static final QName _IFMRequestForInformationTypeV1IncorrectInformationNarrative9_QNAME = new QName("http://eh.actimize.com", "incorrectInformationNarrative9");
    private static final QName _IFMRequestForInformationTypeV1MissingInformationCode1_QNAME = new QName("http://eh.actimize.com", "missingInformationCode1");
    private static final QName _IFMRequestForInformationTypeV1MissingInformationCode2_QNAME = new QName("http://eh.actimize.com", "missingInformationCode2");
    private static final QName _IFMRequestForInformationTypeV1MissingInformationCode3_QNAME = new QName("http://eh.actimize.com", "missingInformationCode3");
    private static final QName _IFMRequestForInformationTypeV1MissingInformationCode4_QNAME = new QName("http://eh.actimize.com", "missingInformationCode4");
    private static final QName _IFMRequestForInformationTypeV1MissingInformationCode5_QNAME = new QName("http://eh.actimize.com", "missingInformationCode5");
    private static final QName _IFMRequestForInformationTypeV1MissingInformationCode6_QNAME = new QName("http://eh.actimize.com", "missingInformationCode6");
    private static final QName _IFMRequestForInformationTypeV1MissingInformationNarrative1_QNAME = new QName("http://eh.actimize.com", "missingInformationNarrative1");
    private static final QName _IFMRequestForInformationTypeV1MissingInformationNarrative2_QNAME = new QName("http://eh.actimize.com", "missingInformationNarrative2");
    private static final QName _IFMEmployeeReferenceTypeV1PositionCd_QNAME = new QName("http://eh.actimize.com", "positionCd");
    private static final QName _IFMEmployeeReferenceTypeV1TypeCd_QNAME = new QName("http://eh.actimize.com", "typeCd");
    private static final QName _IFMP2PProcessorEnrichmentTypeV1BatchFileId_QNAME = new QName("http://eh.actimize.com", "batchFileId");
    private static final QName _IFMP2PProcessorEnrichmentTypeV1PartyId_QNAME = new QName("http://eh.actimize.com", "partyId");
    private static final QName _IFMP2PProcessorEnrichmentTypeV1PayeeAccountId_QNAME = new QName("http://eh.actimize.com", "payeeAccountId");
    private static final QName _IFMP2PProcessorEnrichmentTypeV1ResponseCd_QNAME = new QName("http://eh.actimize.com", "responseCd");
    private static final QName _IFMP2PProcessorEnrichmentTypeV1ResponseReasonCd_QNAME = new QName("http://eh.actimize.com", "responseReasonCd");
    private static final QName _IFMP2PProcessorEnrichmentTypeV1TrxId_QNAME = new QName("http://eh.actimize.com", "trxId");
    private static final QName _IFMHTTPHeaderTypeV1HttpHeaderFields_QNAME = new QName("http://eh.actimize.com", "httpHeaderFields");
    private static final QName _IFMOnlineSessionTypeV4HeaderUserAgent_QNAME = new QName("http://eh.actimize.com", "headerUserAgent");
    private static final QName _IFMOnlineSessionTypeV4HttpHeader_QNAME = new QName("http://eh.actimize.com", "httpHeader");
    private static final QName _IFMOnlineSessionTypeV4IpAddress_QNAME = new QName("http://eh.actimize.com", "ipAddress");
    private static final QName _IFMOnlineSessionTypeV4LoginName_QNAME = new QName("http://eh.actimize.com", "loginName");
    private static final QName _IFMOnlineSessionTypeV4SecondFactorAuthInd_QNAME = new QName("http://eh.actimize.com", "secondFactorAuthInd");
    private static final QName _IFMOnlineSessionTypeV4StartDateTime_QNAME = new QName("http://eh.actimize.com", "startDateTime");
    private static final QName _IFMCalculatedOnlineDeviceIdentifiersTypeV1FirstSeen_QNAME = new QName("http://eh.actimize.com", "firstSeen");
    private static final QName _IFMCalculatedOnlineDeviceIdentifiersTypeV1IdConfidence_QNAME = new QName("http://eh.actimize.com", "idConfidence");
    private static final QName _IFMCalculatedOnlineDeviceIdentifiersTypeV1LastEvent_QNAME = new QName("http://eh.actimize.com", "lastEvent");
    private static final QName _IFMCalculatedOnlineDeviceIdentifiersTypeV1OnlineDeviceId_QNAME = new QName("http://eh.actimize.com", "onlineDeviceId");
    private static final QName _IFMTrxAccountDataTypeV2AccountNumber_QNAME = new QName("http://eh.actimize.com", "accountNumber");
    private static final QName _IFMTrxAccountDataTypeV2AvailableBalance_QNAME = new QName("http://eh.actimize.com", "availableBalance");
    private static final QName _IFMTrxAccountDataTypeV2BranchCountryCd_QNAME = new QName("http://eh.actimize.com", "branchCountryCd");
    private static final QName _IFMTrxAccountDataTypeV2CurrencyCd_QNAME = new QName("http://eh.actimize.com", "currencyCd");
    private static final QName _IFMRemittanceInformationTypeV2AdviceDeliveryAddress_QNAME = new QName("http://eh.actimize.com", "adviceDeliveryAddress");
    private static final QName _IFMRemittanceInformationTypeV2AdviceDeliveryMethod_QNAME = new QName("http://eh.actimize.com", "adviceDeliveryMethod");
    private static final QName _IFMRemittanceInformationTypeV2AdviceId_QNAME = new QName("http://eh.actimize.com", "adviceId");
    private static final QName _IFMRemittanceInformationTypeV2RemittanceInfo1_QNAME = new QName("http://eh.actimize.com", "remittanceInfo1");
    private static final QName _IFMRemittanceInformationTypeV2RemittanceInfo2_QNAME = new QName("http://eh.actimize.com", "remittanceInfo2");
    private static final QName _IFMRemittanceInformationTypeV2RemittanceInfo3_QNAME = new QName("http://eh.actimize.com", "remittanceInfo3");
    private static final QName _IFMRemittanceInformationTypeV2RemittanceInfo4_QNAME = new QName("http://eh.actimize.com", "remittanceInfo4");
    private static final QName _IFMRemittanceInformationTypeV2RemittanceInfo5_QNAME = new QName("http://eh.actimize.com", "remittanceInfo5");
    private static final QName _IFMOpenBankingAndTPPDataTypeV2ApiID_QNAME = new QName("http://eh.actimize.com", "apiID");
    private static final QName _IFMOpenBankingAndTPPDataTypeV2ApiInvocationPurpose_QNAME = new QName("http://eh.actimize.com", "apiInvocationPurpose");
    private static final QName _IFMOpenBankingAndTPPDataTypeV2ApiVersion_QNAME = new QName("http://eh.actimize.com", "apiVersion");
    private static final QName _IFMOpenBankingAndTPPDataTypeV2InvokingSystemName_QNAME = new QName("http://eh.actimize.com", "invokingSystemName");
    private static final QName _IFMOpenBankingAndTPPDataTypeV2ThirdPartyProviderAppID_QNAME = new QName("http://eh.actimize.com", "thirdPartyProviderAppID");
    private static final QName _IFMOpenBankingAndTPPDataTypeV2ThirdPartyProviderAppVersion_QNAME = new QName("http://eh.actimize.com", "thirdPartyProviderAppVersion");
    private static final QName _IFMOpenBankingAndTPPDataTypeV2ThirdPartyProviderEntitlementToken_QNAME = new QName("http://eh.actimize.com", "thirdPartyProviderEntitlementToken");
    private static final QName _IFMOpenBankingAndTPPDataTypeV2ThirdPartyProviderRoutingNumber_QNAME = new QName("http://eh.actimize.com", "thirdPartyProviderRoutingNumber");
    private static final QName _IFMOpenBankingAndTPPDataTypeV2ThirdPartyProviderFIROutingType_QNAME = new QName("http://eh.actimize.com", "thirdPartyProviderFIROutingType");
    private static final QName _IFMOpenBankingAndTPPDataTypeV2ThirdPartyProviderID_QNAME = new QName("http://eh.actimize.com", "thirdPartyProviderID");
    private static final QName _IFMOpenBankingAndTPPDataTypeV2ThirdPartyProviderName_QNAME = new QName("http://eh.actimize.com", "thirdPartyProviderName");
    private static final QName _IFMWebDeviceTypeV1AdaptorResponseCode_QNAME = new QName("http://eh.actimize.com", "adaptorResponseCode");
    private static final QName _IFMWebDeviceTypeV1BrowserAcceptLanguage_QNAME = new QName("http://eh.actimize.com", "browserAcceptLanguage");
    private static final QName _IFMWebDeviceTypeV1CookiesEnabled_QNAME = new QName("http://eh.actimize.com", "cookiesEnabled");
    private static final QName _IFMWebDeviceTypeV1DataCollectionResponseCd_QNAME = new QName("http://eh.actimize.com", "dataCollectionResponseCd");
    private static final QName _IFMWebDeviceTypeV1FlashDetected_QNAME = new QName("http://eh.actimize.com", "flashDetected");
    private static final QName _IFMWebDeviceTypeV1FlashEnabled_QNAME = new QName("http://eh.actimize.com", "flashEnabled");
    private static final QName _IFMWebDeviceTypeV1JavaScriptEnabled_QNAME = new QName("http://eh.actimize.com", "javaScriptEnabled");
    private static final QName _IFMWebDeviceTypeV1JavaScriptFonts_QNAME = new QName("http://eh.actimize.com", "javaScriptFonts");
    private static final QName _IFMWebDeviceTypeV1JavascriptPlugins_QNAME = new QName("http://eh.actimize.com", "javascriptPlugins");
    private static final QName _IFMWebDeviceTypeV1JavascriptOperatingSystem_QNAME = new QName("http://eh.actimize.com", "javascriptOperatingSystem");
    private static final QName _IFMCardReferenceTypeV1ActivationDate_QNAME = new QName("http://eh.actimize.com", "activationDate");
    private static final QName _IFMCardReferenceTypeV1AtmLimit_QNAME = new QName("http://eh.actimize.com", "atmLimit");
    private static final QName _IFMCardReferenceTypeV1AuthenticationCapability_QNAME = new QName("http://eh.actimize.com", "authenticationCapability");
    private static final QName _IFMCardReferenceTypeV1ChangeDate_QNAME = new QName("http://eh.actimize.com", "changeDate");
    private static final QName _IFMCardReferenceTypeV1ExpirationDate_QNAME = new QName("http://eh.actimize.com", "expirationDate");
    private static final QName _IFMCardReferenceTypeV1IccInd_QNAME = new QName("http://eh.actimize.com", "iccInd");
    private static final QName _IFMCardReferenceTypeV1IsContactChipCard_QNAME = new QName("http://eh.actimize.com", "isContactChipCard");
    private static final QName _IFMCardReferenceTypeV1IsContactlessChipCard_QNAME = new QName("http://eh.actimize.com", "isContactlessChipCard");
    private static final QName _IFMCardReferenceTypeV1IsContactlessMagSimulationCard_QNAME = new QName("http://eh.actimize.com", "isContactlessMagSimulationCard");
    private static final QName _IFMCardReferenceTypeV1IsEMVCDACard_QNAME = new QName("http://eh.actimize.com", "isEMVCDACard");
    private static final QName _IFMCardReferenceTypeV1IsEMVCard_QNAME = new QName("http://eh.actimize.com", "isEMVCard");
    private static final QName _IFMCardReferenceTypeV1IsMagStripeCard_QNAME = new QName("http://eh.actimize.com", "isMagStripeCard");
    private static final QName _IFMCardReferenceTypeV1IssuedDate_QNAME = new QName("http://eh.actimize.com", "issuedDate");
    private static final QName _IFMCardReferenceTypeV1PanCountryCd_QNAME = new QName("http://eh.actimize.com", "panCountryCd");
    private static final QName _IFMCardReferenceTypeV1PanForDisplay_QNAME = new QName("http://eh.actimize.com", "panForDisplay");
    private static final QName _IFMCardReferenceTypeV1PosLimit_QNAME = new QName("http://eh.actimize.com", "posLimit");
    private static final QName _IFMCardReferenceTypeV1Type_QNAME = new QName("http://eh.actimize.com", "type");
    private static final QName _IFMAuthenticationTypeV3AuthenticationMatchInd_QNAME = new QName("http://eh.actimize.com", "authenticationMatchInd");
    private static final QName _IFMAuthenticationTypeV3AuthenticationCode_QNAME = new QName("http://eh.actimize.com", "authenticationCode");
    private static final QName _IFMAuthenticationTypeV3AuthenticationReturnCodeDescription_QNAME = new QName("http://eh.actimize.com", "authenticationReturnCodeDescription");
    private static final QName _IFMAuthenticationTypeV3FraudsterDescription_QNAME = new QName("http://eh.actimize.com", "fraudsterDescription");
    private static final QName _IFMCardDeviceTypeV1AcquiringInstitutionId_QNAME = new QName("http://eh.actimize.com", "acquiringInstitutionId");
    private static final QName _IFMCardDeviceTypeV1Branch_QNAME = new QName("http://eh.actimize.com", "branch");
    private static final QName _IFMCardDeviceTypeV1CardAcceptorId_QNAME = new QName("http://eh.actimize.com", "cardAcceptorId");
    private static final QName _IFMCardDeviceTypeV1IsTerminalCardCaptureCapable_QNAME = new QName("http://eh.actimize.com", "isTerminalCardCaptureCapable");
    private static final QName _IFMCardDeviceTypeV1MerchantCategoryCd_QNAME = new QName("http://eh.actimize.com", "merchantCategoryCd");
    private static final QName _IFMCardDeviceTypeV1NameLocation_QNAME = new QName("http://eh.actimize.com", "nameLocation");
    private static final QName _IFMCardDeviceTypeV1NetworkId_QNAME = new QName("http://eh.actimize.com", "networkId");
    private static final QName _IFMCardDeviceTypeV1OnUsInd_QNAME = new QName("http://eh.actimize.com", "onUsInd");
    private static final QName _IFMCardDeviceTypeV1OwnerName_QNAME = new QName("http://eh.actimize.com", "ownerName");
    private static final QName _IFMCardDeviceTypeV1PanEntryCapability_QNAME = new QName("http://eh.actimize.com", "panEntryCapability");
    private static final QName _IFMCardDeviceTypeV1PanEntryModeCd_QNAME = new QName("http://eh.actimize.com", "panEntryModeCd");
    private static final QName _IFMCardDeviceTypeV1PosTerminalAttendanceCd_QNAME = new QName("http://eh.actimize.com", "posTerminalAttendanceCd");
    private static final QName _IFMCardDeviceTypeV1PosTerminalIndicatorCd_QNAME = new QName("http://eh.actimize.com", "posTerminalIndicatorCd");
    private static final QName _IFMCardDeviceTypeV1TerminalCapabilities_QNAME = new QName("http://eh.actimize.com", "terminalCapabilities");
    private static final QName _IFMCardDeviceTypeV1TerminalId_QNAME = new QName("http://eh.actimize.com", "terminalId");
    private static final QName _IFMCardDeviceTypeV1TerminalTypeCd_QNAME = new QName("http://eh.actimize.com", "terminalTypeCd");
    private static final QName _IFMCardDeviceTypeV1TransactionCategoryCd_QNAME = new QName("http://eh.actimize.com", "transactionCategoryCd");
    private static final QName _IFMAmountTypeV3RFPAmountAsEntered_QNAME = new QName("http://eh.actimize.com", "RFPAmountAsEntered");
    private static final QName _IFMAmountTypeV3RFPAmountCurrencyCd_QNAME = new QName("http://eh.actimize.com", "RFPAmountCurrencyCd");
    private static final QName _IFMAmountTypeV3RFPAmountNormalizedCurrency_QNAME = new QName("http://eh.actimize.com", "RFPAmountNormalizedCurrency");
    private static final QName _IFMAmountTypeV3AccountAmount_QNAME = new QName("http://eh.actimize.com", "accountAmount");
    private static final QName _IFMAmountTypeV3NormalizedAmount_QNAME = new QName("http://eh.actimize.com", "normalizedAmount");
    private static final QName _IFMAmountTypeV3OppAccountAmount_QNAME = new QName("http://eh.actimize.com", "oppAccountAmount");
    private static final QName _IFMAmountTypeV3OriginalAmount_QNAME = new QName("http://eh.actimize.com", "originalAmount");
    private static final QName _IFMVersionDataTypeV1TransactionActionCd_QNAME = new QName("http://eh.actimize.com", "transactionActionCd");
    private static final QName _IFMVersionDataTypeV1TransactionStatusCd_QNAME = new QName("http://eh.actimize.com", "transactionStatusCd");
    private static final QName _IFMVersionDataTypeV1TransactionVersionDescription_QNAME = new QName("http://eh.actimize.com", "transactionVersionDescription");
    private static final QName _IFMIdentificationTypeV1Method1_QNAME = new QName("http://eh.actimize.com", "method1");
    private static final QName _IFMIdentificationTypeV1Method1Detail_QNAME = new QName("http://eh.actimize.com", "method1Detail");
    private static final QName _IFMTrxReturnDataTypeV2EndorsementDate_QNAME = new QName("http://eh.actimize.com", "endorsementDate");
    private static final QName _IFMTrxReturnDataTypeV2IsReturnDepositEligible_QNAME = new QName("http://eh.actimize.com", "isReturnDepositEligible");
    private static final QName _IFMTrxReturnDataTypeV2OriginalTrxId_QNAME = new QName("http://eh.actimize.com", "originalTrxId");
    private static final QName _IFMTrxReturnDataTypeV2ReturnCount_QNAME = new QName("http://eh.actimize.com", "returnCount");
    private static final QName _IFMTrxReturnDataTypeV2ReturnReasonStandardCd_QNAME = new QName("http://eh.actimize.com", "returnReasonStandardCd");
    private static final QName _IFMTrxReturnDataTypeV2ReturnReasonCode_QNAME = new QName("http://eh.actimize.com", "returnReasonCode");
    private static final QName _IFMTrxReturnDataTypeV2ReturnReasonRemarks_QNAME = new QName("http://eh.actimize.com", "returnReasonRemarks");
    private static final QName _IFMRejectDataTypeV2DataCompletenessLevel_QNAME = new QName("http://eh.actimize.com", "dataCompletenessLevel");
    private static final QName _IFMRejectDataTypeV2RejectedNarrative_QNAME = new QName("http://eh.actimize.com", "rejectedNarrative");
    private static final QName _IFMRejectDataTypeV2RejectedDate_QNAME = new QName("http://eh.actimize.com", "rejectedDate");
    private static final QName _IFMRejectDataTypeV2RejectedTransactionInd_QNAME = new QName("http://eh.actimize.com", "rejectedTransactionInd");
    private static final QName _IFMRejectDataTypeV2RejectedTypeCd_QNAME = new QName("http://eh.actimize.com", "rejectedTypeCd");
    private static final QName _IFMP2PPayorTypeV1Alias_QNAME = new QName("http://eh.actimize.com", "alias");
    private static final QName _IFMP2PPayorTypeV1AliasType_QNAME = new QName("http://eh.actimize.com", "aliasType");
    private static final QName _IFMWirePayeeTypeV2BankToBankInfo_QNAME = new QName("http://eh.actimize.com", "bankToBankInfo");
    private static final QName _IFMWirePayeeTypeV2CreditBankInfo_QNAME = new QName("http://eh.actimize.com", "creditBankInfo");
    private static final QName _IFMWirePayeeTypeV2IntermediaryBankRoutingNumber_QNAME = new QName("http://eh.actimize.com", "intermediaryBankRoutingNumber");
    private static final QName _IFMWirePayeeTypeV2IntermediaryBankRoutingTypeCd_QNAME = new QName("http://eh.actimize.com", "intermediaryBankRoutingTypeCd");
    private static final QName _IFMWirePayeeTypeV2OriginatorToBeneficiaryInfo_QNAME = new QName("http://eh.actimize.com", "originatorToBeneficiaryInfo");
    private static final QName _IFMWirePayeeTypeV2WirePayeeAddress_QNAME = new QName("http://eh.actimize.com", "wirePayeeAddress");
    private static final QName _IFMCardTransactionTypeV1ApplicationInterchangeProfile_QNAME = new QName("http://eh.actimize.com", "applicationInterchangeProfile");
    private static final QName _IFMCardTransactionTypeV1ApplicationTransactionCounter_QNAME = new QName("http://eh.actimize.com", "applicationTransactionCounter");
    private static final QName _IFMCardTransactionTypeV1ApplicationVersionNumber_QNAME = new QName("http://eh.actimize.com", "applicationVersionNumber");
    private static final QName _IFMCardTransactionTypeV1AuthenticationMethodUsed_QNAME = new QName("http://eh.actimize.com", "authenticationMethodUsed");
    private static final QName _IFMCardTransactionTypeV1AuthorizationDecisionCd_QNAME = new QName("http://eh.actimize.com", "authorizationDecisionCd");
    private static final QName _IFMCardTransactionTypeV1AuthorizationResponseCd_QNAME = new QName("http://eh.actimize.com", "authorizationResponseCd");
    private static final QName _IFMCardTransactionTypeV1CardholderVerificationMethodList_QNAME = new QName("http://eh.actimize.com", "cardholderVerificationMethodList");
    private static final QName _IFMCardTransactionTypeV1CvmCd_QNAME = new QName("http://eh.actimize.com", "cvmCd");
    private static final QName _IFMCardTransactionTypeV1CvmConditionCd_QNAME = new QName("http://eh.actimize.com", "cvmConditionCd");
    private static final QName _IFMCardTransactionTypeV1CvmResultsCd_QNAME = new QName("http://eh.actimize.com", "cvmResultsCd");
    private static final QName _IFMCardTransactionTypeV1FeeAmountInOriginalCurrency_QNAME = new QName("http://eh.actimize.com", "feeAmountInOriginalCurrency");
    private static final QName _IFMCardTransactionTypeV1FeeAmtInNormalizedCurrency_QNAME = new QName("http://eh.actimize.com", "feeAmtInNormalizedCurrency");
    private static final QName _IFMCardTransactionTypeV1IsContactlessCardContactedTransaction_QNAME = new QName("http://eh.actimize.com", "isContactlessCardContactedTransaction");
    private static final QName _IFMCardTransactionTypeV1IsSingleUsePANTransaction_QNAME = new QName("http://eh.actimize.com", "isSingleUsePANTransaction");
    private static final QName _IFMCardTransactionTypeV1MemberId_QNAME = new QName("http://eh.actimize.com", "memberId");
    private static final QName _IFMCardTransactionTypeV1MessagePurpose_QNAME = new QName("http://eh.actimize.com", "messagePurpose");
    private static final QName _IFMCardTransactionTypeV1MessageType_QNAME = new QName("http://eh.actimize.com", "messageType");
    private static final QName _IFMCardTransactionTypeV1PinUpdateDate_QNAME = new QName("http://eh.actimize.com", "pinUpdateDate");
    private static final QName _IFMCardTransactionTypeV1ProcessingIndicatorCd_QNAME = new QName("http://eh.actimize.com", "processingIndicatorCd");
    private static final QName _IFMCardTransactionTypeV1RecurringPaymentIndicator_QNAME = new QName("http://eh.actimize.com", "recurringPaymentIndicator");
    private static final QName _IFMCardTransactionTypeV1RecurringTransactionResults_QNAME = new QName("http://eh.actimize.com", "recurringTransactionResults");
    private static final QName _IFMCardTransactionTypeV1TerminalVerificationResults_QNAME = new QName("http://eh.actimize.com", "terminalVerificationResults");
    private static final QName _IFMCardTransactionTypeV1Track1Name_QNAME = new QName("http://eh.actimize.com", "track1Name");
    private static final QName _IFMCardTransactionTypeV1Track2EquivalentData_QNAME = new QName("http://eh.actimize.com", "track2EquivalentData");
    private static final QName _IFMCardTransactionTypeV1Track12Indicator_QNAME = new QName("http://eh.actimize.com", "track1_2_Indicator");
    private static final QName _IFMCardTransactionTypeV1TransactionSequenceCounter_QNAME = new QName("http://eh.actimize.com", "transactionSequenceCounter");
    private static final QName _IFMCardTransactionTypeV1TransactionIdEMVTransactionCd_QNAME = new QName("http://eh.actimize.com", "transactionIdEMVTransactionCd");
    private static final QName _IFMCardTransactionTypeV1UnstructuredEMVData_QNAME = new QName("http://eh.actimize.com", "unstructuredEMVData");
    private static final QName _IFMCardTransactionTypeV1VerificationCd_QNAME = new QName("http://eh.actimize.com", "verificationCd");
    private static final QName _IFMCardTransactionTypeV1VerificationPresence_QNAME = new QName("http://eh.actimize.com", "verificationPresence");
    private static final QName _IFMCardTransactionTypeV1VerificationTypeCd_QNAME = new QName("http://eh.actimize.com", "verificationTypeCd");
    private static final QName _IFMDataStreamsDataTypeV1Stream1_QNAME = new QName("http://eh.actimize.com", "stream1");
    private static final QName _IFMDataStreamsDataTypeV1Stream2_QNAME = new QName("http://eh.actimize.com", "stream2");
    private static final QName _IFMDataStreamsDataTypeV1Stream3_QNAME = new QName("http://eh.actimize.com", "stream3");
    private static final QName _IFMDataStreamsDataTypeV1Stream4_QNAME = new QName("http://eh.actimize.com", "stream4");
    private static final QName _IFMDataStreamsDataTypeV1Stream5_QNAME = new QName("http://eh.actimize.com", "stream5");
    private static final QName _IFMDataStreamsDataTypeV1Stream6_QNAME = new QName("http://eh.actimize.com", "stream6");
    private static final QName _IFMDataStreamsDataTypeV1Stream7_QNAME = new QName("http://eh.actimize.com", "stream7");
    private static final QName _IFMDataStreamsDataTypeV1Stream8_QNAME = new QName("http://eh.actimize.com", "stream8");
    private static final QName _IFMDataStreamsDataTypeV1Stream9_QNAME = new QName("http://eh.actimize.com", "stream9");
    private static final QName _IFMCustomDataTypeV2Cb1_QNAME = new QName("http://eh.actimize.com", "cb1");
    private static final QName _IFMCustomDataTypeV2Cb10_QNAME = new QName("http://eh.actimize.com", "cb10");
    private static final QName _IFMCustomDataTypeV2Cb11_QNAME = new QName("http://eh.actimize.com", "cb11");
    private static final QName _IFMCustomDataTypeV2Cb12_QNAME = new QName("http://eh.actimize.com", "cb12");
    private static final QName _IFMCustomDataTypeV2Cb13_QNAME = new QName("http://eh.actimize.com", "cb13");
    private static final QName _IFMTrxEmployeeDataTypeV1POBox_QNAME = new QName("http://eh.actimize.com", "POBox");
    private static final QName _IFMTrxEmployeeDataTypeV1AddressLine1_QNAME = new QName("http://eh.actimize.com", "addressLine1");
    private static final QName _IFMTrxEmployeeDataTypeV1AddressLine2_QNAME = new QName("http://eh.actimize.com", "addressLine2");
    private static final QName _IFMTrxEmployeeDataTypeV1AddressLine3_QNAME = new QName("http://eh.actimize.com", "addressLine3");
    private static final QName _IFMTrxEmployeeDataTypeV1BranchKey_QNAME = new QName("http://eh.actimize.com", "branchKey");
    private static final QName _IFMTrxEmployeeDataTypeV1City_QNAME = new QName("http://eh.actimize.com", "city");
    private static final QName _IFMTrxEmployeeDataTypeV1ClassificationCode_QNAME = new QName("http://eh.actimize.com", "classificationCode");
    private static final QName _IFMTrxEmployeeDataTypeV1ClassificationName_QNAME = new QName("http://eh.actimize.com", "classificationName");
    private static final QName _IFMTrxEmployeeDataTypeV1CountryCd_QNAME = new QName("http://eh.actimize.com", "countryCd");
    private static final QName _IFMTrxEmployeeDataTypeV1DepartmentCode_QNAME = new QName("http://eh.actimize.com", "departmentCode");
    private static final QName _IFMTrxEmployeeDataTypeV1DepartmentName_QNAME = new QName("http://eh.actimize.com", "departmentName");
    private static final QName _IFMTrxEmployeeDataTypeV1Email_QNAME = new QName("http://eh.actimize.com", "email");
    private static final QName _IFMTrxEmployeeDataTypeV1FirstName_QNAME = new QName("http://eh.actimize.com", "firstName");
    private static final QName _IFMTrxEmployeeDataTypeV1HireDate_QNAME = new QName("http://eh.actimize.com", "hireDate");
    private static final QName _IFMTrxEmployeeDataTypeV1MaidenName_QNAME = new QName("http://eh.actimize.com", "maidenName");
    private static final QName _IFMTrxEmployeeDataTypeV1ManagerId_QNAME = new QName("http://eh.actimize.com", "managerId");
    private static final QName _IFMTrxEmployeeDataTypeV1MiddleName_QNAME = new QName("http://eh.actimize.com", "middleName");
    private static final QName _IFMTrxEmployeeDataTypeV1MobilePhone_QNAME = new QName("http://eh.actimize.com", "mobilePhone");
    private static final QName _IFMTrxEmployeeDataTypeV1PartyKey_QNAME = new QName("http://eh.actimize.com", "partyKey");
    private static final QName _IFMTrxEmployeeDataTypeV1Phone1_QNAME = new QName("http://eh.actimize.com", "phone1");
    private static final QName _IFMTrxEmployeeDataTypeV1Phone2_QNAME = new QName("http://eh.actimize.com", "phone2");
    private static final QName _IFMTrxEmployeeDataTypeV1Phone3_QNAME = new QName("http://eh.actimize.com", "phone3");
    private static final QName _IFMTrxEmployeeDataTypeV1PositionStartDate_QNAME = new QName("http://eh.actimize.com", "positionStartDate");
    private static final QName _IFMTrxEmployeeDataTypeV1SecondaryManagerId_QNAME = new QName("http://eh.actimize.com", "secondaryManagerId");
    private static final QName _IFMTrxEmployeeDataTypeV1State_QNAME = new QName("http://eh.actimize.com", "state");
    private static final QName _IFMTrxEmployeeDataTypeV1StatusCode_QNAME = new QName("http://eh.actimize.com", "statusCode");
    private static final QName _IFMTrxEmployeeDataTypeV1StatusDescription_QNAME = new QName("http://eh.actimize.com", "statusDescription");
    private static final QName _IFMTrxEmployeeDataTypeV1Title_QNAME = new QName("http://eh.actimize.com", "title");
    private static final QName _IFMTrxEmployeeDataTypeV1UserName_QNAME = new QName("http://eh.actimize.com", "userName");
    private static final QName _IFMTrxEmployeeDataTypeV1ZipPostCode_QNAME = new QName("http://eh.actimize.com", "zipPostCode");
    private static final QName _IFMBaseTransactionATypeV5ActimizeInputFileName_QNAME = new QName("http://eh.actimize.com", "actimizeInputFileName");
    private static final QName _IFMBaseTransactionATypeV5ActionInitiatorCd_QNAME = new QName("http://eh.actimize.com", "actionInitiatorCd");
    private static final QName _IFMBaseTransactionATypeV5CardKey_QNAME = new QName("http://eh.actimize.com", "cardKey");
    private static final QName _IFMBaseTransactionATypeV5Channel_QNAME = new QName("http://eh.actimize.com", "channel");
    private static final QName _IFMBaseTransactionATypeV5DataSetId_QNAME = new QName("http://eh.actimize.com", "dataSetId");
    private static final QName _IFMBaseTransactionATypeV5EmployeeKey_QNAME = new QName("http://eh.actimize.com", "employeeKey");
    private static final QName _IFMBaseTransactionATypeV5ExecutingTerminalId_QNAME = new QName("http://eh.actimize.com", "executingTerminalId");
    private static final QName _IFMBaseTransactionATypeV5ExecutingUserId_QNAME = new QName("http://eh.actimize.com", "executingUserId");
    private static final QName _IFMBaseTransactionATypeV5IsOpenBankingGatewayTransaction_QNAME = new QName("http://eh.actimize.com", "isOpenBankingGatewayTransaction");
    private static final QName _IFMBaseTransactionATypeV5MessageCreationDateTime_QNAME = new QName("http://eh.actimize.com", "messageCreationDateTime");
    private static final QName _IFMBaseTransactionATypeV5ProductBrand_QNAME = new QName("http://eh.actimize.com", "productBrand");
    private static final QName _IFMBaseTransactionATypeV5ResendDueToFailureInd_QNAME = new QName("http://eh.actimize.com", "resendDueToFailureInd");
    private static final QName _IFMBaseTransactionATypeV5SessionKey_QNAME = new QName("http://eh.actimize.com", "sessionKey");
    private static final QName _IFMBaseTransactionATypeV5SourceCd_QNAME = new QName("http://eh.actimize.com", "sourceCd");
    private static final QName _IFMBaseTransactionATypeV5TenantId_QNAME = new QName("http://eh.actimize.com", "tenantId");
    private static final QName _IFMBaseTransactionATypeV5TransactionDateTime_QNAME = new QName("http://eh.actimize.com", "transactionDateTime");
    private static final QName _IFMBaseTransactionATypeV5TransactionNormalizedDateTime_QNAME = new QName("http://eh.actimize.com", "transactionNormalizedDateTime");
    private static final QName _IFMBaseTransactionATypeV5TransactionReference_QNAME = new QName("http://eh.actimize.com", "transactionReference");
    private static final QName _IFMBaseTransactionATypeV5TransactionSendingSystemCd_QNAME = new QName("http://eh.actimize.com", "transactionSendingSystemCd");
    private static final QName _IFMBaseTransactionATypeV5TransferApprovingUserId_QNAME = new QName("http://eh.actimize.com", "transferApprovingUserId");
    private static final QName _IFMBaseTransactionATypeV5UserId_QNAME = new QName("http://eh.actimize.com", "userId");
    private static final QName _IFMDepositMetadataV2CreditItemCount_QNAME = new QName("http://eh.actimize.com", "creditItemCount");
    private static final QName _IFMDepositMetadataV2NetNormalizedAmount_QNAME = new QName("http://eh.actimize.com", "netNormalizedAmount");
    private static final QName _IFMDepositMetadataV2TotalCreditsCashNormalizedAmount_QNAME = new QName("http://eh.actimize.com", "totalCreditsCashNormalizedAmount");
    private static final QName _IFMDepositMetadataV2TotalCreditItemNormalizedAmount_QNAME = new QName("http://eh.actimize.com", "totalCreditItemNormalizedAmount");
    private static final QName _IFMDepositMetadataV2TotalDebitCashNormalizedAmount_QNAME = new QName("http://eh.actimize.com", "totalDebitCashNormalizedAmount");
    private static final QName _IFMTransferTransactionTypeV4ClearingSystemReference_QNAME = new QName("http://eh.actimize.com", "clearingSystemReference");
    private static final QName _IFMTransferTransactionTypeV4CreatedFromTemplateInd_QNAME = new QName("http://eh.actimize.com", "createdFromTemplateInd");
    private static final QName _IFMTransferTransactionTypeV4EmailNotificationInd_QNAME = new QName("http://eh.actimize.com", "emailNotificationInd");
    private static final QName _IFMTransferTransactionTypeV4ExecutionDate_QNAME = new QName("http://eh.actimize.com", "executionDate");
    private static final QName _IFMTransferTransactionTypeV4IsAddEditPayee_QNAME = new QName("http://eh.actimize.com", "isAddEditPayee");
    private static final QName _IFMTransferTransactionTypeV4IsAddEditPayor_QNAME = new QName("http://eh.actimize.com", "isAddEditPayor");
    private static final QName _IFMTransferTransactionTypeV4IsEbill_QNAME = new QName("http://eh.actimize.com", "isEbill");
    private static final QName _IFMTransferTransactionTypeV4IsLastTransactionInBatch_QNAME = new QName("http://eh.actimize.com", "isLastTransactionInBatch");
    private static final QName _IFMTransferTransactionTypeV4IsStandingOrder_QNAME = new QName("http://eh.actimize.com", "isStandingOrder");
    private static final QName _IFMTransferTransactionTypeV4NumberOfApprovalsRequired_QNAME = new QName("http://eh.actimize.com", "numberOfApprovalsRequired");
    private static final QName _IFMTransferTransactionTypeV4OriginatorIdentifierForPayee_QNAME = new QName("http://eh.actimize.com", "originatorIdentifierForPayee");
    private static final QName _IFMTransferTransactionTypeV4OriginatorIdentifierForPayor_QNAME = new QName("http://eh.actimize.com", "originatorIdentifierForPayor");
    private static final QName _IFMTransferTransactionTypeV4PayeeCreateUpdateDate_QNAME = new QName("http://eh.actimize.com", "payeeCreateUpdateDate");
    private static final QName _IFMTransferTransactionTypeV4PaymentSpeedCd_QNAME = new QName("http://eh.actimize.com", "paymentSpeedCd");
    private static final QName _IFMBaseTransactionBTypeV2AccountKey_QNAME = new QName("http://eh.actimize.com", "accountKey");
    private static final QName _IFMBaseTransactionBTypeV2OverrideTypeCd_QNAME = new QName("http://eh.actimize.com", "overrideTypeCd");
    private static final QName _IFMBaseTransactionBTypeV2SecondaryTransactionType_QNAME = new QName("http://eh.actimize.com", "secondaryTransactionType");
    private static final QName _IFMBaseTransactionBTypeV2ThirdPartyProviderCustomerName_QNAME = new QName("http://eh.actimize.com", "thirdPartyProviderCustomerName");
    private static final QName _IFMMonetaryTransactionBTypeV5AddendaRecordCount_QNAME = new QName("http://eh.actimize.com", "addendaRecordCount");
    private static final QName _IFMMonetaryTransactionBTypeV5FundsDirectionCd_QNAME = new QName("http://eh.actimize.com", "fundsDirectionCd");
    private static final QName _IFMMonetaryTransactionBTypeV5InstrumentDate_QNAME = new QName("http://eh.actimize.com", "instrumentDate");
    private static final QName _IFMMonetaryTransactionBTypeV5InstrumentNumber_QNAME = new QName("http://eh.actimize.com", "instrumentNumber");
    private static final QName _IFMMonetaryTransactionBTypeV5InstrumentTypeCd_QNAME = new QName("http://eh.actimize.com", "instrumentTypeCd");
    private static final QName _IFMMonetaryTransactionBTypeV5IsRedeposit_QNAME = new QName("http://eh.actimize.com", "isRedeposit");
    private static final QName _IFMMonetaryTransactionBTypeV5IsTruncated_QNAME = new QName("http://eh.actimize.com", "isTruncated");
    private static final QName _IFMMonetaryTransactionBTypeV5IsTxnOnUs_QNAME = new QName("http://eh.actimize.com", "isTxnOnUs");
    private static final QName _IFMMonetaryTransactionBTypeV5Memo_QNAME = new QName("http://eh.actimize.com", "memo");
    private static final QName _IFMMonetaryTransactionBTypeV5OppAccountKey_QNAME = new QName("http://eh.actimize.com", "oppAccountKey");
    private static final QName _IFMMonetaryTransactionBTypeV5OppPartyKey_QNAME = new QName("http://eh.actimize.com", "oppPartyKey");
    private static final QName _IFMMonetaryTransactionBTypeV5PayeeAccountKey_QNAME = new QName("http://eh.actimize.com", "payeeAccountKey");
    private static final QName _IFMMonetaryTransactionBTypeV5PayeeAliasKey_QNAME = new QName("http://eh.actimize.com", "payeeAliasKey");
    private static final QName _IFMMonetaryTransactionBTypeV5PayeeDataAccountNumber_QNAME = new QName("http://eh.actimize.com", "payeeDataAccountNumber");
    private static final QName _IFMMonetaryTransactionBTypeV5PayeePartyKey_QNAME = new QName("http://eh.actimize.com", "payeePartyKey");
    private static final QName _IFMMonetaryTransactionBTypeV5TransactionId_QNAME = new QName("http://eh.actimize.com", "transactionId");
    private static final QName _IFMManagedPayeeTypeV1BusinessCategory_QNAME = new QName("http://eh.actimize.com", "businessCategory");
    private static final QName _IFMManagedPayeeTypeV1IsManaged_QNAME = new QName("http://eh.actimize.com", "isManaged");
    private static final QName _IFMManagedPayeeTypeV1ReferenceNumber_QNAME = new QName("http://eh.actimize.com", "referenceNumber");
    private static final QName _IFMTrxCashletterMetadataTypeV1CashletterBankOfFirstDepositItemSequenceNumber_QNAME = new QName("http://eh.actimize.com", "cashletterBankOfFirstDepositItemSequenceNumber");
    private static final QName _IFMTrxCashletterMetadataTypeV1CashletterBundleID_QNAME = new QName("http://eh.actimize.com", "cashletterBundleID");
    private static final QName _IFMTrxCashletterMetadataTypeV1CashletterCreationDateTime_QNAME = new QName("http://eh.actimize.com", "cashletterCreationDateTime");
    private static final QName _IFMTrxCashletterMetadataTypeV1CashletterECEInstitutionItemSequenceNumber_QNAME = new QName("http://eh.actimize.com", "cashletterECEInstitutionItemSequenceNumber");
    private static final QName _IFMTrxCashletterMetadataTypeV1CashletterECEInstitutionRoutingNumber_QNAME = new QName("http://eh.actimize.com", "cashletterECEInstitutionRoutingNumber");
    private static final QName _IFMTrxCashletterMetadataTypeV1CashletterID_QNAME = new QName("http://eh.actimize.com", "cashletterID");
    private static final QName _IFMTrxCashletterMetadataTypeV1CashletterMicroCreator_QNAME = new QName("http://eh.actimize.com", "cashletterMicroCreator");
    private static final QName _IFMTrxCashletterMetadataTypeV1CashletterMicroIndicatorCode_QNAME = new QName("http://eh.actimize.com", "cashletterMicroIndicatorCode");
    private static final QName _IFMTrxCashletterMetadataTypeV1CashletterMicroValidationIndicatorCode_QNAME = new QName("http://eh.actimize.com", "cashletterMicroValidationIndicatorCode");
    private static final QName _IFMOnlineDeviceIdentifiersTypeV1LookupCount_QNAME = new QName("http://eh.actimize.com", "lookupCount");
    private static final QName _IFMOnlineDeviceIdentifiersTypeV1ReportCount_QNAME = new QName("http://eh.actimize.com", "reportCount");
    private static final QName _IFMTxMICRDataTypeV2AccountNumberCheckDigit_QNAME = new QName("http://eh.actimize.com", "accountNumberCheckDigit");
    private static final QName _IFMTxMICRDataTypeV2InstrumentAmount_QNAME = new QName("http://eh.actimize.com", "instrumentAmount");
    private static final QName _IFMTxMICRDataTypeV2MicrAuxiliaryOnUs_QNAME = new QName("http://eh.actimize.com", "micrAuxiliaryOnUs");
    private static final QName _IFMTxMICRDataTypeV2MicrExternalProcessingCode_QNAME = new QName("http://eh.actimize.com", "micrExternalProcessingCode");
    private static final QName _IFMTxMICRDataTypeV2RoutingNumberCheckDigit_QNAME = new QName("http://eh.actimize.com", "routingNumberCheckDigit");
    private static final QName _IFMContactDetailsTypeV1AddressData1_QNAME = new QName("http://eh.actimize.com", "addressData1");
    private static final QName _IFMContactDetailsTypeV1AddressData2_QNAME = new QName("http://eh.actimize.com", "addressData2");
    private static final QName _IFMContactDetailsTypeV1AddressData3_QNAME = new QName("http://eh.actimize.com", "addressData3");
    private static final QName _IFMContactDetailsTypeV1Email1_QNAME = new QName("http://eh.actimize.com", "email1");
    private static final QName _IFMContactDetailsTypeV1Email2_QNAME = new QName("http://eh.actimize.com", "email2");
    private static final QName _IFMContactDetailsTypeV1Email3_QNAME = new QName("http://eh.actimize.com", "email3");
    private static final QName _IFMEnrollmentTransactionTypeV1AuthenticationMethod1_QNAME = new QName("http://eh.actimize.com", "authenticationMethod1");
    private static final QName _IFMEnrollmentTransactionTypeV1AuthenticationMethod1Detail1_QNAME = new QName("http://eh.actimize.com", "authenticationMethod1Detail1");
    private static final QName _IFMEnrollmentTransactionTypeV1AuthenticationMethod1Detail2_QNAME = new QName("http://eh.actimize.com", "authenticationMethod1Detail2");
    private static final QName _IFMEnrollmentTransactionTypeV1AuthenticationMethod1Detail3_QNAME = new QName("http://eh.actimize.com", "authenticationMethod1Detail3");
    private static final QName _IFMEnrollmentTransactionTypeV1AuthenticationMethod2_QNAME = new QName("http://eh.actimize.com", "authenticationMethod2");
    private static final QName _IFMEnrollmentTransactionTypeV1AuthenticationMethod2Detail1_QNAME = new QName("http://eh.actimize.com", "authenticationMethod2Detail1");
    private static final QName _IFMEnrollmentTransactionTypeV1AuthenticationMethod2Detail2_QNAME = new QName("http://eh.actimize.com", "authenticationMethod2Detail2");
    private static final QName _IFMEnrollmentTransactionTypeV1AuthenticationMethod2Detail3_QNAME = new QName("http://eh.actimize.com", "authenticationMethod2Detail3");
    private static final QName _IFMEnrollmentTransactionTypeV1ContactDetails_QNAME = new QName("http://eh.actimize.com", "contactDetails");
    private static final QName _IFMEnrollmentTransactionTypeV1Identification1_QNAME = new QName("http://eh.actimize.com", "identification1");
    private static final QName _IFMEnrollmentTransactionTypeV1Identification1Detail1_QNAME = new QName("http://eh.actimize.com", "identification1Detail1");
    private static final QName _IFMEnrollmentTransactionTypeV1Identification1Detail2_QNAME = new QName("http://eh.actimize.com", "identification1Detail2");
    private static final QName _IFMEnrollmentTransactionTypeV1Identification1Detail3_QNAME = new QName("http://eh.actimize.com", "identification1Detail3");
    private static final QName _IFMEnrollmentTransactionTypeV1Identification2_QNAME = new QName("http://eh.actimize.com", "identification2");
    private static final QName _IFMEnrollmentTransactionTypeV1Identification2Detail1_QNAME = new QName("http://eh.actimize.com", "identification2Detail1");
    private static final QName _IFMEnrollmentTransactionTypeV1Identification2Detail2_QNAME = new QName("http://eh.actimize.com", "identification2Detail2");
    private static final QName _IFMEnrollmentTransactionTypeV1Identification2Detail3_QNAME = new QName("http://eh.actimize.com", "identification2Detail3");
    private static final QName _IFMEnrollmentTransactionTypeV1ServiceDate_QNAME = new QName("http://eh.actimize.com", "serviceDate");
    private static final QName _IFMP2PPayeeTypeV1AliasStatus_QNAME = new QName("http://eh.actimize.com", "aliasStatus");
    private static final QName _IFMPOSTransactionTypeV1AvsResponseCd_QNAME = new QName("http://eh.actimize.com", "avsResponseCd");
    private static final QName _IFMPOSTransactionTypeV1CardPresenceInd_QNAME = new QName("http://eh.actimize.com", "cardPresenceInd");
    private static final QName _IFMPOSTransactionTypeV1CardholderPresenceIndicatorCd_QNAME = new QName("http://eh.actimize.com", "cardholderPresenceIndicatorCd");
    private static final QName _IFMPOSTransactionTypeV1CashbackAmountAsEntered_QNAME = new QName("http://eh.actimize.com", "cashbackAmountAsEntered");
    private static final QName _IFMPOSTransactionTypeV1CashbackAmountNormalizedCurrency_QNAME = new QName("http://eh.actimize.com", "cashbackAmountNormalizedCurrency");
    private static final QName _IFMPOSTransactionTypeV1CashbackInd_QNAME = new QName("http://eh.actimize.com", "cashbackInd");
    private static final QName _IFMPOSTransactionTypeV1ContactlessInd_QNAME = new QName("http://eh.actimize.com", "contactlessInd");
    private static final QName _IFMPOSTransactionTypeV1ElectronicCommerceFlag_QNAME = new QName("http://eh.actimize.com", "electronicCommerceFlag");
    private static final QName _IFMPOSTransactionTypeV1Secure3DResponseCd_QNAME = new QName("http://eh.actimize.com", "secure3DResponseCd");
    private static final QName _IFMBaseTransactionTypeV3InterbankSettlementDate_QNAME = new QName("http://eh.actimize.com", "interbankSettlementDate");
    private static final QName _IFMBaseTransactionTypeV3TransactionOriginationSystemCd_QNAME = new QName("http://eh.actimize.com", "transactionOriginationSystemCd");
    private static final QName _IFMBaseTransactionTypeV3TransactionType_QNAME = new QName("http://eh.actimize.com", "transactionType");
    private static final QName _IFMPhoneSessionTypeV2AuthenticationChannel_QNAME = new QName("http://eh.actimize.com", "authenticationChannel");
    private static final QName _IFMPhoneSessionTypeV2AuthenticationMethod_QNAME = new QName("http://eh.actimize.com", "authenticationMethod");
    private static final QName _IFMPhoneSessionTypeV2CallSegmentCnt_QNAME = new QName("http://eh.actimize.com", "callSegmentCnt");
    private static final QName _IFMPhoneSessionTypeV2CallSegmentId_QNAME = new QName("http://eh.actimize.com", "callSegmentId");
    private static final QName _IFMPhoneSessionTypeV2CallSegmentStartTime_QNAME = new QName("http://eh.actimize.com", "callSegmentStartTime");
    private static final QName _IFMPhoneSessionTypeV2CallSegmentEndTime_QNAME = new QName("http://eh.actimize.com", "callSegmentEndTime");
    private static final QName _IFMPhoneSessionTypeV2DeviceSourceNumber_QNAME = new QName("http://eh.actimize.com", "deviceSourceNumber");
    private static final QName _IFMPhoneSessionTypeV2Duration_QNAME = new QName("http://eh.actimize.com", "duration");
    private static final QName _IFMPhoneSessionTypeV2IsInitiatedByCustomer_QNAME = new QName("http://eh.actimize.com", "isInitiatedByCustomer");
    private static final QName _IFMPhoneSessionTypeV2SessionDateTime_QNAME = new QName("http://eh.actimize.com", "sessionDateTime");
    private static final QName _IFMRequestAndResponseDataTypeV1RFPRejectReasonCd_QNAME = new QName("http://eh.actimize.com", "RFPRejectReasonCd");
    private static final QName _IFMRequestAndResponseDataTypeV1CorrectedEndToEndIdentification_QNAME = new QName("http://eh.actimize.com", "correctedEndToEndIdentification");
    private static final QName _IFMRequestAndResponseDataTypeV1EndToEndIdentification_QNAME = new QName("http://eh.actimize.com", "endToEndIdentification");
    private static final QName _IFMRequestAndResponseDataTypeV1MonetaryTransactionId_QNAME = new QName("http://eh.actimize.com", "monetaryTransactionId");
    private static final QName _IFMRequestAndResponseDataTypeV1PayByDate_QNAME = new QName("http://eh.actimize.com", "payByDate");
    private static final QName _IFMRequestAndResponseDataTypeV1PaymentNetworkMessageType_QNAME = new QName("http://eh.actimize.com", "paymentNetworkMessageType");
    private static final QName _IFMRequestAndResponseDataTypeV1PaymentRequestId_QNAME = new QName("http://eh.actimize.com", "paymentRequestId");
    private static final QName _IFMRequestAndResponseDataTypeV1RefundRequested_QNAME = new QName("http://eh.actimize.com", "refundRequested");
    private static final QName _IFMRequestAndResponseDataTypeV1RefundedMonetaryTransactionDate_QNAME = new QName("http://eh.actimize.com", "refundedMonetaryTransactionDate");
    private static final QName _IFMRequestAndResponseDataTypeV1RefundedMonetaryTransactionId_QNAME = new QName("http://eh.actimize.com", "refundedMonetaryTransactionId");
    private static final QName _IFMRequestAndResponseDataTypeV1RelatedMessageCreationDateTime_QNAME = new QName("http://eh.actimize.com", "relatedMessageCreationDateTime");
    private static final QName _IFMRequestAndResponseDataTypeV1RelatedMessageId_QNAME = new QName("http://eh.actimize.com", "relatedMessageId");
    private static final QName _IFMRequestAndResponseDataTypeV1RequestForInformationId_QNAME = new QName("http://eh.actimize.com", "requestForInformationId");
    private static final QName _IFMRequestAndResponseDataTypeV1RequestForInformationReasonCd_QNAME = new QName("http://eh.actimize.com", "requestForInformationReasonCd");
    private static final QName _IFMRequestAndResponseDataTypeV1ResponseInformationNotAvailableInd_QNAME = new QName("http://eh.actimize.com", "responseInformationNotAvailableInd");
    private static final QName _IFMRequestAndResponseDataTypeV1ResponseToRequestCd_QNAME = new QName("http://eh.actimize.com", "responseToRequestCd");
    private static final QName _IFMReferenceUpdateDatesTypeV1AddressUpdateDate_QNAME = new QName("http://eh.actimize.com", "addressUpdateDate");
    private static final QName _IFMReferenceUpdateDatesTypeV1EmailUpdateDate_QNAME = new QName("http://eh.actimize.com", "emailUpdateDate");
    private static final QName _IFMReferenceUpdateDatesTypeV1MobilePhoneUpdateDate_QNAME = new QName("http://eh.actimize.com", "mobilePhoneUpdateDate");
    private static final QName _IFMReferenceUpdateDatesTypeV1Phone1UpdateDate_QNAME = new QName("http://eh.actimize.com", "phone1UpdateDate");
    private static final QName _IFMReferenceUpdateDatesTypeV1Phone2UpdateDate_QNAME = new QName("http://eh.actimize.com", "phone2UpdateDate");
    private static final QName _IFMReferenceUpdateDatesTypeV1Phone3UpdateDate_QNAME = new QName("http://eh.actimize.com", "phone3UpdateDate");
    private static final QName _IFMAddressTypeV2Country_QNAME = new QName("http://eh.actimize.com", "country");
    private static final QName _IFMAddressTypeV2ZipPostcode_QNAME = new QName("http://eh.actimize.com", "zipPostcode");
    private static final QName _IFMUserReferenceTypeV1BirthDate_QNAME = new QName("http://eh.actimize.com", "birthDate");
    private static final QName _TFWSEvaluateGenericV2GenericTypeAccountReference_QNAME = new QName("http://eh.actimize.com", "accountReference");
    private static final QName _TFWSEvaluateGenericV2GenericTypeAmount_QNAME = new QName("http://eh.actimize.com", "amount");
    private static final QName _TFWSEvaluateGenericV2GenericTypeBaseTransaction_QNAME = new QName("http://eh.actimize.com", "baseTransaction");
    private static final QName _TFWSEvaluateGenericV2GenericTypeBulkPaymentMetadata_QNAME = new QName("http://eh.actimize.com", "bulkPaymentMetadata");
    private static final QName _TFWSEvaluateGenericV2GenericTypeCalculatedOnlineDeviceIdentifiers_QNAME = new QName("http://eh.actimize.com", "calculatedOnlineDeviceIdentifiers");
    private static final QName _TFWSEvaluateGenericV2GenericTypeCardDevice_QNAME = new QName("http://eh.actimize.com", "cardDevice");
    private static final QName _TFWSEvaluateGenericV2GenericTypeCardReference_QNAME = new QName("http://eh.actimize.com", "cardReference");
    private static final QName _TFWSEvaluateGenericV2GenericTypeCardTransaction_QNAME = new QName("http://eh.actimize.com", "cardTransaction");
    private static final QName _TFWSEvaluateGenericV2GenericTypeCustomData_QNAME = new QName("http://eh.actimize.com", "customData");
    private static final QName _TFWSEvaluateGenericV2GenericTypeEnrollmentTransaction_QNAME = new QName("http://eh.actimize.com", "enrollmentTransaction");
    private static final QName _TFWSEvaluateGenericV2GenericTypeExternalBranchReference_QNAME = new QName("http://eh.actimize.com", "externalBranchReference");
    private static final QName _TFWSEvaluateGenericV2GenericTypeExternalSystemScoreData_QNAME = new QName("http://eh.actimize.com", "externalSystemScoreData");
    private static final QName _TFWSEvaluateGenericV2GenericTypeHoldingBranchReference_QNAME = new QName("http://eh.actimize.com", "holdingBranchReference");
    private static final QName _TFWSEvaluateGenericV2GenericTypeIdentification_QNAME = new QName("http://eh.actimize.com", "identification");
    private static final QName _TFWSEvaluateGenericV2GenericTypeManagedPayee_QNAME = new QName("http://eh.actimize.com", "managedPayee");
    private static final QName _TFWSEvaluateGenericV2GenericTypeMerchantTransaction_QNAME = new QName("http://eh.actimize.com", "merchantTransaction");
    private static final QName _TFWSEvaluateGenericV2GenericTypeOnlineSession_QNAME = new QName("http://eh.actimize.com", "onlineSession");
    private static final QName _TFWSEvaluateGenericV2GenericTypePartyReference_QNAME = new QName("http://eh.actimize.com", "partyReference");
    private static final QName _TFWSEvaluateGenericV2GenericTypeRejectData_QNAME = new QName("http://eh.actimize.com", "rejectData");
    private static final QName _TFWSEvaluateGenericV2GenericTypeRemittanceInformation_QNAME = new QName("http://eh.actimize.com", "remittanceInformation");
    private static final QName _TFWSEvaluateGenericV2GenericTypeRequestForInformation_QNAME = new QName("http://eh.actimize.com", "requestForInformation");
    private static final QName _TFWSEvaluateGenericV2GenericTypeServicesTransaction_QNAME = new QName("http://eh.actimize.com", "servicesTransaction");
    private static final QName _TFWSEvaluateGenericV2GenericTypeTrxPartyData_QNAME = new QName("http://eh.actimize.com", "trxPartyData");
    private static final QName _TFWSEvaluateGenericV2GenericTypeUserDefined_QNAME = new QName("http://eh.actimize.com", "userDefined");
    private static final QName _TFWSEvaluateGenericV2GenericTypeUserReference_QNAME = new QName("http://eh.actimize.com", "userReference");
    private static final QName _TFWSEvaluateGenericV2GenericTypeVersionData_QNAME = new QName("http://eh.actimize.com", "versionData");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.fraud.client
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link TFWSEvaluateGenericV2GenericType }
     * 
     * @return
     *     the new instance of {@link TFWSEvaluateGenericV2GenericType }
     */
    public TFWSEvaluateGenericV2GenericType createTFWSEvaluateGenericV2GenericType() {
        return new TFWSEvaluateGenericV2GenericType();
    }

    /**
     * Create an instance of {@link IFMUserReferenceTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMUserReferenceTypeV1 }
     */
    public IFMUserReferenceTypeV1 createIFMUserReferenceTypeV1() {
        return new IFMUserReferenceTypeV1();
    }

    /**
     * Create an instance of {@link IFMAddressTypeV2 }
     * 
     * @return
     *     the new instance of {@link IFMAddressTypeV2 }
     */
    public IFMAddressTypeV2 createIFMAddressTypeV2() {
        return new IFMAddressTypeV2();
    }

    /**
     * Create an instance of {@link IFMReferenceUpdateDatesTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMReferenceUpdateDatesTypeV1 }
     */
    public IFMReferenceUpdateDatesTypeV1 createIFMReferenceUpdateDatesTypeV1() {
        return new IFMReferenceUpdateDatesTypeV1();
    }

    /**
     * Create an instance of {@link IFMContactReferenceTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMContactReferenceTypeV1 }
     */
    public IFMContactReferenceTypeV1 createIFMContactReferenceTypeV1() {
        return new IFMContactReferenceTypeV1();
    }

    /**
     * Create an instance of {@link IFMRequestAndResponseDataTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMRequestAndResponseDataTypeV1 }
     */
    public IFMRequestAndResponseDataTypeV1 createIFMRequestAndResponseDataTypeV1() {
        return new IFMRequestAndResponseDataTypeV1();
    }

    /**
     * Create an instance of {@link IFMPhoneSessionTypeV2 }
     * 
     * @return
     *     the new instance of {@link IFMPhoneSessionTypeV2 }
     */
    public IFMPhoneSessionTypeV2 createIFMPhoneSessionTypeV2() {
        return new IFMPhoneSessionTypeV2();
    }

    /**
     * Create an instance of {@link IFMBaseTransactionTypeV3 }
     * 
     * @return
     *     the new instance of {@link IFMBaseTransactionTypeV3 }
     */
    public IFMBaseTransactionTypeV3 createIFMBaseTransactionTypeV3() {
        return new IFMBaseTransactionTypeV3();
    }

    /**
     * Create an instance of {@link IFMPOSTransactionTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMPOSTransactionTypeV1 }
     */
    public IFMPOSTransactionTypeV1 createIFMPOSTransactionTypeV1() {
        return new IFMPOSTransactionTypeV1();
    }

    /**
     * Create an instance of {@link IFMP2PPayeeTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMP2PPayeeTypeV1 }
     */
    public IFMP2PPayeeTypeV1 createIFMP2PPayeeTypeV1() {
        return new IFMP2PPayeeTypeV1();
    }

    /**
     * Create an instance of {@link IFMEnrollmentTransactionTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMEnrollmentTransactionTypeV1 }
     */
    public IFMEnrollmentTransactionTypeV1 createIFMEnrollmentTransactionTypeV1() {
        return new IFMEnrollmentTransactionTypeV1();
    }

    /**
     * Create an instance of {@link IFMContactDetailsTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMContactDetailsTypeV1 }
     */
    public IFMContactDetailsTypeV1 createIFMContactDetailsTypeV1() {
        return new IFMContactDetailsTypeV1();
    }

    /**
     * Create an instance of {@link IFMBranchReferenceTypeV3 }
     * 
     * @return
     *     the new instance of {@link IFMBranchReferenceTypeV3 }
     */
    public IFMBranchReferenceTypeV3 createIFMBranchReferenceTypeV3() {
        return new IFMBranchReferenceTypeV3();
    }

    /**
     * Create an instance of {@link IFMTxMICRDataTypeV2 }
     * 
     * @return
     *     the new instance of {@link IFMTxMICRDataTypeV2 }
     */
    public IFMTxMICRDataTypeV2 createIFMTxMICRDataTypeV2() {
        return new IFMTxMICRDataTypeV2();
    }

    /**
     * Create an instance of {@link IFMOnlineDeviceIdentifiersTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMOnlineDeviceIdentifiersTypeV1 }
     */
    public IFMOnlineDeviceIdentifiersTypeV1 createIFMOnlineDeviceIdentifiersTypeV1() {
        return new IFMOnlineDeviceIdentifiersTypeV1();
    }

    /**
     * Create an instance of {@link IFMTrxCashletterMetadataTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMTrxCashletterMetadataTypeV1 }
     */
    public IFMTrxCashletterMetadataTypeV1 createIFMTrxCashletterMetadataTypeV1() {
        return new IFMTrxCashletterMetadataTypeV1();
    }

    /**
     * Create an instance of {@link IFMManagedPayeeTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMManagedPayeeTypeV1 }
     */
    public IFMManagedPayeeTypeV1 createIFMManagedPayeeTypeV1() {
        return new IFMManagedPayeeTypeV1();
    }

    /**
     * Create an instance of {@link IFMMonetaryTransactionBTypeV5 }
     * 
     * @return
     *     the new instance of {@link IFMMonetaryTransactionBTypeV5 }
     */
    public IFMMonetaryTransactionBTypeV5 createIFMMonetaryTransactionBTypeV5() {
        return new IFMMonetaryTransactionBTypeV5();
    }

    /**
     * Create an instance of {@link IFMBaseTransactionBTypeV2 }
     * 
     * @return
     *     the new instance of {@link IFMBaseTransactionBTypeV2 }
     */
    public IFMBaseTransactionBTypeV2 createIFMBaseTransactionBTypeV2() {
        return new IFMBaseTransactionBTypeV2();
    }

    /**
     * Create an instance of {@link IFMTransferTransactionTypeV4 }
     * 
     * @return
     *     the new instance of {@link IFMTransferTransactionTypeV4 }
     */
    public IFMTransferTransactionTypeV4 createIFMTransferTransactionTypeV4() {
        return new IFMTransferTransactionTypeV4();
    }

    /**
     * Create an instance of {@link IFMDepositMetadataV2 }
     * 
     * @return
     *     the new instance of {@link IFMDepositMetadataV2 }
     */
    public IFMDepositMetadataV2 createIFMDepositMetadataV2() {
        return new IFMDepositMetadataV2();
    }

    /**
     * Create an instance of {@link IFMBaseTransactionATypeV5 }
     * 
     * @return
     *     the new instance of {@link IFMBaseTransactionATypeV5 }
     */
    public IFMBaseTransactionATypeV5 createIFMBaseTransactionATypeV5() {
        return new IFMBaseTransactionATypeV5();
    }

    /**
     * Create an instance of {@link IFMTrxEmployeeDataTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMTrxEmployeeDataTypeV1 }
     */
    public IFMTrxEmployeeDataTypeV1 createIFMTrxEmployeeDataTypeV1() {
        return new IFMTrxEmployeeDataTypeV1();
    }

    /**
     * Create an instance of {@link IFMCustomDataTypeV2 }
     * 
     * @return
     *     the new instance of {@link IFMCustomDataTypeV2 }
     */
    public IFMCustomDataTypeV2 createIFMCustomDataTypeV2() {
        return new IFMCustomDataTypeV2();
    }

    /**
     * Create an instance of {@link IFMDataStreamsDataTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMDataStreamsDataTypeV1 }
     */
    public IFMDataStreamsDataTypeV1 createIFMDataStreamsDataTypeV1() {
        return new IFMDataStreamsDataTypeV1();
    }

    /**
     * Create an instance of {@link IFMCardTransactionTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMCardTransactionTypeV1 }
     */
    public IFMCardTransactionTypeV1 createIFMCardTransactionTypeV1() {
        return new IFMCardTransactionTypeV1();
    }

    /**
     * Create an instance of {@link IFMWirePayeeTypeV2 }
     * 
     * @return
     *     the new instance of {@link IFMWirePayeeTypeV2 }
     */
    public IFMWirePayeeTypeV2 createIFMWirePayeeTypeV2() {
        return new IFMWirePayeeTypeV2();
    }

    /**
     * Create an instance of {@link IFMP2PPayorTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMP2PPayorTypeV1 }
     */
    public IFMP2PPayorTypeV1 createIFMP2PPayorTypeV1() {
        return new IFMP2PPayorTypeV1();
    }

    /**
     * Create an instance of {@link IFMRejectDataTypeV2 }
     * 
     * @return
     *     the new instance of {@link IFMRejectDataTypeV2 }
     */
    public IFMRejectDataTypeV2 createIFMRejectDataTypeV2() {
        return new IFMRejectDataTypeV2();
    }

    /**
     * Create an instance of {@link IFMTrxReturnDataTypeV2 }
     * 
     * @return
     *     the new instance of {@link IFMTrxReturnDataTypeV2 }
     */
    public IFMTrxReturnDataTypeV2 createIFMTrxReturnDataTypeV2() {
        return new IFMTrxReturnDataTypeV2();
    }

    /**
     * Create an instance of {@link IFMIdentificationTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMIdentificationTypeV1 }
     */
    public IFMIdentificationTypeV1 createIFMIdentificationTypeV1() {
        return new IFMIdentificationTypeV1();
    }

    /**
     * Create an instance of {@link IFMVersionDataTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMVersionDataTypeV1 }
     */
    public IFMVersionDataTypeV1 createIFMVersionDataTypeV1() {
        return new IFMVersionDataTypeV1();
    }

    /**
     * Create an instance of {@link IFMAmountTypeV3 }
     * 
     * @return
     *     the new instance of {@link IFMAmountTypeV3 }
     */
    public IFMAmountTypeV3 createIFMAmountTypeV3() {
        return new IFMAmountTypeV3();
    }

    /**
     * Create an instance of {@link IFMCardDeviceTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMCardDeviceTypeV1 }
     */
    public IFMCardDeviceTypeV1 createIFMCardDeviceTypeV1() {
        return new IFMCardDeviceTypeV1();
    }

    /**
     * Create an instance of {@link IFMAuthenticationTypeV3 }
     * 
     * @return
     *     the new instance of {@link IFMAuthenticationTypeV3 }
     */
    public IFMAuthenticationTypeV3 createIFMAuthenticationTypeV3() {
        return new IFMAuthenticationTypeV3();
    }

    /**
     * Create an instance of {@link IFMCardReferenceTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMCardReferenceTypeV1 }
     */
    public IFMCardReferenceTypeV1 createIFMCardReferenceTypeV1() {
        return new IFMCardReferenceTypeV1();
    }

    /**
     * Create an instance of {@link IFMWebDeviceTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMWebDeviceTypeV1 }
     */
    public IFMWebDeviceTypeV1 createIFMWebDeviceTypeV1() {
        return new IFMWebDeviceTypeV1();
    }

    /**
     * Create an instance of {@link IFMOpenBankingAndTPPDataTypeV2 }
     * 
     * @return
     *     the new instance of {@link IFMOpenBankingAndTPPDataTypeV2 }
     */
    public IFMOpenBankingAndTPPDataTypeV2 createIFMOpenBankingAndTPPDataTypeV2() {
        return new IFMOpenBankingAndTPPDataTypeV2();
    }

    /**
     * Create an instance of {@link IFMRemittanceInformationTypeV2 }
     * 
     * @return
     *     the new instance of {@link IFMRemittanceInformationTypeV2 }
     */
    public IFMRemittanceInformationTypeV2 createIFMRemittanceInformationTypeV2() {
        return new IFMRemittanceInformationTypeV2();
    }

    /**
     * Create an instance of {@link IFMTrxAccountDataTypeV2 }
     * 
     * @return
     *     the new instance of {@link IFMTrxAccountDataTypeV2 }
     */
    public IFMTrxAccountDataTypeV2 createIFMTrxAccountDataTypeV2() {
        return new IFMTrxAccountDataTypeV2();
    }

    /**
     * Create an instance of {@link IFMCalculatedOnlineDeviceIdentifiersTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMCalculatedOnlineDeviceIdentifiersTypeV1 }
     */
    public IFMCalculatedOnlineDeviceIdentifiersTypeV1 createIFMCalculatedOnlineDeviceIdentifiersTypeV1() {
        return new IFMCalculatedOnlineDeviceIdentifiersTypeV1();
    }

    /**
     * Create an instance of {@link IFMOnlineSessionTypeV4 }
     * 
     * @return
     *     the new instance of {@link IFMOnlineSessionTypeV4 }
     */
    public IFMOnlineSessionTypeV4 createIFMOnlineSessionTypeV4() {
        return new IFMOnlineSessionTypeV4();
    }

    /**
     * Create an instance of {@link IFMHTTPHeaderTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMHTTPHeaderTypeV1 }
     */
    public IFMHTTPHeaderTypeV1 createIFMHTTPHeaderTypeV1() {
        return new IFMHTTPHeaderTypeV1();
    }

    /**
     * Create an instance of {@link IFMP2PProcessorEnrichmentTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMP2PProcessorEnrichmentTypeV1 }
     */
    public IFMP2PProcessorEnrichmentTypeV1 createIFMP2PProcessorEnrichmentTypeV1() {
        return new IFMP2PProcessorEnrichmentTypeV1();
    }

    /**
     * Create an instance of {@link IFMEmployeeReferenceTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMEmployeeReferenceTypeV1 }
     */
    public IFMEmployeeReferenceTypeV1 createIFMEmployeeReferenceTypeV1() {
        return new IFMEmployeeReferenceTypeV1();
    }

    /**
     * Create an instance of {@link IFMRequestForInformationTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMRequestForInformationTypeV1 }
     */
    public IFMRequestForInformationTypeV1 createIFMRequestForInformationTypeV1() {
        return new IFMRequestForInformationTypeV1();
    }

    /**
     * Create an instance of {@link IFMServicesTransactionTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMServicesTransactionTypeV1 }
     */
    public IFMServicesTransactionTypeV1 createIFMServicesTransactionTypeV1() {
        return new IFMServicesTransactionTypeV1();
    }

    /**
     * Create an instance of {@link IFMMerchantTransactionTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMMerchantTransactionTypeV1 }
     */
    public IFMMerchantTransactionTypeV1 createIFMMerchantTransactionTypeV1() {
        return new IFMMerchantTransactionTypeV1();
    }

    /**
     * Create an instance of {@link IFMMonetaryTransactionATypeV3 }
     * 
     * @return
     *     the new instance of {@link IFMMonetaryTransactionATypeV3 }
     */
    public IFMMonetaryTransactionATypeV3 createIFMMonetaryTransactionATypeV3() {
        return new IFMMonetaryTransactionATypeV3();
    }

    /**
     * Create an instance of {@link IFMBulkPaymentMetadataTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMBulkPaymentMetadataTypeV1 }
     */
    public IFMBulkPaymentMetadataTypeV1 createIFMBulkPaymentMetadataTypeV1() {
        return new IFMBulkPaymentMetadataTypeV1();
    }

    /**
     * Create an instance of {@link IFMExternalSystemScoreDataV3 }
     * 
     * @return
     *     the new instance of {@link IFMExternalSystemScoreDataV3 }
     */
    public IFMExternalSystemScoreDataV3 createIFMExternalSystemScoreDataV3() {
        return new IFMExternalSystemScoreDataV3();
    }

    /**
     * Create an instance of {@link IFMTrxServicesChangeTransactionTypeV2 }
     * 
     * @return
     *     the new instance of {@link IFMTrxServicesChangeTransactionTypeV2 }
     */
    public IFMTrxServicesChangeTransactionTypeV2 createIFMTrxServicesChangeTransactionTypeV2() {
        return new IFMTrxServicesChangeTransactionTypeV2();
    }

    /**
     * Create an instance of {@link IFMUserDefinedComplexTypesV1 }
     * 
     * @return
     *     the new instance of {@link IFMUserDefinedComplexTypesV1 }
     */
    public IFMUserDefinedComplexTypesV1 createIFMUserDefinedComplexTypesV1() {
        return new IFMUserDefinedComplexTypesV1();
    }

    /**
     * Create an instance of {@link IFMPaymentSystemInformationTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMPaymentSystemInformationTypeV1 }
     */
    public IFMPaymentSystemInformationTypeV1 createIFMPaymentSystemInformationTypeV1() {
        return new IFMPaymentSystemInformationTypeV1();
    }

    /**
     * Create an instance of {@link IFMMobileDeviceTypeV2 }
     * 
     * @return
     *     the new instance of {@link IFMMobileDeviceTypeV2 }
     */
    public IFMMobileDeviceTypeV2 createIFMMobileDeviceTypeV2() {
        return new IFMMobileDeviceTypeV2();
    }

    /**
     * Create an instance of {@link IFMTrxPartyDataTypeV3 }
     * 
     * @return
     *     the new instance of {@link IFMTrxPartyDataTypeV3 }
     */
    public IFMTrxPartyDataTypeV3 createIFMTrxPartyDataTypeV3() {
        return new IFMTrxPartyDataTypeV3();
    }

    /**
     * Create an instance of {@link IFMAccountReferenceTypeV4 }
     * 
     * @return
     *     the new instance of {@link IFMAccountReferenceTypeV4 }
     */
    public IFMAccountReferenceTypeV4 createIFMAccountReferenceTypeV4() {
        return new IFMAccountReferenceTypeV4();
    }

    /**
     * Create an instance of {@link IFMPartyRelationReferenceTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMPartyRelationReferenceTypeV1 }
     */
    public IFMPartyRelationReferenceTypeV1 createIFMPartyRelationReferenceTypeV1() {
        return new IFMPartyRelationReferenceTypeV1();
    }

    /**
     * Create an instance of {@link IFMPartyReferenceTypeV4 }
     * 
     * @return
     *     the new instance of {@link IFMPartyReferenceTypeV4 }
     */
    public IFMPartyReferenceTypeV4 createIFMPartyReferenceTypeV4() {
        return new IFMPartyReferenceTypeV4();
    }

    /**
     * Create an instance of {@link IFMAccountOwnershipTypeV1 }
     * 
     * @return
     *     the new instance of {@link IFMAccountOwnershipTypeV1 }
     */
    public IFMAccountOwnershipTypeV1 createIFMAccountOwnershipTypeV1() {
        return new IFMAccountOwnershipTypeV1();
    }

    /**
     * Create an instance of {@link EHResult }
     * 
     * @return
     *     the new instance of {@link EHResult }
     */
    public EHResult createEHResult() {
        return new EHResult();
    }

    /**
     * Create an instance of {@link FFWSEvaluateGenericV22CustomOutTupleType }
     * 
     * @return
     *     the new instance of {@link FFWSEvaluateGenericV22CustomOutTupleType }
     */
    public FFWSEvaluateGenericV22CustomOutTupleType createFFWSEvaluateGenericV22CustomOutTupleType() {
        return new FFWSEvaluateGenericV22CustomOutTupleType();
    }

    /**
     * Create an instance of {@link FFWSEvaluateGenericV22ActionResultsSetSetType }
     * 
     * @return
     *     the new instance of {@link FFWSEvaluateGenericV22ActionResultsSetSetType }
     */
    public FFWSEvaluateGenericV22ActionResultsSetSetType createFFWSEvaluateGenericV22ActionResultsSetSetType() {
        return new FFWSEvaluateGenericV22ActionResultsSetSetType();
    }

    /**
     * Create an instance of {@link ArrayOfFFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType }
     * 
     * @return
     *     the new instance of {@link ArrayOfFFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType }
     */
    public ArrayOfFFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType createArrayOfFFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType() {
        return new ArrayOfFFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType();
    }

    /**
     * Create an instance of {@link FFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType }
     * 
     * @return
     *     the new instance of {@link FFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType }
     */
    public FFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType createFFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType() {
        return new FFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType();
    }

    /**
     * Create an instance of {@link FFWSEvaluateGenericV22CustomFieldsSetSetType }
     * 
     * @return
     *     the new instance of {@link FFWSEvaluateGenericV22CustomFieldsSetSetType }
     */
    public FFWSEvaluateGenericV22CustomFieldsSetSetType createFFWSEvaluateGenericV22CustomFieldsSetSetType() {
        return new FFWSEvaluateGenericV22CustomFieldsSetSetType();
    }

    /**
     * Create an instance of {@link ArrayOfFFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleType }
     * 
     * @return
     *     the new instance of {@link ArrayOfFFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleType }
     */
    public ArrayOfFFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleType createArrayOfFFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleType() {
        return new ArrayOfFFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleType();
    }

    /**
     * Create an instance of {@link FFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleType }
     * 
     * @return
     *     the new instance of {@link FFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleType }
     */
    public FFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleType createFFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleType() {
        return new FFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleType();
    }

    /**
     * Create an instance of {@link FFWSEvaluateGenericV22GenericTupleType }
     * 
     * @return
     *     the new instance of {@link FFWSEvaluateGenericV22GenericTupleType }
     */
    public FFWSEvaluateGenericV22GenericTupleType createFFWSEvaluateGenericV22GenericTupleType() {
        return new FFWSEvaluateGenericV22GenericTupleType();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link TFWSEvaluateGenericV2GenericType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link TFWSEvaluateGenericV2GenericType }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "generic", scope = FFWSEvaluateGenericV22GenericTupleType.class)
    public JAXBElement<TFWSEvaluateGenericV2GenericType> createFFWSEvaluateGenericV22GenericTupleTypeGeneric(TFWSEvaluateGenericV2GenericType value) {
        return new JAXBElement<>(_FFWSEvaluateGenericV22GenericTupleTypeGeneric_QNAME, TFWSEvaluateGenericV2GenericType.class, FFWSEvaluateGenericV22GenericTupleType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "name", scope = FFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleType.class)
    public JAXBElement<String> createFFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleTypeName(String value) {
        return new JAXBElement<>(_FFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleTypeName_QNAME, String.class, FFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "value", scope = FFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleType.class)
    public JAXBElement<String> createFFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleTypeValue(String value) {
        return new JAXBElement<>(_FFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleTypeValue_QNAME, String.class, FFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ArrayOfFFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ArrayOfFFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleType }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "customFieldsSet_InnerSet", scope = FFWSEvaluateGenericV22CustomFieldsSetSetType.class)
    public JAXBElement<ArrayOfFFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleType> createFFWSEvaluateGenericV22CustomFieldsSetSetTypeCustomFieldsSetInnerSet(ArrayOfFFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleType value) {
        return new JAXBElement<>(_FFWSEvaluateGenericV22CustomFieldsSetSetTypeCustomFieldsSetInnerSet_QNAME, ArrayOfFFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleType.class, FFWSEvaluateGenericV22CustomFieldsSetSetType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "name", scope = FFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType.class)
    public JAXBElement<String> createFFWSEvaluateGenericV22ActionResultsSetInnerSetTupleTypeName(String value) {
        return new JAXBElement<>(_FFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleTypeName_QNAME, String.class, FFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "value", scope = FFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType.class)
    public JAXBElement<String> createFFWSEvaluateGenericV22ActionResultsSetInnerSetTupleTypeValue(String value) {
        return new JAXBElement<>(_FFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleTypeValue_QNAME, String.class, FFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ArrayOfFFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ArrayOfFFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "actionResultsSet_InnerSet", scope = FFWSEvaluateGenericV22ActionResultsSetSetType.class)
    public JAXBElement<ArrayOfFFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType> createFFWSEvaluateGenericV22ActionResultsSetSetTypeActionResultsSetInnerSet(ArrayOfFFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType value) {
        return new JAXBElement<>(_FFWSEvaluateGenericV22ActionResultsSetSetTypeActionResultsSetInnerSet_QNAME, ArrayOfFFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType.class, FFWSEvaluateGenericV22ActionResultsSetSetType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "actimizeAnalyticsScore", scope = FFWSEvaluateGenericV22CustomOutTupleType.class)
    public JAXBElement<BigDecimal> createFFWSEvaluateGenericV22CustomOutTupleTypeActimizeAnalyticsScore(BigDecimal value) {
        return new JAXBElement<>(_FFWSEvaluateGenericV22CustomOutTupleTypeActimizeAnalyticsScore_QNAME, BigDecimal.class, FFWSEvaluateGenericV22CustomOutTupleType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "actimizeTransactionScore", scope = FFWSEvaluateGenericV22CustomOutTupleType.class)
    public JAXBElement<BigDecimal> createFFWSEvaluateGenericV22CustomOutTupleTypeActimizeTransactionScore(BigDecimal value) {
        return new JAXBElement<>(_FFWSEvaluateGenericV22CustomOutTupleTypeActimizeTransactionScore_QNAME, BigDecimal.class, FFWSEvaluateGenericV22CustomOutTupleType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link FFWSEvaluateGenericV22ActionResultsSetSetType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link FFWSEvaluateGenericV22ActionResultsSetSetType }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "actionResultsSet", scope = FFWSEvaluateGenericV22CustomOutTupleType.class)
    public JAXBElement<FFWSEvaluateGenericV22ActionResultsSetSetType> createFFWSEvaluateGenericV22CustomOutTupleTypeActionResultsSet(FFWSEvaluateGenericV22ActionResultsSetSetType value) {
        return new JAXBElement<>(_FFWSEvaluateGenericV22CustomOutTupleTypeActionResultsSet_QNAME, FFWSEvaluateGenericV22ActionResultsSetSetType.class, FFWSEvaluateGenericV22CustomOutTupleType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link FFWSEvaluateGenericV22CustomFieldsSetSetType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link FFWSEvaluateGenericV22CustomFieldsSetSetType }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "customFieldsSet", scope = FFWSEvaluateGenericV22CustomOutTupleType.class)
    public JAXBElement<FFWSEvaluateGenericV22CustomFieldsSetSetType> createFFWSEvaluateGenericV22CustomOutTupleTypeCustomFieldsSet(FFWSEvaluateGenericV22CustomFieldsSetSetType value) {
        return new JAXBElement<>(_FFWSEvaluateGenericV22CustomOutTupleTypeCustomFieldsSet_QNAME, FFWSEvaluateGenericV22CustomFieldsSetSetType.class, FFWSEvaluateGenericV22CustomOutTupleType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isAlertGenerated", scope = FFWSEvaluateGenericV22CustomOutTupleType.class)
    public JAXBElement<Boolean> createFFWSEvaluateGenericV22CustomOutTupleTypeIsAlertGenerated(Boolean value) {
        return new JAXBElement<>(_FFWSEvaluateGenericV22CustomOutTupleTypeIsAlertGenerated_QNAME, Boolean.class, FFWSEvaluateGenericV22CustomOutTupleType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "modelScoreCd", scope = FFWSEvaluateGenericV22CustomOutTupleType.class)
    public JAXBElement<String> createFFWSEvaluateGenericV22CustomOutTupleTypeModelScoreCd(String value) {
        return new JAXBElement<>(_FFWSEvaluateGenericV22CustomOutTupleTypeModelScoreCd_QNAME, String.class, FFWSEvaluateGenericV22CustomOutTupleType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "operationKey", scope = FFWSEvaluateGenericV22CustomOutTupleType.class)
    public JAXBElement<String> createFFWSEvaluateGenericV22CustomOutTupleTypeOperationKey(String value) {
        return new JAXBElement<>(_FFWSEvaluateGenericV22CustomOutTupleTypeOperationKey_QNAME, String.class, FFWSEvaluateGenericV22CustomOutTupleType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "transactionKey", scope = FFWSEvaluateGenericV22CustomOutTupleType.class)
    public JAXBElement<String> createFFWSEvaluateGenericV22CustomOutTupleTypeTransactionKey(String value) {
        return new JAXBElement<>(_FFWSEvaluateGenericV22CustomOutTupleTypeTransactionKey_QNAME, String.class, FFWSEvaluateGenericV22CustomOutTupleType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "userAnalyticsScore", scope = FFWSEvaluateGenericV22CustomOutTupleType.class)
    public JAXBElement<BigDecimal> createFFWSEvaluateGenericV22CustomOutTupleTypeUserAnalyticsScore(BigDecimal value) {
        return new JAXBElement<>(_FFWSEvaluateGenericV22CustomOutTupleTypeUserAnalyticsScore_QNAME, BigDecimal.class, FFWSEvaluateGenericV22CustomOutTupleType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "additionalData", scope = EHResult.class)
    public JAXBElement<String> createEHResultAdditionalData(String value) {
        return new JAXBElement<>(_EHResultAdditionalData_QNAME, String.class, EHResult.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "message", scope = EHResult.class)
    public JAXBElement<String> createEHResultMessage(String value) {
        return new JAXBElement<>(_EHResultMessage_QNAME, String.class, EHResult.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "returnCode", scope = EHResult.class)
    public JAXBElement<Integer> createEHResultReturnCode(Integer value) {
        return new JAXBElement<>(_EHResultReturnCode_QNAME, Integer.class, EHResult.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "bankingInd", scope = IFMAccountOwnershipTypeV1 .class)
    public JAXBElement<Boolean> createIFMAccountOwnershipTypeV1BankingInd(Boolean value) {
        return new JAXBElement<>(_IFMAccountOwnershipTypeV1BankingInd_QNAME, Boolean.class, IFMAccountOwnershipTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "creditCardInd", scope = IFMAccountOwnershipTypeV1 .class)
    public JAXBElement<Boolean> createIFMAccountOwnershipTypeV1CreditCardInd(Boolean value) {
        return new JAXBElement<>(_IFMAccountOwnershipTypeV1CreditCardInd_QNAME, Boolean.class, IFMAccountOwnershipTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "insuranceInd", scope = IFMAccountOwnershipTypeV1 .class)
    public JAXBElement<Boolean> createIFMAccountOwnershipTypeV1InsuranceInd(Boolean value) {
        return new JAXBElement<>(_IFMAccountOwnershipTypeV1InsuranceInd_QNAME, Boolean.class, IFMAccountOwnershipTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "investmentsInd", scope = IFMAccountOwnershipTypeV1 .class)
    public JAXBElement<Boolean> createIFMAccountOwnershipTypeV1InvestmentsInd(Boolean value) {
        return new JAXBElement<>(_IFMAccountOwnershipTypeV1InvestmentsInd_QNAME, Boolean.class, IFMAccountOwnershipTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "loanInd", scope = IFMAccountOwnershipTypeV1 .class)
    public JAXBElement<Boolean> createIFMAccountOwnershipTypeV1LoanInd(Boolean value) {
        return new JAXBElement<>(_IFMAccountOwnershipTypeV1LoanInd_QNAME, Boolean.class, IFMAccountOwnershipTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "longSavingsInd", scope = IFMAccountOwnershipTypeV1 .class)
    public JAXBElement<Boolean> createIFMAccountOwnershipTypeV1LongSavingsInd(Boolean value) {
        return new JAXBElement<>(_IFMAccountOwnershipTypeV1LongSavingsInd_QNAME, Boolean.class, IFMAccountOwnershipTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "mortgageInd", scope = IFMAccountOwnershipTypeV1 .class)
    public JAXBElement<Boolean> createIFMAccountOwnershipTypeV1MortgageInd(Boolean value) {
        return new JAXBElement<>(_IFMAccountOwnershipTypeV1MortgageInd_QNAME, Boolean.class, IFMAccountOwnershipTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "savingsInd", scope = IFMAccountOwnershipTypeV1 .class)
    public JAXBElement<Boolean> createIFMAccountOwnershipTypeV1SavingsInd(Boolean value) {
        return new JAXBElement<>(_IFMAccountOwnershipTypeV1SavingsInd_QNAME, Boolean.class, IFMAccountOwnershipTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMAccountOwnershipTypeV1 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMAccountOwnershipTypeV1 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "accountOwnershipReference", scope = IFMPartyReferenceTypeV4 .class)
    public JAXBElement<IFMAccountOwnershipTypeV1> createIFMPartyReferenceTypeV4AccountOwnershipReference(IFMAccountOwnershipTypeV1 value) {
        return new JAXBElement<>(_IFMPartyReferenceTypeV4AccountOwnershipReference_QNAME, IFMAccountOwnershipTypeV1 .class, IFMPartyReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "addressData", scope = IFMPartyReferenceTypeV4 .class)
    public JAXBElement<IFMAddressTypeV2> createIFMPartyReferenceTypeV4AddressData(IFMAddressTypeV2 value) {
        return new JAXBElement<>(_IFMPartyReferenceTypeV4AddressData_QNAME, IFMAddressTypeV2 .class, IFMPartyReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "birthIncorpDate", scope = IFMPartyReferenceTypeV4 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMPartyReferenceTypeV4BirthIncorpDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMPartyReferenceTypeV4BirthIncorpDate_QNAME, XMLGregorianCalendar.class, IFMPartyReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMContactReferenceTypeV1 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMContactReferenceTypeV1 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "contactReference", scope = IFMPartyReferenceTypeV4 .class)
    public JAXBElement<IFMContactReferenceTypeV1> createIFMPartyReferenceTypeV4ContactReference(IFMContactReferenceTypeV1 value) {
        return new JAXBElement<>(_IFMPartyReferenceTypeV4ContactReference_QNAME, IFMContactReferenceTypeV1 .class, IFMPartyReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "effectiveDate", scope = IFMPartyReferenceTypeV4 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMPartyReferenceTypeV4EffectiveDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMPartyReferenceTypeV4EffectiveDate_QNAME, XMLGregorianCalendar.class, IFMPartyReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "industryCode", scope = IFMPartyReferenceTypeV4 .class)
    public JAXBElement<String> createIFMPartyReferenceTypeV4IndustryCode(String value) {
        return new JAXBElement<>(_IFMPartyReferenceTypeV4IndustryCode_QNAME, String.class, IFMPartyReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "industryName", scope = IFMPartyReferenceTypeV4 .class)
    public JAXBElement<String> createIFMPartyReferenceTypeV4IndustryName(String value) {
        return new JAXBElement<>(_IFMPartyReferenceTypeV4IndustryName_QNAME, String.class, IFMPartyReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "industrySectorCode", scope = IFMPartyReferenceTypeV4 .class)
    public JAXBElement<String> createIFMPartyReferenceTypeV4IndustrySectorCode(String value) {
        return new JAXBElement<>(_IFMPartyReferenceTypeV4IndustrySectorCode_QNAME, String.class, IFMPartyReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "industrySectorName", scope = IFMPartyReferenceTypeV4 .class)
    public JAXBElement<String> createIFMPartyReferenceTypeV4IndustrySectorName(String value) {
        return new JAXBElement<>(_IFMPartyReferenceTypeV4IndustrySectorName_QNAME, String.class, IFMPartyReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isOurEmployee", scope = IFMPartyReferenceTypeV4 .class)
    public JAXBElement<Boolean> createIFMPartyReferenceTypeV4IsOurEmployee(Boolean value) {
        return new JAXBElement<>(_IFMPartyReferenceTypeV4IsOurEmployee_QNAME, Boolean.class, IFMPartyReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "lastName", scope = IFMPartyReferenceTypeV4 .class)
    public JAXBElement<String> createIFMPartyReferenceTypeV4LastName(String value) {
        return new JAXBElement<>(_IFMPartyReferenceTypeV4LastName_QNAME, String.class, IFMPartyReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "name", scope = IFMPartyReferenceTypeV4 .class)
    public JAXBElement<String> createIFMPartyReferenceTypeV4Name(String value) {
        return new JAXBElement<>(_FFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleTypeName_QNAME, String.class, IFMPartyReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "onlineServiceJoinDate", scope = IFMPartyReferenceTypeV4 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMPartyReferenceTypeV4OnlineServiceJoinDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMPartyReferenceTypeV4OnlineServiceJoinDate_QNAME, XMLGregorianCalendar.class, IFMPartyReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "partyType", scope = IFMPartyReferenceTypeV4 .class)
    public JAXBElement<String> createIFMPartyReferenceTypeV4PartyType(String value) {
        return new JAXBElement<>(_IFMPartyReferenceTypeV4PartyType_QNAME, String.class, IFMPartyReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMReferenceUpdateDatesTypeV1 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMReferenceUpdateDatesTypeV1 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "referenceUpdateDates", scope = IFMPartyReferenceTypeV4 .class)
    public JAXBElement<IFMReferenceUpdateDatesTypeV1> createIFMPartyReferenceTypeV4ReferenceUpdateDates(IFMReferenceUpdateDatesTypeV1 value) {
        return new JAXBElement<>(_IFMPartyReferenceTypeV4ReferenceUpdateDates_QNAME, IFMReferenceUpdateDatesTypeV1 .class, IFMPartyReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "taxId", scope = IFMPartyReferenceTypeV4 .class)
    public JAXBElement<String> createIFMPartyReferenceTypeV4TaxId(String value) {
        return new JAXBElement<>(_IFMPartyReferenceTypeV4TaxId_QNAME, String.class, IFMPartyReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "partyRelationType", scope = IFMPartyRelationReferenceTypeV1 .class)
    public JAXBElement<String> createIFMPartyRelationReferenceTypeV1PartyRelationType(String value) {
        return new JAXBElement<>(_IFMPartyRelationReferenceTypeV1PartyRelationType_QNAME, String.class, IFMPartyRelationReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "startDate", scope = IFMPartyRelationReferenceTypeV1 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMPartyRelationReferenceTypeV1StartDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMPartyRelationReferenceTypeV1StartDate_QNAME, XMLGregorianCalendar.class, IFMPartyRelationReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "accountName", scope = IFMAccountReferenceTypeV4 .class)
    public JAXBElement<String> createIFMAccountReferenceTypeV4AccountName(String value) {
        return new JAXBElement<>(_IFMAccountReferenceTypeV4AccountName_QNAME, String.class, IFMAccountReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "accountStatementGenerationDayOfMonth", scope = IFMAccountReferenceTypeV4 .class)
    public JAXBElement<Integer> createIFMAccountReferenceTypeV4AccountStatementGenerationDayOfMonth(Integer value) {
        return new JAXBElement<>(_IFMAccountReferenceTypeV4AccountStatementGenerationDayOfMonth_QNAME, Integer.class, IFMAccountReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "accountType", scope = IFMAccountReferenceTypeV4 .class)
    public JAXBElement<String> createIFMAccountReferenceTypeV4AccountType(String value) {
        return new JAXBElement<>(_IFMAccountReferenceTypeV4AccountType_QNAME, String.class, IFMAccountReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "addressData", scope = IFMAccountReferenceTypeV4 .class)
    public JAXBElement<IFMAddressTypeV2> createIFMAccountReferenceTypeV4AddressData(IFMAddressTypeV2 value) {
        return new JAXBElement<>(_IFMPartyReferenceTypeV4AddressData_QNAME, IFMAddressTypeV2 .class, IFMAccountReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMContactReferenceTypeV1 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMContactReferenceTypeV1 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "contactReference", scope = IFMAccountReferenceTypeV4 .class)
    public JAXBElement<IFMContactReferenceTypeV1> createIFMAccountReferenceTypeV4ContactReference(IFMContactReferenceTypeV1 value) {
        return new JAXBElement<>(_IFMPartyReferenceTypeV4ContactReference_QNAME, IFMContactReferenceTypeV1 .class, IFMAccountReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "holdingBranchKey", scope = IFMAccountReferenceTypeV4 .class)
    public JAXBElement<String> createIFMAccountReferenceTypeV4HoldingBranchKey(String value) {
        return new JAXBElement<>(_IFMAccountReferenceTypeV4HoldingBranchKey_QNAME, String.class, IFMAccountReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isEmployeeOwned", scope = IFMAccountReferenceTypeV4 .class)
    public JAXBElement<Boolean> createIFMAccountReferenceTypeV4IsEmployeeOwned(Boolean value) {
        return new JAXBElement<>(_IFMAccountReferenceTypeV4IsEmployeeOwned_QNAME, Boolean.class, IFMAccountReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isPositivePay", scope = IFMAccountReferenceTypeV4 .class)
    public JAXBElement<Boolean> createIFMAccountReferenceTypeV4IsPositivePay(Boolean value) {
        return new JAXBElement<>(_IFMAccountReferenceTypeV4IsPositivePay_QNAME, Boolean.class, IFMAccountReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isSweepAccount", scope = IFMAccountReferenceTypeV4 .class)
    public JAXBElement<Boolean> createIFMAccountReferenceTypeV4IsSweepAccount(Boolean value) {
        return new JAXBElement<>(_IFMAccountReferenceTypeV4IsSweepAccount_QNAME, Boolean.class, IFMAccountReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "numberOfRelatedParties", scope = IFMAccountReferenceTypeV4 .class)
    public JAXBElement<Integer> createIFMAccountReferenceTypeV4NumberOfRelatedParties(Integer value) {
        return new JAXBElement<>(_IFMAccountReferenceTypeV4NumberOfRelatedParties_QNAME, Integer.class, IFMAccountReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "openDate", scope = IFMAccountReferenceTypeV4 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMAccountReferenceTypeV4OpenDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMAccountReferenceTypeV4OpenDate_QNAME, XMLGregorianCalendar.class, IFMAccountReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "openingBranchKey", scope = IFMAccountReferenceTypeV4 .class)
    public JAXBElement<String> createIFMAccountReferenceTypeV4OpeningBranchKey(String value) {
        return new JAXBElement<>(_IFMAccountReferenceTypeV4OpeningBranchKey_QNAME, String.class, IFMAccountReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "openingChannelCd", scope = IFMAccountReferenceTypeV4 .class)
    public JAXBElement<String> createIFMAccountReferenceTypeV4OpeningChannelCd(String value) {
        return new JAXBElement<>(_IFMAccountReferenceTypeV4OpeningChannelCd_QNAME, String.class, IFMAccountReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "overdraftLimit", scope = IFMAccountReferenceTypeV4 .class)
    public JAXBElement<BigDecimal> createIFMAccountReferenceTypeV4OverdraftLimit(BigDecimal value) {
        return new JAXBElement<>(_IFMAccountReferenceTypeV4OverdraftLimit_QNAME, BigDecimal.class, IFMAccountReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMPartyRelationReferenceTypeV1 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMPartyRelationReferenceTypeV1 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "partyRelationReference", scope = IFMAccountReferenceTypeV4 .class)
    public JAXBElement<IFMPartyRelationReferenceTypeV1> createIFMAccountReferenceTypeV4PartyRelationReference(IFMPartyRelationReferenceTypeV1 value) {
        return new JAXBElement<>(_IFMAccountReferenceTypeV4PartyRelationReference_QNAME, IFMPartyRelationReferenceTypeV1 .class, IFMAccountReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "primaryPartyKey", scope = IFMAccountReferenceTypeV4 .class)
    public JAXBElement<String> createIFMAccountReferenceTypeV4PrimaryPartyKey(String value) {
        return new JAXBElement<>(_IFMAccountReferenceTypeV4PrimaryPartyKey_QNAME, String.class, IFMAccountReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMReferenceUpdateDatesTypeV1 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMReferenceUpdateDatesTypeV1 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "referenceUpdateDate", scope = IFMAccountReferenceTypeV4 .class)
    public JAXBElement<IFMReferenceUpdateDatesTypeV1> createIFMAccountReferenceTypeV4ReferenceUpdateDate(IFMReferenceUpdateDatesTypeV1 value) {
        return new JAXBElement<>(_IFMAccountReferenceTypeV4ReferenceUpdateDate_QNAME, IFMReferenceUpdateDatesTypeV1 .class, IFMAccountReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "renewalDate", scope = IFMAccountReferenceTypeV4 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMAccountReferenceTypeV4RenewalDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMAccountReferenceTypeV4RenewalDate_QNAME, XMLGregorianCalendar.class, IFMAccountReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "status", scope = IFMAccountReferenceTypeV4 .class)
    public JAXBElement<String> createIFMAccountReferenceTypeV4Status(String value) {
        return new JAXBElement<>(_IFMAccountReferenceTypeV4Status_QNAME, String.class, IFMAccountReferenceTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "addressData", scope = IFMTrxPartyDataTypeV3 .class)
    public JAXBElement<IFMAddressTypeV2> createIFMTrxPartyDataTypeV3AddressData(IFMAddressTypeV2 value) {
        return new JAXBElement<>(_IFMPartyReferenceTypeV4AddressData_QNAME, IFMAddressTypeV2 .class, IFMTrxPartyDataTypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "birthIncorpCity", scope = IFMTrxPartyDataTypeV3 .class)
    public JAXBElement<String> createIFMTrxPartyDataTypeV3BirthIncorpCity(String value) {
        return new JAXBElement<>(_IFMTrxPartyDataTypeV3BirthIncorpCity_QNAME, String.class, IFMTrxPartyDataTypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "birthIncorpCountryCd", scope = IFMTrxPartyDataTypeV3 .class)
    public JAXBElement<String> createIFMTrxPartyDataTypeV3BirthIncorpCountryCd(String value) {
        return new JAXBElement<>(_IFMTrxPartyDataTypeV3BirthIncorpCountryCd_QNAME, String.class, IFMTrxPartyDataTypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "birthIncorpDate", scope = IFMTrxPartyDataTypeV3 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMTrxPartyDataTypeV3BirthIncorpDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMPartyReferenceTypeV4BirthIncorpDate_QNAME, XMLGregorianCalendar.class, IFMTrxPartyDataTypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "lastName", scope = IFMTrxPartyDataTypeV3 .class)
    public JAXBElement<String> createIFMTrxPartyDataTypeV3LastName(String value) {
        return new JAXBElement<>(_IFMPartyReferenceTypeV4LastName_QNAME, String.class, IFMTrxPartyDataTypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "name", scope = IFMTrxPartyDataTypeV3 .class)
    public JAXBElement<String> createIFMTrxPartyDataTypeV3Name(String value) {
        return new JAXBElement<>(_FFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleTypeName_QNAME, String.class, IFMTrxPartyDataTypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "partyType", scope = IFMTrxPartyDataTypeV3 .class)
    public JAXBElement<String> createIFMTrxPartyDataTypeV3PartyType(String value) {
        return new JAXBElement<>(_IFMPartyReferenceTypeV4PartyType_QNAME, String.class, IFMTrxPartyDataTypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "paymentsSchemePartyId", scope = IFMTrxPartyDataTypeV3 .class)
    public JAXBElement<String> createIFMTrxPartyDataTypeV3PaymentsSchemePartyId(String value) {
        return new JAXBElement<>(_IFMTrxPartyDataTypeV3PaymentsSchemePartyId_QNAME, String.class, IFMTrxPartyDataTypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "androidId", scope = IFMMobileDeviceTypeV2 .class)
    public JAXBElement<String> createIFMMobileDeviceTypeV2AndroidId(String value) {
        return new JAXBElement<>(_IFMMobileDeviceTypeV2AndroidId_QNAME, String.class, IFMMobileDeviceTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "appVersion", scope = IFMMobileDeviceTypeV2 .class)
    public JAXBElement<String> createIFMMobileDeviceTypeV2AppVersion(String value) {
        return new JAXBElement<>(_IFMMobileDeviceTypeV2AppVersion_QNAME, String.class, IFMMobileDeviceTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "appleIdentifierForVendor", scope = IFMMobileDeviceTypeV2 .class)
    public JAXBElement<String> createIFMMobileDeviceTypeV2AppleIdentifierForVendor(String value) {
        return new JAXBElement<>(_IFMMobileDeviceTypeV2AppleIdentifierForVendor_QNAME, String.class, IFMMobileDeviceTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cellId", scope = IFMMobileDeviceTypeV2 .class)
    public JAXBElement<String> createIFMMobileDeviceTypeV2CellId(String value) {
        return new JAXBElement<>(_IFMMobileDeviceTypeV2CellId_QNAME, String.class, IFMMobileDeviceTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cellTowerCode", scope = IFMMobileDeviceTypeV2 .class)
    public JAXBElement<String> createIFMMobileDeviceTypeV2CellTowerCode(String value) {
        return new JAXBElement<>(_IFMMobileDeviceTypeV2CellTowerCode_QNAME, String.class, IFMMobileDeviceTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "connectionTypeCd", scope = IFMMobileDeviceTypeV2 .class)
    public JAXBElement<String> createIFMMobileDeviceTypeV2ConnectionTypeCd(String value) {
        return new JAXBElement<>(_IFMMobileDeviceTypeV2ConnectionTypeCd_QNAME, String.class, IFMMobileDeviceTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "deviceId", scope = IFMMobileDeviceTypeV2 .class)
    public JAXBElement<String> createIFMMobileDeviceTypeV2DeviceId(String value) {
        return new JAXBElement<>(_IFMMobileDeviceTypeV2DeviceId_QNAME, String.class, IFMMobileDeviceTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "deviceModel", scope = IFMMobileDeviceTypeV2 .class)
    public JAXBElement<String> createIFMMobileDeviceTypeV2DeviceModel(String value) {
        return new JAXBElement<>(_IFMMobileDeviceTypeV2DeviceModel_QNAME, String.class, IFMMobileDeviceTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "deviceName", scope = IFMMobileDeviceTypeV2 .class)
    public JAXBElement<String> createIFMMobileDeviceTypeV2DeviceName(String value) {
        return new JAXBElement<>(_IFMMobileDeviceTypeV2DeviceName_QNAME, String.class, IFMMobileDeviceTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "gpsCoordinates", scope = IFMMobileDeviceTypeV2 .class)
    public JAXBElement<String> createIFMMobileDeviceTypeV2GpsCoordinates(String value) {
        return new JAXBElement<>(_IFMMobileDeviceTypeV2GpsCoordinates_QNAME, String.class, IFMMobileDeviceTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "imei", scope = IFMMobileDeviceTypeV2 .class)
    public JAXBElement<String> createIFMMobileDeviceTypeV2Imei(String value) {
        return new JAXBElement<>(_IFMMobileDeviceTypeV2Imei_QNAME, String.class, IFMMobileDeviceTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "imsi", scope = IFMMobileDeviceTypeV2 .class)
    public JAXBElement<String> createIFMMobileDeviceTypeV2Imsi(String value) {
        return new JAXBElement<>(_IFMMobileDeviceTypeV2Imsi_QNAME, String.class, IFMMobileDeviceTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "installedAppList", scope = IFMMobileDeviceTypeV2 .class)
    public JAXBElement<String> createIFMMobileDeviceTypeV2InstalledAppList(String value) {
        return new JAXBElement<>(_IFMMobileDeviceTypeV2InstalledAppList_QNAME, String.class, IFMMobileDeviceTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isRootedJailBroken", scope = IFMMobileDeviceTypeV2 .class)
    public JAXBElement<Boolean> createIFMMobileDeviceTypeV2IsRootedJailBroken(Boolean value) {
        return new JAXBElement<>(_IFMMobileDeviceTypeV2IsRootedJailBroken_QNAME, Boolean.class, IFMMobileDeviceTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "ituMobileCountryCode", scope = IFMMobileDeviceTypeV2 .class)
    public JAXBElement<Integer> createIFMMobileDeviceTypeV2ItuMobileCountryCode(Integer value) {
        return new JAXBElement<>(_IFMMobileDeviceTypeV2ItuMobileCountryCode_QNAME, Integer.class, IFMMobileDeviceTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "ituMobileNetworkCode", scope = IFMMobileDeviceTypeV2 .class)
    public JAXBElement<Integer> createIFMMobileDeviceTypeV2ItuMobileNetworkCode(Integer value) {
        return new JAXBElement<>(_IFMMobileDeviceTypeV2ItuMobileNetworkCode_QNAME, Integer.class, IFMMobileDeviceTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "malwareInd", scope = IFMMobileDeviceTypeV2 .class)
    public JAXBElement<String> createIFMMobileDeviceTypeV2MalwareInd(String value) {
        return new JAXBElement<>(_IFMMobileDeviceTypeV2MalwareInd_QNAME, String.class, IFMMobileDeviceTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "malwareReasonCode", scope = IFMMobileDeviceTypeV2 .class)
    public JAXBElement<String> createIFMMobileDeviceTypeV2MalwareReasonCode(String value) {
        return new JAXBElement<>(_IFMMobileDeviceTypeV2MalwareReasonCode_QNAME, String.class, IFMMobileDeviceTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "mobileDeviceData", scope = IFMMobileDeviceTypeV2 .class)
    public JAXBElement<String> createIFMMobileDeviceTypeV2MobileDeviceData(String value) {
        return new JAXBElement<>(_IFMMobileDeviceTypeV2MobileDeviceData_QNAME, String.class, IFMMobileDeviceTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "networkName", scope = IFMMobileDeviceTypeV2 .class)
    public JAXBElement<String> createIFMMobileDeviceTypeV2NetworkName(String value) {
        return new JAXBElement<>(_IFMMobileDeviceTypeV2NetworkName_QNAME, String.class, IFMMobileDeviceTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "os", scope = IFMMobileDeviceTypeV2 .class)
    public JAXBElement<String> createIFMMobileDeviceTypeV2Os(String value) {
        return new JAXBElement<>(_IFMMobileDeviceTypeV2Os_QNAME, String.class, IFMMobileDeviceTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "osVersion", scope = IFMMobileDeviceTypeV2 .class)
    public JAXBElement<String> createIFMMobileDeviceTypeV2OsVersion(String value) {
        return new JAXBElement<>(_IFMMobileDeviceTypeV2OsVersion_QNAME, String.class, IFMMobileDeviceTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "phoneNumber", scope = IFMMobileDeviceTypeV2 .class)
    public JAXBElement<String> createIFMMobileDeviceTypeV2PhoneNumber(String value) {
        return new JAXBElement<>(_IFMMobileDeviceTypeV2PhoneNumber_QNAME, String.class, IFMMobileDeviceTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "rootedJailBrokenReasonCode", scope = IFMMobileDeviceTypeV2 .class)
    public JAXBElement<String> createIFMMobileDeviceTypeV2RootedJailBrokenReasonCode(String value) {
        return new JAXBElement<>(_IFMMobileDeviceTypeV2RootedJailBrokenReasonCode_QNAME, String.class, IFMMobileDeviceTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "screenResolution", scope = IFMMobileDeviceTypeV2 .class)
    public JAXBElement<String> createIFMMobileDeviceTypeV2ScreenResolution(String value) {
        return new JAXBElement<>(_IFMMobileDeviceTypeV2ScreenResolution_QNAME, String.class, IFMMobileDeviceTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "simISOcountryCode", scope = IFMMobileDeviceTypeV2 .class)
    public JAXBElement<String> createIFMMobileDeviceTypeV2SimISOcountryCode(String value) {
        return new JAXBElement<>(_IFMMobileDeviceTypeV2SimISOcountryCode_QNAME, String.class, IFMMobileDeviceTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "timeZone", scope = IFMMobileDeviceTypeV2 .class)
    public JAXBElement<String> createIFMMobileDeviceTypeV2TimeZone(String value) {
        return new JAXBElement<>(_IFMMobileDeviceTypeV2TimeZone_QNAME, String.class, IFMMobileDeviceTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "identifier", scope = IFMPaymentSystemInformationTypeV1 .class)
    public JAXBElement<String> createIFMPaymentSystemInformationTypeV1Identifier(String value) {
        return new JAXBElement<>(_IFMPaymentSystemInformationTypeV1Identifier_QNAME, String.class, IFMPaymentSystemInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "routingNumber", scope = IFMPaymentSystemInformationTypeV1 .class)
    public JAXBElement<String> createIFMPaymentSystemInformationTypeV1RoutingNumber(String value) {
        return new JAXBElement<>(_IFMPaymentSystemInformationTypeV1RoutingNumber_QNAME, String.class, IFMPaymentSystemInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "routingType", scope = IFMPaymentSystemInformationTypeV1 .class)
    public JAXBElement<String> createIFMPaymentSystemInformationTypeV1RoutingType(String value) {
        return new JAXBElement<>(_IFMPaymentSystemInformationTypeV1RoutingType_QNAME, String.class, IFMPaymentSystemInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "dataOfUserDefinedType", scope = IFMUserDefinedComplexTypesV1 .class)
    public JAXBElement<String> createIFMUserDefinedComplexTypesV1DataOfUserDefinedType(String value) {
        return new JAXBElement<>(_IFMUserDefinedComplexTypesV1DataOfUserDefinedType_QNAME, String.class, IFMUserDefinedComplexTypesV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "defaultUDMUUpdateInd", scope = IFMTrxServicesChangeTransactionTypeV2 .class)
    public JAXBElement<Boolean> createIFMTrxServicesChangeTransactionTypeV2DefaultUDMUUpdateInd(Boolean value) {
        return new JAXBElement<>(_IFMTrxServicesChangeTransactionTypeV2DefaultUDMUUpdateInd_QNAME, Boolean.class, IFMTrxServicesChangeTransactionTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "entityStaticDataId", scope = IFMTrxServicesChangeTransactionTypeV2 .class)
    public JAXBElement<String> createIFMTrxServicesChangeTransactionTypeV2EntityStaticDataId(String value) {
        return new JAXBElement<>(_IFMTrxServicesChangeTransactionTypeV2EntityStaticDataId_QNAME, String.class, IFMTrxServicesChangeTransactionTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "newValue", scope = IFMTrxServicesChangeTransactionTypeV2 .class)
    public JAXBElement<String> createIFMTrxServicesChangeTransactionTypeV2NewValue(String value) {
        return new JAXBElement<>(_IFMTrxServicesChangeTransactionTypeV2NewValue_QNAME, String.class, IFMTrxServicesChangeTransactionTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "oldValue", scope = IFMTrxServicesChangeTransactionTypeV2 .class)
    public JAXBElement<String> createIFMTrxServicesChangeTransactionTypeV2OldValue(String value) {
        return new JAXBElement<>(_IFMTrxServicesChangeTransactionTypeV2OldValue_QNAME, String.class, IFMTrxServicesChangeTransactionTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "externalSystem1ReasonCode", scope = IFMExternalSystemScoreDataV3 .class)
    public JAXBElement<String> createIFMExternalSystemScoreDataV3ExternalSystem1ReasonCode(String value) {
        return new JAXBElement<>(_IFMExternalSystemScoreDataV3ExternalSystem1ReasonCode_QNAME, String.class, IFMExternalSystemScoreDataV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "externalSystem1Score", scope = IFMExternalSystemScoreDataV3 .class)
    public JAXBElement<Integer> createIFMExternalSystemScoreDataV3ExternalSystem1Score(Integer value) {
        return new JAXBElement<>(_IFMExternalSystemScoreDataV3ExternalSystem1Score_QNAME, Integer.class, IFMExternalSystemScoreDataV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "externalSystem2ReasonCode", scope = IFMExternalSystemScoreDataV3 .class)
    public JAXBElement<String> createIFMExternalSystemScoreDataV3ExternalSystem2ReasonCode(String value) {
        return new JAXBElement<>(_IFMExternalSystemScoreDataV3ExternalSystem2ReasonCode_QNAME, String.class, IFMExternalSystemScoreDataV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "externalSystem2Score", scope = IFMExternalSystemScoreDataV3 .class)
    public JAXBElement<Integer> createIFMExternalSystemScoreDataV3ExternalSystem2Score(Integer value) {
        return new JAXBElement<>(_IFMExternalSystemScoreDataV3ExternalSystem2Score_QNAME, Integer.class, IFMExternalSystemScoreDataV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "externalSystem3ReasonCode", scope = IFMExternalSystemScoreDataV3 .class)
    public JAXBElement<String> createIFMExternalSystemScoreDataV3ExternalSystem3ReasonCode(String value) {
        return new JAXBElement<>(_IFMExternalSystemScoreDataV3ExternalSystem3ReasonCode_QNAME, String.class, IFMExternalSystemScoreDataV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "externalSystem3Score", scope = IFMExternalSystemScoreDataV3 .class)
    public JAXBElement<Integer> createIFMExternalSystemScoreDataV3ExternalSystem3Score(Integer value) {
        return new JAXBElement<>(_IFMExternalSystemScoreDataV3ExternalSystem3Score_QNAME, Integer.class, IFMExternalSystemScoreDataV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "externalSystemCheckSignatureVerificationScore", scope = IFMExternalSystemScoreDataV3 .class)
    public JAXBElement<Integer> createIFMExternalSystemScoreDataV3ExternalSystemCheckSignatureVerificationScore(Integer value) {
        return new JAXBElement<>(_IFMExternalSystemScoreDataV3ExternalSystemCheckSignatureVerificationScore_QNAME, Integer.class, IFMExternalSystemScoreDataV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "externalSystemCheckVerificationScore", scope = IFMExternalSystemScoreDataV3 .class)
    public JAXBElement<Integer> createIFMExternalSystemScoreDataV3ExternalSystemCheckVerificationScore(Integer value) {
        return new JAXBElement<>(_IFMExternalSystemScoreDataV3ExternalSystemCheckVerificationScore_QNAME, Integer.class, IFMExternalSystemScoreDataV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isLowExternalSystem1ScoreMostRisky", scope = IFMExternalSystemScoreDataV3 .class)
    public JAXBElement<Boolean> createIFMExternalSystemScoreDataV3IsLowExternalSystem1ScoreMostRisky(Boolean value) {
        return new JAXBElement<>(_IFMExternalSystemScoreDataV3IsLowExternalSystem1ScoreMostRisky_QNAME, Boolean.class, IFMExternalSystemScoreDataV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isLowExternalSystem2ScoreMostRisky", scope = IFMExternalSystemScoreDataV3 .class)
    public JAXBElement<Boolean> createIFMExternalSystemScoreDataV3IsLowExternalSystem2ScoreMostRisky(Boolean value) {
        return new JAXBElement<>(_IFMExternalSystemScoreDataV3IsLowExternalSystem2ScoreMostRisky_QNAME, Boolean.class, IFMExternalSystemScoreDataV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isLowExternalSystem3ScoreMostRisky", scope = IFMExternalSystemScoreDataV3 .class)
    public JAXBElement<Boolean> createIFMExternalSystemScoreDataV3IsLowExternalSystem3ScoreMostRisky(Boolean value) {
        return new JAXBElement<>(_IFMExternalSystemScoreDataV3IsLowExternalSystem3ScoreMostRisky_QNAME, Boolean.class, IFMExternalSystemScoreDataV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "partyOnBoardingScore", scope = IFMExternalSystemScoreDataV3 .class)
    public JAXBElement<BigDecimal> createIFMExternalSystemScoreDataV3PartyOnBoardingScore(BigDecimal value) {
        return new JAXBElement<>(_IFMExternalSystemScoreDataV3PartyOnBoardingScore_QNAME, BigDecimal.class, IFMExternalSystemScoreDataV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "partyOnBoardingThresholdScore", scope = IFMExternalSystemScoreDataV3 .class)
    public JAXBElement<BigDecimal> createIFMExternalSystemScoreDataV3PartyOnBoardingThresholdScore(BigDecimal value) {
        return new JAXBElement<>(_IFMExternalSystemScoreDataV3PartyOnBoardingThresholdScore_QNAME, BigDecimal.class, IFMExternalSystemScoreDataV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "creditEntryCount", scope = IFMBulkPaymentMetadataTypeV1 .class)
    public JAXBElement<Integer> createIFMBulkPaymentMetadataTypeV1CreditEntryCount(Integer value) {
        return new JAXBElement<>(_IFMBulkPaymentMetadataTypeV1CreditEntryCount_QNAME, Integer.class, IFMBulkPaymentMetadataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "debitEntryCount", scope = IFMBulkPaymentMetadataTypeV1 .class)
    public JAXBElement<Integer> createIFMBulkPaymentMetadataTypeV1DebitEntryCount(Integer value) {
        return new JAXBElement<>(_IFMBulkPaymentMetadataTypeV1DebitEntryCount_QNAME, Integer.class, IFMBulkPaymentMetadataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "entriesDetailCount", scope = IFMBulkPaymentMetadataTypeV1 .class)
    public JAXBElement<Integer> createIFMBulkPaymentMetadataTypeV1EntriesDetailCount(Integer value) {
        return new JAXBElement<>(_IFMBulkPaymentMetadataTypeV1EntriesDetailCount_QNAME, Integer.class, IFMBulkPaymentMetadataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "entryAndAddendaCount", scope = IFMBulkPaymentMetadataTypeV1 .class)
    public JAXBElement<Integer> createIFMBulkPaymentMetadataTypeV1EntryAndAddendaCount(Integer value) {
        return new JAXBElement<>(_IFMBulkPaymentMetadataTypeV1EntryAndAddendaCount_QNAME, Integer.class, IFMBulkPaymentMetadataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "hashTotal", scope = IFMBulkPaymentMetadataTypeV1 .class)
    public JAXBElement<BigDecimal> createIFMBulkPaymentMetadataTypeV1HashTotal(BigDecimal value) {
        return new JAXBElement<>(_IFMBulkPaymentMetadataTypeV1HashTotal_QNAME, BigDecimal.class, IFMBulkPaymentMetadataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "totalCreditEntryDollarAmount", scope = IFMBulkPaymentMetadataTypeV1 .class)
    public JAXBElement<BigDecimal> createIFMBulkPaymentMetadataTypeV1TotalCreditEntryDollarAmount(BigDecimal value) {
        return new JAXBElement<>(_IFMBulkPaymentMetadataTypeV1TotalCreditEntryDollarAmount_QNAME, BigDecimal.class, IFMBulkPaymentMetadataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "totalDebitEntryDollarAmount", scope = IFMBulkPaymentMetadataTypeV1 .class)
    public JAXBElement<BigDecimal> createIFMBulkPaymentMetadataTypeV1TotalDebitEntryDollarAmount(BigDecimal value) {
        return new JAXBElement<>(_IFMBulkPaymentMetadataTypeV1TotalDebitEntryDollarAmount_QNAME, BigDecimal.class, IFMBulkPaymentMetadataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "batchId", scope = IFMMonetaryTransactionATypeV3 .class)
    public JAXBElement<String> createIFMMonetaryTransactionATypeV3BatchId(String value) {
        return new JAXBElement<>(_IFMMonetaryTransactionATypeV3BatchId_QNAME, String.class, IFMMonetaryTransactionATypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isOriginated", scope = IFMMonetaryTransactionATypeV3 .class)
    public JAXBElement<Boolean> createIFMMonetaryTransactionATypeV3IsOriginated(Boolean value) {
        return new JAXBElement<>(_IFMMonetaryTransactionATypeV3IsOriginated_QNAME, Boolean.class, IFMMonetaryTransactionATypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "logicalFileSequenceId", scope = IFMMonetaryTransactionATypeV3 .class)
    public JAXBElement<String> createIFMMonetaryTransactionATypeV3LogicalFileSequenceId(String value) {
        return new JAXBElement<>(_IFMMonetaryTransactionATypeV3LogicalFileSequenceId_QNAME, String.class, IFMMonetaryTransactionATypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "logicalInputFileCreationDateTime", scope = IFMMonetaryTransactionATypeV3 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMMonetaryTransactionATypeV3LogicalInputFileCreationDateTime(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMMonetaryTransactionATypeV3LogicalInputFileCreationDateTime_QNAME, XMLGregorianCalendar.class, IFMMonetaryTransactionATypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "logicalInputFileCreationNormalizedDateTime", scope = IFMMonetaryTransactionATypeV3 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMMonetaryTransactionATypeV3LogicalInputFileCreationNormalizedDateTime(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMMonetaryTransactionATypeV3LogicalInputFileCreationNormalizedDateTime_QNAME, XMLGregorianCalendar.class, IFMMonetaryTransactionATypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "amexRefNumber", scope = IFMMerchantTransactionTypeV1 .class)
    public JAXBElement<String> createIFMMerchantTransactionTypeV1AmexRefNumber(String value) {
        return new JAXBElement<>(_IFMMerchantTransactionTypeV1AmexRefNumber_QNAME, String.class, IFMMerchantTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "bin", scope = IFMMerchantTransactionTypeV1 .class)
    public JAXBElement<String> createIFMMerchantTransactionTypeV1Bin(String value) {
        return new JAXBElement<>(_IFMMerchantTransactionTypeV1Bin_QNAME, String.class, IFMMerchantTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cardIssuerReferenceData", scope = IFMMerchantTransactionTypeV1 .class)
    public JAXBElement<String> createIFMMerchantTransactionTypeV1CardIssuerReferenceData(String value) {
        return new JAXBElement<>(_IFMMerchantTransactionTypeV1CardIssuerReferenceData_QNAME, String.class, IFMMerchantTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "ecommerceSecurityCd", scope = IFMMerchantTransactionTypeV1 .class)
    public JAXBElement<String> createIFMMerchantTransactionTypeV1EcommerceSecurityCd(String value) {
        return new JAXBElement<>(_IFMMerchantTransactionTypeV1EcommerceSecurityCd_QNAME, String.class, IFMMerchantTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "electronicTerminalType", scope = IFMMerchantTransactionTypeV1 .class)
    public JAXBElement<String> createIFMMerchantTransactionTypeV1ElectronicTerminalType(String value) {
        return new JAXBElement<>(_IFMMerchantTransactionTypeV1ElectronicTerminalType_QNAME, String.class, IFMMerchantTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "paymentTypeIndicator", scope = IFMMerchantTransactionTypeV1 .class)
    public JAXBElement<String> createIFMMerchantTransactionTypeV1PaymentTypeIndicator(String value) {
        return new JAXBElement<>(_IFMMerchantTransactionTypeV1PaymentTypeIndicator_QNAME, String.class, IFMMerchantTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "productTypeCd", scope = IFMMerchantTransactionTypeV1 .class)
    public JAXBElement<String> createIFMMerchantTransactionTypeV1ProductTypeCd(String value) {
        return new JAXBElement<>(_IFMMerchantTransactionTypeV1ProductTypeCd_QNAME, String.class, IFMMerchantTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "referenceData", scope = IFMMerchantTransactionTypeV1 .class)
    public JAXBElement<String> createIFMMerchantTransactionTypeV1ReferenceData(String value) {
        return new JAXBElement<>(_IFMMerchantTransactionTypeV1ReferenceData_QNAME, String.class, IFMMerchantTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "entityTypeCd", scope = IFMServicesTransactionTypeV1 .class)
    public JAXBElement<Integer> createIFMServicesTransactionTypeV1EntityTypeCd(Integer value) {
        return new JAXBElement<>(_IFMServicesTransactionTypeV1EntityTypeCd_QNAME, Integer.class, IFMServicesTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isRelationTypePrimary", scope = IFMServicesTransactionTypeV1 .class)
    public JAXBElement<Boolean> createIFMServicesTransactionTypeV1IsRelationTypePrimary(Boolean value) {
        return new JAXBElement<>(_IFMServicesTransactionTypeV1IsRelationTypePrimary_QNAME, Boolean.class, IFMServicesTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "reasonCd", scope = IFMServicesTransactionTypeV1 .class)
    public JAXBElement<String> createIFMServicesTransactionTypeV1ReasonCd(String value) {
        return new JAXBElement<>(_IFMServicesTransactionTypeV1ReasonCd_QNAME, String.class, IFMServicesTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "relationTypeCd", scope = IFMServicesTransactionTypeV1 .class)
    public JAXBElement<String> createIFMServicesTransactionTypeV1RelationTypeCd(String value) {
        return new JAXBElement<>(_IFMServicesTransactionTypeV1RelationTypeCd_QNAME, String.class, IFMServicesTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "transactionTypeCd", scope = IFMServicesTransactionTypeV1 .class)
    public JAXBElement<String> createIFMServicesTransactionTypeV1TransactionTypeCd(String value) {
        return new JAXBElement<>(_IFMServicesTransactionTypeV1TransactionTypeCd_QNAME, String.class, IFMServicesTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "incorrectInformationCode1", scope = IFMRequestForInformationTypeV1 .class)
    public JAXBElement<String> createIFMRequestForInformationTypeV1IncorrectInformationCode1(String value) {
        return new JAXBElement<>(_IFMRequestForInformationTypeV1IncorrectInformationCode1_QNAME, String.class, IFMRequestForInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "incorrectInformationCode10", scope = IFMRequestForInformationTypeV1 .class)
    public JAXBElement<String> createIFMRequestForInformationTypeV1IncorrectInformationCode10(String value) {
        return new JAXBElement<>(_IFMRequestForInformationTypeV1IncorrectInformationCode10_QNAME, String.class, IFMRequestForInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "incorrectInformationCode2", scope = IFMRequestForInformationTypeV1 .class)
    public JAXBElement<String> createIFMRequestForInformationTypeV1IncorrectInformationCode2(String value) {
        return new JAXBElement<>(_IFMRequestForInformationTypeV1IncorrectInformationCode2_QNAME, String.class, IFMRequestForInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "incorrectInformationCode3", scope = IFMRequestForInformationTypeV1 .class)
    public JAXBElement<String> createIFMRequestForInformationTypeV1IncorrectInformationCode3(String value) {
        return new JAXBElement<>(_IFMRequestForInformationTypeV1IncorrectInformationCode3_QNAME, String.class, IFMRequestForInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "incorrectInformationCode4", scope = IFMRequestForInformationTypeV1 .class)
    public JAXBElement<String> createIFMRequestForInformationTypeV1IncorrectInformationCode4(String value) {
        return new JAXBElement<>(_IFMRequestForInformationTypeV1IncorrectInformationCode4_QNAME, String.class, IFMRequestForInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "incorrectInformationCode5", scope = IFMRequestForInformationTypeV1 .class)
    public JAXBElement<String> createIFMRequestForInformationTypeV1IncorrectInformationCode5(String value) {
        return new JAXBElement<>(_IFMRequestForInformationTypeV1IncorrectInformationCode5_QNAME, String.class, IFMRequestForInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "incorrectInformationCode6", scope = IFMRequestForInformationTypeV1 .class)
    public JAXBElement<String> createIFMRequestForInformationTypeV1IncorrectInformationCode6(String value) {
        return new JAXBElement<>(_IFMRequestForInformationTypeV1IncorrectInformationCode6_QNAME, String.class, IFMRequestForInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "incorrectInformationCode7", scope = IFMRequestForInformationTypeV1 .class)
    public JAXBElement<String> createIFMRequestForInformationTypeV1IncorrectInformationCode7(String value) {
        return new JAXBElement<>(_IFMRequestForInformationTypeV1IncorrectInformationCode7_QNAME, String.class, IFMRequestForInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "incorrectInformationCode8", scope = IFMRequestForInformationTypeV1 .class)
    public JAXBElement<String> createIFMRequestForInformationTypeV1IncorrectInformationCode8(String value) {
        return new JAXBElement<>(_IFMRequestForInformationTypeV1IncorrectInformationCode8_QNAME, String.class, IFMRequestForInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "incorrectInformationCode9", scope = IFMRequestForInformationTypeV1 .class)
    public JAXBElement<String> createIFMRequestForInformationTypeV1IncorrectInformationCode9(String value) {
        return new JAXBElement<>(_IFMRequestForInformationTypeV1IncorrectInformationCode9_QNAME, String.class, IFMRequestForInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "incorrectInformationNarrative1", scope = IFMRequestForInformationTypeV1 .class)
    public JAXBElement<String> createIFMRequestForInformationTypeV1IncorrectInformationNarrative1(String value) {
        return new JAXBElement<>(_IFMRequestForInformationTypeV1IncorrectInformationNarrative1_QNAME, String.class, IFMRequestForInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "incorrectInformationNarrative10", scope = IFMRequestForInformationTypeV1 .class)
    public JAXBElement<String> createIFMRequestForInformationTypeV1IncorrectInformationNarrative10(String value) {
        return new JAXBElement<>(_IFMRequestForInformationTypeV1IncorrectInformationNarrative10_QNAME, String.class, IFMRequestForInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "incorrectInformationNarrative2", scope = IFMRequestForInformationTypeV1 .class)
    public JAXBElement<String> createIFMRequestForInformationTypeV1IncorrectInformationNarrative2(String value) {
        return new JAXBElement<>(_IFMRequestForInformationTypeV1IncorrectInformationNarrative2_QNAME, String.class, IFMRequestForInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "incorrectInformationNarrative3", scope = IFMRequestForInformationTypeV1 .class)
    public JAXBElement<String> createIFMRequestForInformationTypeV1IncorrectInformationNarrative3(String value) {
        return new JAXBElement<>(_IFMRequestForInformationTypeV1IncorrectInformationNarrative3_QNAME, String.class, IFMRequestForInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "incorrectInformationNarrative4", scope = IFMRequestForInformationTypeV1 .class)
    public JAXBElement<String> createIFMRequestForInformationTypeV1IncorrectInformationNarrative4(String value) {
        return new JAXBElement<>(_IFMRequestForInformationTypeV1IncorrectInformationNarrative4_QNAME, String.class, IFMRequestForInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "incorrectInformationNarrative5", scope = IFMRequestForInformationTypeV1 .class)
    public JAXBElement<String> createIFMRequestForInformationTypeV1IncorrectInformationNarrative5(String value) {
        return new JAXBElement<>(_IFMRequestForInformationTypeV1IncorrectInformationNarrative5_QNAME, String.class, IFMRequestForInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "incorrectInformationNarrative6", scope = IFMRequestForInformationTypeV1 .class)
    public JAXBElement<String> createIFMRequestForInformationTypeV1IncorrectInformationNarrative6(String value) {
        return new JAXBElement<>(_IFMRequestForInformationTypeV1IncorrectInformationNarrative6_QNAME, String.class, IFMRequestForInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "incorrectInformationNarrative7", scope = IFMRequestForInformationTypeV1 .class)
    public JAXBElement<String> createIFMRequestForInformationTypeV1IncorrectInformationNarrative7(String value) {
        return new JAXBElement<>(_IFMRequestForInformationTypeV1IncorrectInformationNarrative7_QNAME, String.class, IFMRequestForInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "incorrectInformationNarrative8", scope = IFMRequestForInformationTypeV1 .class)
    public JAXBElement<String> createIFMRequestForInformationTypeV1IncorrectInformationNarrative8(String value) {
        return new JAXBElement<>(_IFMRequestForInformationTypeV1IncorrectInformationNarrative8_QNAME, String.class, IFMRequestForInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "incorrectInformationNarrative9", scope = IFMRequestForInformationTypeV1 .class)
    public JAXBElement<String> createIFMRequestForInformationTypeV1IncorrectInformationNarrative9(String value) {
        return new JAXBElement<>(_IFMRequestForInformationTypeV1IncorrectInformationNarrative9_QNAME, String.class, IFMRequestForInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "missingInformationCode1", scope = IFMRequestForInformationTypeV1 .class)
    public JAXBElement<String> createIFMRequestForInformationTypeV1MissingInformationCode1(String value) {
        return new JAXBElement<>(_IFMRequestForInformationTypeV1MissingInformationCode1_QNAME, String.class, IFMRequestForInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "missingInformationCode2", scope = IFMRequestForInformationTypeV1 .class)
    public JAXBElement<String> createIFMRequestForInformationTypeV1MissingInformationCode2(String value) {
        return new JAXBElement<>(_IFMRequestForInformationTypeV1MissingInformationCode2_QNAME, String.class, IFMRequestForInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "missingInformationCode3", scope = IFMRequestForInformationTypeV1 .class)
    public JAXBElement<String> createIFMRequestForInformationTypeV1MissingInformationCode3(String value) {
        return new JAXBElement<>(_IFMRequestForInformationTypeV1MissingInformationCode3_QNAME, String.class, IFMRequestForInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "missingInformationCode4", scope = IFMRequestForInformationTypeV1 .class)
    public JAXBElement<String> createIFMRequestForInformationTypeV1MissingInformationCode4(String value) {
        return new JAXBElement<>(_IFMRequestForInformationTypeV1MissingInformationCode4_QNAME, String.class, IFMRequestForInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "missingInformationCode5", scope = IFMRequestForInformationTypeV1 .class)
    public JAXBElement<String> createIFMRequestForInformationTypeV1MissingInformationCode5(String value) {
        return new JAXBElement<>(_IFMRequestForInformationTypeV1MissingInformationCode5_QNAME, String.class, IFMRequestForInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "missingInformationCode6", scope = IFMRequestForInformationTypeV1 .class)
    public JAXBElement<String> createIFMRequestForInformationTypeV1MissingInformationCode6(String value) {
        return new JAXBElement<>(_IFMRequestForInformationTypeV1MissingInformationCode6_QNAME, String.class, IFMRequestForInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "missingInformationNarrative1", scope = IFMRequestForInformationTypeV1 .class)
    public JAXBElement<String> createIFMRequestForInformationTypeV1MissingInformationNarrative1(String value) {
        return new JAXBElement<>(_IFMRequestForInformationTypeV1MissingInformationNarrative1_QNAME, String.class, IFMRequestForInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "missingInformationNarrative2", scope = IFMRequestForInformationTypeV1 .class)
    public JAXBElement<String> createIFMRequestForInformationTypeV1MissingInformationNarrative2(String value) {
        return new JAXBElement<>(_IFMRequestForInformationTypeV1MissingInformationNarrative2_QNAME, String.class, IFMRequestForInformationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "positionCd", scope = IFMEmployeeReferenceTypeV1 .class)
    public JAXBElement<String> createIFMEmployeeReferenceTypeV1PositionCd(String value) {
        return new JAXBElement<>(_IFMEmployeeReferenceTypeV1PositionCd_QNAME, String.class, IFMEmployeeReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "typeCd", scope = IFMEmployeeReferenceTypeV1 .class)
    public JAXBElement<String> createIFMEmployeeReferenceTypeV1TypeCd(String value) {
        return new JAXBElement<>(_IFMEmployeeReferenceTypeV1TypeCd_QNAME, String.class, IFMEmployeeReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "batchFileId", scope = IFMP2PProcessorEnrichmentTypeV1 .class)
    public JAXBElement<String> createIFMP2PProcessorEnrichmentTypeV1BatchFileId(String value) {
        return new JAXBElement<>(_IFMP2PProcessorEnrichmentTypeV1BatchFileId_QNAME, String.class, IFMP2PProcessorEnrichmentTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "partyId", scope = IFMP2PProcessorEnrichmentTypeV1 .class)
    public JAXBElement<String> createIFMP2PProcessorEnrichmentTypeV1PartyId(String value) {
        return new JAXBElement<>(_IFMP2PProcessorEnrichmentTypeV1PartyId_QNAME, String.class, IFMP2PProcessorEnrichmentTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "payeeAccountId", scope = IFMP2PProcessorEnrichmentTypeV1 .class)
    public JAXBElement<String> createIFMP2PProcessorEnrichmentTypeV1PayeeAccountId(String value) {
        return new JAXBElement<>(_IFMP2PProcessorEnrichmentTypeV1PayeeAccountId_QNAME, String.class, IFMP2PProcessorEnrichmentTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "responseCd", scope = IFMP2PProcessorEnrichmentTypeV1 .class)
    public JAXBElement<String> createIFMP2PProcessorEnrichmentTypeV1ResponseCd(String value) {
        return new JAXBElement<>(_IFMP2PProcessorEnrichmentTypeV1ResponseCd_QNAME, String.class, IFMP2PProcessorEnrichmentTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "responseReasonCd", scope = IFMP2PProcessorEnrichmentTypeV1 .class)
    public JAXBElement<String> createIFMP2PProcessorEnrichmentTypeV1ResponseReasonCd(String value) {
        return new JAXBElement<>(_IFMP2PProcessorEnrichmentTypeV1ResponseReasonCd_QNAME, String.class, IFMP2PProcessorEnrichmentTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "trxId", scope = IFMP2PProcessorEnrichmentTypeV1 .class)
    public JAXBElement<String> createIFMP2PProcessorEnrichmentTypeV1TrxId(String value) {
        return new JAXBElement<>(_IFMP2PProcessorEnrichmentTypeV1TrxId_QNAME, String.class, IFMP2PProcessorEnrichmentTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "httpHeaderFields", scope = IFMHTTPHeaderTypeV1 .class)
    public JAXBElement<String> createIFMHTTPHeaderTypeV1HttpHeaderFields(String value) {
        return new JAXBElement<>(_IFMHTTPHeaderTypeV1HttpHeaderFields_QNAME, String.class, IFMHTTPHeaderTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "headerUserAgent", scope = IFMOnlineSessionTypeV4 .class)
    public JAXBElement<String> createIFMOnlineSessionTypeV4HeaderUserAgent(String value) {
        return new JAXBElement<>(_IFMOnlineSessionTypeV4HeaderUserAgent_QNAME, String.class, IFMOnlineSessionTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMHTTPHeaderTypeV1 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMHTTPHeaderTypeV1 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "httpHeader", scope = IFMOnlineSessionTypeV4 .class)
    public JAXBElement<IFMHTTPHeaderTypeV1> createIFMOnlineSessionTypeV4HttpHeader(IFMHTTPHeaderTypeV1 value) {
        return new JAXBElement<>(_IFMOnlineSessionTypeV4HttpHeader_QNAME, IFMHTTPHeaderTypeV1 .class, IFMOnlineSessionTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "ipAddress", scope = IFMOnlineSessionTypeV4 .class)
    public JAXBElement<String> createIFMOnlineSessionTypeV4IpAddress(String value) {
        return new JAXBElement<>(_IFMOnlineSessionTypeV4IpAddress_QNAME, String.class, IFMOnlineSessionTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "loginName", scope = IFMOnlineSessionTypeV4 .class)
    public JAXBElement<String> createIFMOnlineSessionTypeV4LoginName(String value) {
        return new JAXBElement<>(_IFMOnlineSessionTypeV4LoginName_QNAME, String.class, IFMOnlineSessionTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "secondFactorAuthInd", scope = IFMOnlineSessionTypeV4 .class)
    public JAXBElement<Boolean> createIFMOnlineSessionTypeV4SecondFactorAuthInd(Boolean value) {
        return new JAXBElement<>(_IFMOnlineSessionTypeV4SecondFactorAuthInd_QNAME, Boolean.class, IFMOnlineSessionTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "startDateTime", scope = IFMOnlineSessionTypeV4 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMOnlineSessionTypeV4StartDateTime(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMOnlineSessionTypeV4StartDateTime_QNAME, XMLGregorianCalendar.class, IFMOnlineSessionTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "firstSeen", scope = IFMCalculatedOnlineDeviceIdentifiersTypeV1 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMCalculatedOnlineDeviceIdentifiersTypeV1FirstSeen(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMCalculatedOnlineDeviceIdentifiersTypeV1FirstSeen_QNAME, XMLGregorianCalendar.class, IFMCalculatedOnlineDeviceIdentifiersTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "idConfidence", scope = IFMCalculatedOnlineDeviceIdentifiersTypeV1 .class)
    public JAXBElement<BigDecimal> createIFMCalculatedOnlineDeviceIdentifiersTypeV1IdConfidence(BigDecimal value) {
        return new JAXBElement<>(_IFMCalculatedOnlineDeviceIdentifiersTypeV1IdConfidence_QNAME, BigDecimal.class, IFMCalculatedOnlineDeviceIdentifiersTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "lastEvent", scope = IFMCalculatedOnlineDeviceIdentifiersTypeV1 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMCalculatedOnlineDeviceIdentifiersTypeV1LastEvent(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMCalculatedOnlineDeviceIdentifiersTypeV1LastEvent_QNAME, XMLGregorianCalendar.class, IFMCalculatedOnlineDeviceIdentifiersTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "onlineDeviceId", scope = IFMCalculatedOnlineDeviceIdentifiersTypeV1 .class)
    public JAXBElement<String> createIFMCalculatedOnlineDeviceIdentifiersTypeV1OnlineDeviceId(String value) {
        return new JAXBElement<>(_IFMCalculatedOnlineDeviceIdentifiersTypeV1OnlineDeviceId_QNAME, String.class, IFMCalculatedOnlineDeviceIdentifiersTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "accountName", scope = IFMTrxAccountDataTypeV2 .class)
    public JAXBElement<String> createIFMTrxAccountDataTypeV2AccountName(String value) {
        return new JAXBElement<>(_IFMAccountReferenceTypeV4AccountName_QNAME, String.class, IFMTrxAccountDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "accountNumber", scope = IFMTrxAccountDataTypeV2 .class)
    public JAXBElement<String> createIFMTrxAccountDataTypeV2AccountNumber(String value) {
        return new JAXBElement<>(_IFMTrxAccountDataTypeV2AccountNumber_QNAME, String.class, IFMTrxAccountDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "accountType", scope = IFMTrxAccountDataTypeV2 .class)
    public JAXBElement<String> createIFMTrxAccountDataTypeV2AccountType(String value) {
        return new JAXBElement<>(_IFMAccountReferenceTypeV4AccountType_QNAME, String.class, IFMTrxAccountDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "availableBalance", scope = IFMTrxAccountDataTypeV2 .class)
    public JAXBElement<BigDecimal> createIFMTrxAccountDataTypeV2AvailableBalance(BigDecimal value) {
        return new JAXBElement<>(_IFMTrxAccountDataTypeV2AvailableBalance_QNAME, BigDecimal.class, IFMTrxAccountDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "branchCountryCd", scope = IFMTrxAccountDataTypeV2 .class)
    public JAXBElement<String> createIFMTrxAccountDataTypeV2BranchCountryCd(String value) {
        return new JAXBElement<>(_IFMTrxAccountDataTypeV2BranchCountryCd_QNAME, String.class, IFMTrxAccountDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "currencyCd", scope = IFMTrxAccountDataTypeV2 .class)
    public JAXBElement<String> createIFMTrxAccountDataTypeV2CurrencyCd(String value) {
        return new JAXBElement<>(_IFMTrxAccountDataTypeV2CurrencyCd_QNAME, String.class, IFMTrxAccountDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "adviceDeliveryAddress", scope = IFMRemittanceInformationTypeV2 .class)
    public JAXBElement<String> createIFMRemittanceInformationTypeV2AdviceDeliveryAddress(String value) {
        return new JAXBElement<>(_IFMRemittanceInformationTypeV2AdviceDeliveryAddress_QNAME, String.class, IFMRemittanceInformationTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "adviceDeliveryMethod", scope = IFMRemittanceInformationTypeV2 .class)
    public JAXBElement<String> createIFMRemittanceInformationTypeV2AdviceDeliveryMethod(String value) {
        return new JAXBElement<>(_IFMRemittanceInformationTypeV2AdviceDeliveryMethod_QNAME, String.class, IFMRemittanceInformationTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "adviceId", scope = IFMRemittanceInformationTypeV2 .class)
    public JAXBElement<String> createIFMRemittanceInformationTypeV2AdviceId(String value) {
        return new JAXBElement<>(_IFMRemittanceInformationTypeV2AdviceId_QNAME, String.class, IFMRemittanceInformationTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "remittanceInfo1", scope = IFMRemittanceInformationTypeV2 .class)
    public JAXBElement<String> createIFMRemittanceInformationTypeV2RemittanceInfo1(String value) {
        return new JAXBElement<>(_IFMRemittanceInformationTypeV2RemittanceInfo1_QNAME, String.class, IFMRemittanceInformationTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "remittanceInfo2", scope = IFMRemittanceInformationTypeV2 .class)
    public JAXBElement<String> createIFMRemittanceInformationTypeV2RemittanceInfo2(String value) {
        return new JAXBElement<>(_IFMRemittanceInformationTypeV2RemittanceInfo2_QNAME, String.class, IFMRemittanceInformationTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "remittanceInfo3", scope = IFMRemittanceInformationTypeV2 .class)
    public JAXBElement<String> createIFMRemittanceInformationTypeV2RemittanceInfo3(String value) {
        return new JAXBElement<>(_IFMRemittanceInformationTypeV2RemittanceInfo3_QNAME, String.class, IFMRemittanceInformationTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "remittanceInfo4", scope = IFMRemittanceInformationTypeV2 .class)
    public JAXBElement<String> createIFMRemittanceInformationTypeV2RemittanceInfo4(String value) {
        return new JAXBElement<>(_IFMRemittanceInformationTypeV2RemittanceInfo4_QNAME, String.class, IFMRemittanceInformationTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "remittanceInfo5", scope = IFMRemittanceInformationTypeV2 .class)
    public JAXBElement<String> createIFMRemittanceInformationTypeV2RemittanceInfo5(String value) {
        return new JAXBElement<>(_IFMRemittanceInformationTypeV2RemittanceInfo5_QNAME, String.class, IFMRemittanceInformationTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "apiID", scope = IFMOpenBankingAndTPPDataTypeV2 .class)
    public JAXBElement<String> createIFMOpenBankingAndTPPDataTypeV2ApiID(String value) {
        return new JAXBElement<>(_IFMOpenBankingAndTPPDataTypeV2ApiID_QNAME, String.class, IFMOpenBankingAndTPPDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "apiInvocationPurpose", scope = IFMOpenBankingAndTPPDataTypeV2 .class)
    public JAXBElement<String> createIFMOpenBankingAndTPPDataTypeV2ApiInvocationPurpose(String value) {
        return new JAXBElement<>(_IFMOpenBankingAndTPPDataTypeV2ApiInvocationPurpose_QNAME, String.class, IFMOpenBankingAndTPPDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "apiVersion", scope = IFMOpenBankingAndTPPDataTypeV2 .class)
    public JAXBElement<String> createIFMOpenBankingAndTPPDataTypeV2ApiVersion(String value) {
        return new JAXBElement<>(_IFMOpenBankingAndTPPDataTypeV2ApiVersion_QNAME, String.class, IFMOpenBankingAndTPPDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "invokingSystemName", scope = IFMOpenBankingAndTPPDataTypeV2 .class)
    public JAXBElement<String> createIFMOpenBankingAndTPPDataTypeV2InvokingSystemName(String value) {
        return new JAXBElement<>(_IFMOpenBankingAndTPPDataTypeV2InvokingSystemName_QNAME, String.class, IFMOpenBankingAndTPPDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "thirdPartyProviderAppID", scope = IFMOpenBankingAndTPPDataTypeV2 .class)
    public JAXBElement<String> createIFMOpenBankingAndTPPDataTypeV2ThirdPartyProviderAppID(String value) {
        return new JAXBElement<>(_IFMOpenBankingAndTPPDataTypeV2ThirdPartyProviderAppID_QNAME, String.class, IFMOpenBankingAndTPPDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "thirdPartyProviderAppVersion", scope = IFMOpenBankingAndTPPDataTypeV2 .class)
    public JAXBElement<String> createIFMOpenBankingAndTPPDataTypeV2ThirdPartyProviderAppVersion(String value) {
        return new JAXBElement<>(_IFMOpenBankingAndTPPDataTypeV2ThirdPartyProviderAppVersion_QNAME, String.class, IFMOpenBankingAndTPPDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "thirdPartyProviderEntitlementToken", scope = IFMOpenBankingAndTPPDataTypeV2 .class)
    public JAXBElement<String> createIFMOpenBankingAndTPPDataTypeV2ThirdPartyProviderEntitlementToken(String value) {
        return new JAXBElement<>(_IFMOpenBankingAndTPPDataTypeV2ThirdPartyProviderEntitlementToken_QNAME, String.class, IFMOpenBankingAndTPPDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "thirdPartyProviderRoutingNumber", scope = IFMOpenBankingAndTPPDataTypeV2 .class)
    public JAXBElement<String> createIFMOpenBankingAndTPPDataTypeV2ThirdPartyProviderRoutingNumber(String value) {
        return new JAXBElement<>(_IFMOpenBankingAndTPPDataTypeV2ThirdPartyProviderRoutingNumber_QNAME, String.class, IFMOpenBankingAndTPPDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "thirdPartyProviderFIROutingType", scope = IFMOpenBankingAndTPPDataTypeV2 .class)
    public JAXBElement<String> createIFMOpenBankingAndTPPDataTypeV2ThirdPartyProviderFIROutingType(String value) {
        return new JAXBElement<>(_IFMOpenBankingAndTPPDataTypeV2ThirdPartyProviderFIROutingType_QNAME, String.class, IFMOpenBankingAndTPPDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "thirdPartyProviderID", scope = IFMOpenBankingAndTPPDataTypeV2 .class)
    public JAXBElement<String> createIFMOpenBankingAndTPPDataTypeV2ThirdPartyProviderID(String value) {
        return new JAXBElement<>(_IFMOpenBankingAndTPPDataTypeV2ThirdPartyProviderID_QNAME, String.class, IFMOpenBankingAndTPPDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "thirdPartyProviderName", scope = IFMOpenBankingAndTPPDataTypeV2 .class)
    public JAXBElement<String> createIFMOpenBankingAndTPPDataTypeV2ThirdPartyProviderName(String value) {
        return new JAXBElement<>(_IFMOpenBankingAndTPPDataTypeV2ThirdPartyProviderName_QNAME, String.class, IFMOpenBankingAndTPPDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "adaptorResponseCode", scope = IFMWebDeviceTypeV1 .class)
    public JAXBElement<String> createIFMWebDeviceTypeV1AdaptorResponseCode(String value) {
        return new JAXBElement<>(_IFMWebDeviceTypeV1AdaptorResponseCode_QNAME, String.class, IFMWebDeviceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "browserAcceptLanguage", scope = IFMWebDeviceTypeV1 .class)
    public JAXBElement<String> createIFMWebDeviceTypeV1BrowserAcceptLanguage(String value) {
        return new JAXBElement<>(_IFMWebDeviceTypeV1BrowserAcceptLanguage_QNAME, String.class, IFMWebDeviceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cookiesEnabled", scope = IFMWebDeviceTypeV1 .class)
    public JAXBElement<Boolean> createIFMWebDeviceTypeV1CookiesEnabled(Boolean value) {
        return new JAXBElement<>(_IFMWebDeviceTypeV1CookiesEnabled_QNAME, Boolean.class, IFMWebDeviceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "dataCollectionResponseCd", scope = IFMWebDeviceTypeV1 .class)
    public JAXBElement<String> createIFMWebDeviceTypeV1DataCollectionResponseCd(String value) {
        return new JAXBElement<>(_IFMWebDeviceTypeV1DataCollectionResponseCd_QNAME, String.class, IFMWebDeviceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "deviceId", scope = IFMWebDeviceTypeV1 .class)
    public JAXBElement<String> createIFMWebDeviceTypeV1DeviceId(String value) {
        return new JAXBElement<>(_IFMMobileDeviceTypeV2DeviceId_QNAME, String.class, IFMWebDeviceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "flashDetected", scope = IFMWebDeviceTypeV1 .class)
    public JAXBElement<Boolean> createIFMWebDeviceTypeV1FlashDetected(Boolean value) {
        return new JAXBElement<>(_IFMWebDeviceTypeV1FlashDetected_QNAME, Boolean.class, IFMWebDeviceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "flashEnabled", scope = IFMWebDeviceTypeV1 .class)
    public JAXBElement<Boolean> createIFMWebDeviceTypeV1FlashEnabled(Boolean value) {
        return new JAXBElement<>(_IFMWebDeviceTypeV1FlashEnabled_QNAME, Boolean.class, IFMWebDeviceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "javaScriptEnabled", scope = IFMWebDeviceTypeV1 .class)
    public JAXBElement<Boolean> createIFMWebDeviceTypeV1JavaScriptEnabled(Boolean value) {
        return new JAXBElement<>(_IFMWebDeviceTypeV1JavaScriptEnabled_QNAME, Boolean.class, IFMWebDeviceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "javaScriptFonts", scope = IFMWebDeviceTypeV1 .class)
    public JAXBElement<String> createIFMWebDeviceTypeV1JavaScriptFonts(String value) {
        return new JAXBElement<>(_IFMWebDeviceTypeV1JavaScriptFonts_QNAME, String.class, IFMWebDeviceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "javascriptPlugins", scope = IFMWebDeviceTypeV1 .class)
    public JAXBElement<String> createIFMWebDeviceTypeV1JavascriptPlugins(String value) {
        return new JAXBElement<>(_IFMWebDeviceTypeV1JavascriptPlugins_QNAME, String.class, IFMWebDeviceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "javascriptOperatingSystem", scope = IFMWebDeviceTypeV1 .class)
    public JAXBElement<String> createIFMWebDeviceTypeV1JavascriptOperatingSystem(String value) {
        return new JAXBElement<>(_IFMWebDeviceTypeV1JavascriptOperatingSystem_QNAME, String.class, IFMWebDeviceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "activationDate", scope = IFMCardReferenceTypeV1 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMCardReferenceTypeV1ActivationDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMCardReferenceTypeV1ActivationDate_QNAME, XMLGregorianCalendar.class, IFMCardReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "atmLimit", scope = IFMCardReferenceTypeV1 .class)
    public JAXBElement<BigDecimal> createIFMCardReferenceTypeV1AtmLimit(BigDecimal value) {
        return new JAXBElement<>(_IFMCardReferenceTypeV1AtmLimit_QNAME, BigDecimal.class, IFMCardReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "authenticationCapability", scope = IFMCardReferenceTypeV1 .class)
    public JAXBElement<String> createIFMCardReferenceTypeV1AuthenticationCapability(String value) {
        return new JAXBElement<>(_IFMCardReferenceTypeV1AuthenticationCapability_QNAME, String.class, IFMCardReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "bin", scope = IFMCardReferenceTypeV1 .class)
    public JAXBElement<String> createIFMCardReferenceTypeV1Bin(String value) {
        return new JAXBElement<>(_IFMMerchantTransactionTypeV1Bin_QNAME, String.class, IFMCardReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "changeDate", scope = IFMCardReferenceTypeV1 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMCardReferenceTypeV1ChangeDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMCardReferenceTypeV1ChangeDate_QNAME, XMLGregorianCalendar.class, IFMCardReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "expirationDate", scope = IFMCardReferenceTypeV1 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMCardReferenceTypeV1ExpirationDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMCardReferenceTypeV1ExpirationDate_QNAME, XMLGregorianCalendar.class, IFMCardReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "iccInd", scope = IFMCardReferenceTypeV1 .class)
    public JAXBElement<Boolean> createIFMCardReferenceTypeV1IccInd(Boolean value) {
        return new JAXBElement<>(_IFMCardReferenceTypeV1IccInd_QNAME, Boolean.class, IFMCardReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isContactChipCard", scope = IFMCardReferenceTypeV1 .class)
    public JAXBElement<Boolean> createIFMCardReferenceTypeV1IsContactChipCard(Boolean value) {
        return new JAXBElement<>(_IFMCardReferenceTypeV1IsContactChipCard_QNAME, Boolean.class, IFMCardReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isContactlessChipCard", scope = IFMCardReferenceTypeV1 .class)
    public JAXBElement<Boolean> createIFMCardReferenceTypeV1IsContactlessChipCard(Boolean value) {
        return new JAXBElement<>(_IFMCardReferenceTypeV1IsContactlessChipCard_QNAME, Boolean.class, IFMCardReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isContactlessMagSimulationCard", scope = IFMCardReferenceTypeV1 .class)
    public JAXBElement<Boolean> createIFMCardReferenceTypeV1IsContactlessMagSimulationCard(Boolean value) {
        return new JAXBElement<>(_IFMCardReferenceTypeV1IsContactlessMagSimulationCard_QNAME, Boolean.class, IFMCardReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isEMVCDACard", scope = IFMCardReferenceTypeV1 .class)
    public JAXBElement<Boolean> createIFMCardReferenceTypeV1IsEMVCDACard(Boolean value) {
        return new JAXBElement<>(_IFMCardReferenceTypeV1IsEMVCDACard_QNAME, Boolean.class, IFMCardReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isEMVCard", scope = IFMCardReferenceTypeV1 .class)
    public JAXBElement<Boolean> createIFMCardReferenceTypeV1IsEMVCard(Boolean value) {
        return new JAXBElement<>(_IFMCardReferenceTypeV1IsEMVCard_QNAME, Boolean.class, IFMCardReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isMagStripeCard", scope = IFMCardReferenceTypeV1 .class)
    public JAXBElement<Boolean> createIFMCardReferenceTypeV1IsMagStripeCard(Boolean value) {
        return new JAXBElement<>(_IFMCardReferenceTypeV1IsMagStripeCard_QNAME, Boolean.class, IFMCardReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "issuedDate", scope = IFMCardReferenceTypeV1 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMCardReferenceTypeV1IssuedDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMCardReferenceTypeV1IssuedDate_QNAME, XMLGregorianCalendar.class, IFMCardReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "panCountryCd", scope = IFMCardReferenceTypeV1 .class)
    public JAXBElement<String> createIFMCardReferenceTypeV1PanCountryCd(String value) {
        return new JAXBElement<>(_IFMCardReferenceTypeV1PanCountryCd_QNAME, String.class, IFMCardReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "panForDisplay", scope = IFMCardReferenceTypeV1 .class)
    public JAXBElement<String> createIFMCardReferenceTypeV1PanForDisplay(String value) {
        return new JAXBElement<>(_IFMCardReferenceTypeV1PanForDisplay_QNAME, String.class, IFMCardReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "posLimit", scope = IFMCardReferenceTypeV1 .class)
    public JAXBElement<BigDecimal> createIFMCardReferenceTypeV1PosLimit(BigDecimal value) {
        return new JAXBElement<>(_IFMCardReferenceTypeV1PosLimit_QNAME, BigDecimal.class, IFMCardReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "status", scope = IFMCardReferenceTypeV1 .class)
    public JAXBElement<String> createIFMCardReferenceTypeV1Status(String value) {
        return new JAXBElement<>(_IFMAccountReferenceTypeV4Status_QNAME, String.class, IFMCardReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "type", scope = IFMCardReferenceTypeV1 .class)
    public JAXBElement<String> createIFMCardReferenceTypeV1Type(String value) {
        return new JAXBElement<>(_IFMCardReferenceTypeV1Type_QNAME, String.class, IFMCardReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "authenticationMatchInd", scope = IFMAuthenticationTypeV3 .class)
    public JAXBElement<Boolean> createIFMAuthenticationTypeV3AuthenticationMatchInd(Boolean value) {
        return new JAXBElement<>(_IFMAuthenticationTypeV3AuthenticationMatchInd_QNAME, Boolean.class, IFMAuthenticationTypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "authenticationCode", scope = IFMAuthenticationTypeV3 .class)
    public JAXBElement<String> createIFMAuthenticationTypeV3AuthenticationCode(String value) {
        return new JAXBElement<>(_IFMAuthenticationTypeV3AuthenticationCode_QNAME, String.class, IFMAuthenticationTypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "authenticationReturnCodeDescription", scope = IFMAuthenticationTypeV3 .class)
    public JAXBElement<String> createIFMAuthenticationTypeV3AuthenticationReturnCodeDescription(String value) {
        return new JAXBElement<>(_IFMAuthenticationTypeV3AuthenticationReturnCodeDescription_QNAME, String.class, IFMAuthenticationTypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "fraudsterDescription", scope = IFMAuthenticationTypeV3 .class)
    public JAXBElement<String> createIFMAuthenticationTypeV3FraudsterDescription(String value) {
        return new JAXBElement<>(_IFMAuthenticationTypeV3FraudsterDescription_QNAME, String.class, IFMAuthenticationTypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "acquiringInstitutionId", scope = IFMCardDeviceTypeV1 .class)
    public JAXBElement<String> createIFMCardDeviceTypeV1AcquiringInstitutionId(String value) {
        return new JAXBElement<>(_IFMCardDeviceTypeV1AcquiringInstitutionId_QNAME, String.class, IFMCardDeviceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "addressData", scope = IFMCardDeviceTypeV1 .class)
    public JAXBElement<IFMAddressTypeV2> createIFMCardDeviceTypeV1AddressData(IFMAddressTypeV2 value) {
        return new JAXBElement<>(_IFMPartyReferenceTypeV4AddressData_QNAME, IFMAddressTypeV2 .class, IFMCardDeviceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "branch", scope = IFMCardDeviceTypeV1 .class)
    public JAXBElement<String> createIFMCardDeviceTypeV1Branch(String value) {
        return new JAXBElement<>(_IFMCardDeviceTypeV1Branch_QNAME, String.class, IFMCardDeviceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cardAcceptorId", scope = IFMCardDeviceTypeV1 .class)
    public JAXBElement<String> createIFMCardDeviceTypeV1CardAcceptorId(String value) {
        return new JAXBElement<>(_IFMCardDeviceTypeV1CardAcceptorId_QNAME, String.class, IFMCardDeviceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isTerminalCardCaptureCapable", scope = IFMCardDeviceTypeV1 .class)
    public JAXBElement<Boolean> createIFMCardDeviceTypeV1IsTerminalCardCaptureCapable(Boolean value) {
        return new JAXBElement<>(_IFMCardDeviceTypeV1IsTerminalCardCaptureCapable_QNAME, Boolean.class, IFMCardDeviceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "merchantCategoryCd", scope = IFMCardDeviceTypeV1 .class)
    public JAXBElement<String> createIFMCardDeviceTypeV1MerchantCategoryCd(String value) {
        return new JAXBElement<>(_IFMCardDeviceTypeV1MerchantCategoryCd_QNAME, String.class, IFMCardDeviceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "nameLocation", scope = IFMCardDeviceTypeV1 .class)
    public JAXBElement<String> createIFMCardDeviceTypeV1NameLocation(String value) {
        return new JAXBElement<>(_IFMCardDeviceTypeV1NameLocation_QNAME, String.class, IFMCardDeviceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "networkId", scope = IFMCardDeviceTypeV1 .class)
    public JAXBElement<String> createIFMCardDeviceTypeV1NetworkId(String value) {
        return new JAXBElement<>(_IFMCardDeviceTypeV1NetworkId_QNAME, String.class, IFMCardDeviceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "onUsInd", scope = IFMCardDeviceTypeV1 .class)
    public JAXBElement<Boolean> createIFMCardDeviceTypeV1OnUsInd(Boolean value) {
        return new JAXBElement<>(_IFMCardDeviceTypeV1OnUsInd_QNAME, Boolean.class, IFMCardDeviceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "ownerName", scope = IFMCardDeviceTypeV1 .class)
    public JAXBElement<String> createIFMCardDeviceTypeV1OwnerName(String value) {
        return new JAXBElement<>(_IFMCardDeviceTypeV1OwnerName_QNAME, String.class, IFMCardDeviceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "panEntryCapability", scope = IFMCardDeviceTypeV1 .class)
    public JAXBElement<String> createIFMCardDeviceTypeV1PanEntryCapability(String value) {
        return new JAXBElement<>(_IFMCardDeviceTypeV1PanEntryCapability_QNAME, String.class, IFMCardDeviceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "panEntryModeCd", scope = IFMCardDeviceTypeV1 .class)
    public JAXBElement<String> createIFMCardDeviceTypeV1PanEntryModeCd(String value) {
        return new JAXBElement<>(_IFMCardDeviceTypeV1PanEntryModeCd_QNAME, String.class, IFMCardDeviceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "posTerminalAttendanceCd", scope = IFMCardDeviceTypeV1 .class)
    public JAXBElement<String> createIFMCardDeviceTypeV1PosTerminalAttendanceCd(String value) {
        return new JAXBElement<>(_IFMCardDeviceTypeV1PosTerminalAttendanceCd_QNAME, String.class, IFMCardDeviceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "posTerminalIndicatorCd", scope = IFMCardDeviceTypeV1 .class)
    public JAXBElement<String> createIFMCardDeviceTypeV1PosTerminalIndicatorCd(String value) {
        return new JAXBElement<>(_IFMCardDeviceTypeV1PosTerminalIndicatorCd_QNAME, String.class, IFMCardDeviceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "terminalCapabilities", scope = IFMCardDeviceTypeV1 .class)
    public JAXBElement<String> createIFMCardDeviceTypeV1TerminalCapabilities(String value) {
        return new JAXBElement<>(_IFMCardDeviceTypeV1TerminalCapabilities_QNAME, String.class, IFMCardDeviceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "terminalId", scope = IFMCardDeviceTypeV1 .class)
    public JAXBElement<String> createIFMCardDeviceTypeV1TerminalId(String value) {
        return new JAXBElement<>(_IFMCardDeviceTypeV1TerminalId_QNAME, String.class, IFMCardDeviceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "terminalTypeCd", scope = IFMCardDeviceTypeV1 .class)
    public JAXBElement<String> createIFMCardDeviceTypeV1TerminalTypeCd(String value) {
        return new JAXBElement<>(_IFMCardDeviceTypeV1TerminalTypeCd_QNAME, String.class, IFMCardDeviceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "transactionCategoryCd", scope = IFMCardDeviceTypeV1 .class)
    public JAXBElement<String> createIFMCardDeviceTypeV1TransactionCategoryCd(String value) {
        return new JAXBElement<>(_IFMCardDeviceTypeV1TransactionCategoryCd_QNAME, String.class, IFMCardDeviceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "RFPAmountAsEntered", scope = IFMAmountTypeV3 .class)
    public JAXBElement<BigDecimal> createIFMAmountTypeV3RFPAmountAsEntered(BigDecimal value) {
        return new JAXBElement<>(_IFMAmountTypeV3RFPAmountAsEntered_QNAME, BigDecimal.class, IFMAmountTypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "RFPAmountCurrencyCd", scope = IFMAmountTypeV3 .class)
    public JAXBElement<String> createIFMAmountTypeV3RFPAmountCurrencyCd(String value) {
        return new JAXBElement<>(_IFMAmountTypeV3RFPAmountCurrencyCd_QNAME, String.class, IFMAmountTypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "RFPAmountNormalizedCurrency", scope = IFMAmountTypeV3 .class)
    public JAXBElement<BigDecimal> createIFMAmountTypeV3RFPAmountNormalizedCurrency(BigDecimal value) {
        return new JAXBElement<>(_IFMAmountTypeV3RFPAmountNormalizedCurrency_QNAME, BigDecimal.class, IFMAmountTypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "accountAmount", scope = IFMAmountTypeV3 .class)
    public JAXBElement<BigDecimal> createIFMAmountTypeV3AccountAmount(BigDecimal value) {
        return new JAXBElement<>(_IFMAmountTypeV3AccountAmount_QNAME, BigDecimal.class, IFMAmountTypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "normalizedAmount", scope = IFMAmountTypeV3 .class)
    public JAXBElement<BigDecimal> createIFMAmountTypeV3NormalizedAmount(BigDecimal value) {
        return new JAXBElement<>(_IFMAmountTypeV3NormalizedAmount_QNAME, BigDecimal.class, IFMAmountTypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "oppAccountAmount", scope = IFMAmountTypeV3 .class)
    public JAXBElement<BigDecimal> createIFMAmountTypeV3OppAccountAmount(BigDecimal value) {
        return new JAXBElement<>(_IFMAmountTypeV3OppAccountAmount_QNAME, BigDecimal.class, IFMAmountTypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "originalAmount", scope = IFMAmountTypeV3 .class)
    public JAXBElement<BigDecimal> createIFMAmountTypeV3OriginalAmount(BigDecimal value) {
        return new JAXBElement<>(_IFMAmountTypeV3OriginalAmount_QNAME, BigDecimal.class, IFMAmountTypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "transactionActionCd", scope = IFMVersionDataTypeV1 .class)
    public JAXBElement<String> createIFMVersionDataTypeV1TransactionActionCd(String value) {
        return new JAXBElement<>(_IFMVersionDataTypeV1TransactionActionCd_QNAME, String.class, IFMVersionDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "transactionStatusCd", scope = IFMVersionDataTypeV1 .class)
    public JAXBElement<String> createIFMVersionDataTypeV1TransactionStatusCd(String value) {
        return new JAXBElement<>(_IFMVersionDataTypeV1TransactionStatusCd_QNAME, String.class, IFMVersionDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "transactionVersionDescription", scope = IFMVersionDataTypeV1 .class)
    public JAXBElement<String> createIFMVersionDataTypeV1TransactionVersionDescription(String value) {
        return new JAXBElement<>(_IFMVersionDataTypeV1TransactionVersionDescription_QNAME, String.class, IFMVersionDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "method1", scope = IFMIdentificationTypeV1 .class)
    public JAXBElement<String> createIFMIdentificationTypeV1Method1(String value) {
        return new JAXBElement<>(_IFMIdentificationTypeV1Method1_QNAME, String.class, IFMIdentificationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "method1Detail", scope = IFMIdentificationTypeV1 .class)
    public JAXBElement<String> createIFMIdentificationTypeV1Method1Detail(String value) {
        return new JAXBElement<>(_IFMIdentificationTypeV1Method1Detail_QNAME, String.class, IFMIdentificationTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "endorsementDate", scope = IFMTrxReturnDataTypeV2 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMTrxReturnDataTypeV2EndorsementDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMTrxReturnDataTypeV2EndorsementDate_QNAME, XMLGregorianCalendar.class, IFMTrxReturnDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isReturnDepositEligible", scope = IFMTrxReturnDataTypeV2 .class)
    public JAXBElement<Boolean> createIFMTrxReturnDataTypeV2IsReturnDepositEligible(Boolean value) {
        return new JAXBElement<>(_IFMTrxReturnDataTypeV2IsReturnDepositEligible_QNAME, Boolean.class, IFMTrxReturnDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "originalTrxId", scope = IFMTrxReturnDataTypeV2 .class)
    public JAXBElement<String> createIFMTrxReturnDataTypeV2OriginalTrxId(String value) {
        return new JAXBElement<>(_IFMTrxReturnDataTypeV2OriginalTrxId_QNAME, String.class, IFMTrxReturnDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "returnCount", scope = IFMTrxReturnDataTypeV2 .class)
    public JAXBElement<Integer> createIFMTrxReturnDataTypeV2ReturnCount(Integer value) {
        return new JAXBElement<>(_IFMTrxReturnDataTypeV2ReturnCount_QNAME, Integer.class, IFMTrxReturnDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "returnReasonStandardCd", scope = IFMTrxReturnDataTypeV2 .class)
    public JAXBElement<String> createIFMTrxReturnDataTypeV2ReturnReasonStandardCd(String value) {
        return new JAXBElement<>(_IFMTrxReturnDataTypeV2ReturnReasonStandardCd_QNAME, String.class, IFMTrxReturnDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "returnReasonCode", scope = IFMTrxReturnDataTypeV2 .class)
    public JAXBElement<String> createIFMTrxReturnDataTypeV2ReturnReasonCode(String value) {
        return new JAXBElement<>(_IFMTrxReturnDataTypeV2ReturnReasonCode_QNAME, String.class, IFMTrxReturnDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "returnReasonRemarks", scope = IFMTrxReturnDataTypeV2 .class)
    public JAXBElement<String> createIFMTrxReturnDataTypeV2ReturnReasonRemarks(String value) {
        return new JAXBElement<>(_IFMTrxReturnDataTypeV2ReturnReasonRemarks_QNAME, String.class, IFMTrxReturnDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "dataCompletenessLevel", scope = IFMRejectDataTypeV2 .class)
    public JAXBElement<Integer> createIFMRejectDataTypeV2DataCompletenessLevel(Integer value) {
        return new JAXBElement<>(_IFMRejectDataTypeV2DataCompletenessLevel_QNAME, Integer.class, IFMRejectDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "rejectedNarrative", scope = IFMRejectDataTypeV2 .class)
    public JAXBElement<String> createIFMRejectDataTypeV2RejectedNarrative(String value) {
        return new JAXBElement<>(_IFMRejectDataTypeV2RejectedNarrative_QNAME, String.class, IFMRejectDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "rejectedDate", scope = IFMRejectDataTypeV2 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMRejectDataTypeV2RejectedDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMRejectDataTypeV2RejectedDate_QNAME, XMLGregorianCalendar.class, IFMRejectDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "rejectedTransactionInd", scope = IFMRejectDataTypeV2 .class)
    public JAXBElement<Boolean> createIFMRejectDataTypeV2RejectedTransactionInd(Boolean value) {
        return new JAXBElement<>(_IFMRejectDataTypeV2RejectedTransactionInd_QNAME, Boolean.class, IFMRejectDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "rejectedTypeCd", scope = IFMRejectDataTypeV2 .class)
    public JAXBElement<String> createIFMRejectDataTypeV2RejectedTypeCd(String value) {
        return new JAXBElement<>(_IFMRejectDataTypeV2RejectedTypeCd_QNAME, String.class, IFMRejectDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "alias", scope = IFMP2PPayorTypeV1 .class)
    public JAXBElement<String> createIFMP2PPayorTypeV1Alias(String value) {
        return new JAXBElement<>(_IFMP2PPayorTypeV1Alias_QNAME, String.class, IFMP2PPayorTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "aliasType", scope = IFMP2PPayorTypeV1 .class)
    public JAXBElement<Integer> createIFMP2PPayorTypeV1AliasType(Integer value) {
        return new JAXBElement<>(_IFMP2PPayorTypeV1AliasType_QNAME, Integer.class, IFMP2PPayorTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "bankToBankInfo", scope = IFMWirePayeeTypeV2 .class)
    public JAXBElement<String> createIFMWirePayeeTypeV2BankToBankInfo(String value) {
        return new JAXBElement<>(_IFMWirePayeeTypeV2BankToBankInfo_QNAME, String.class, IFMWirePayeeTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "creditBankInfo", scope = IFMWirePayeeTypeV2 .class)
    public JAXBElement<String> createIFMWirePayeeTypeV2CreditBankInfo(String value) {
        return new JAXBElement<>(_IFMWirePayeeTypeV2CreditBankInfo_QNAME, String.class, IFMWirePayeeTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "intermediaryBankRoutingNumber", scope = IFMWirePayeeTypeV2 .class)
    public JAXBElement<String> createIFMWirePayeeTypeV2IntermediaryBankRoutingNumber(String value) {
        return new JAXBElement<>(_IFMWirePayeeTypeV2IntermediaryBankRoutingNumber_QNAME, String.class, IFMWirePayeeTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "intermediaryBankRoutingTypeCd", scope = IFMWirePayeeTypeV2 .class)
    public JAXBElement<String> createIFMWirePayeeTypeV2IntermediaryBankRoutingTypeCd(String value) {
        return new JAXBElement<>(_IFMWirePayeeTypeV2IntermediaryBankRoutingTypeCd_QNAME, String.class, IFMWirePayeeTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "originatorToBeneficiaryInfo", scope = IFMWirePayeeTypeV2 .class)
    public JAXBElement<String> createIFMWirePayeeTypeV2OriginatorToBeneficiaryInfo(String value) {
        return new JAXBElement<>(_IFMWirePayeeTypeV2OriginatorToBeneficiaryInfo_QNAME, String.class, IFMWirePayeeTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "wirePayeeAddress", scope = IFMWirePayeeTypeV2 .class)
    public JAXBElement<String> createIFMWirePayeeTypeV2WirePayeeAddress(String value) {
        return new JAXBElement<>(_IFMWirePayeeTypeV2WirePayeeAddress_QNAME, String.class, IFMWirePayeeTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "applicationInterchangeProfile", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<String> createIFMCardTransactionTypeV1ApplicationInterchangeProfile(String value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1ApplicationInterchangeProfile_QNAME, String.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "applicationTransactionCounter", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<Integer> createIFMCardTransactionTypeV1ApplicationTransactionCounter(Integer value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1ApplicationTransactionCounter_QNAME, Integer.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "applicationVersionNumber", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<Integer> createIFMCardTransactionTypeV1ApplicationVersionNumber(Integer value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1ApplicationVersionNumber_QNAME, Integer.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "authenticationMethodUsed", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<String> createIFMCardTransactionTypeV1AuthenticationMethodUsed(String value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1AuthenticationMethodUsed_QNAME, String.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "authorizationDecisionCd", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<String> createIFMCardTransactionTypeV1AuthorizationDecisionCd(String value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1AuthorizationDecisionCd_QNAME, String.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "authorizationResponseCd", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<String> createIFMCardTransactionTypeV1AuthorizationResponseCd(String value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1AuthorizationResponseCd_QNAME, String.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cardholderVerificationMethodList", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<String> createIFMCardTransactionTypeV1CardholderVerificationMethodList(String value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1CardholderVerificationMethodList_QNAME, String.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cvmCd", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<Integer> createIFMCardTransactionTypeV1CvmCd(Integer value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1CvmCd_QNAME, Integer.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cvmConditionCd", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<Integer> createIFMCardTransactionTypeV1CvmConditionCd(Integer value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1CvmConditionCd_QNAME, Integer.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cvmResultsCd", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<Integer> createIFMCardTransactionTypeV1CvmResultsCd(Integer value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1CvmResultsCd_QNAME, Integer.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "feeAmountInOriginalCurrency", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<BigDecimal> createIFMCardTransactionTypeV1FeeAmountInOriginalCurrency(BigDecimal value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1FeeAmountInOriginalCurrency_QNAME, BigDecimal.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "feeAmtInNormalizedCurrency", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<BigDecimal> createIFMCardTransactionTypeV1FeeAmtInNormalizedCurrency(BigDecimal value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1FeeAmtInNormalizedCurrency_QNAME, BigDecimal.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isContactlessCardContactedTransaction", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<Boolean> createIFMCardTransactionTypeV1IsContactlessCardContactedTransaction(Boolean value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1IsContactlessCardContactedTransaction_QNAME, Boolean.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isSingleUsePANTransaction", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<Boolean> createIFMCardTransactionTypeV1IsSingleUsePANTransaction(Boolean value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1IsSingleUsePANTransaction_QNAME, Boolean.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "memberId", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<String> createIFMCardTransactionTypeV1MemberId(String value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1MemberId_QNAME, String.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "messagePurpose", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<String> createIFMCardTransactionTypeV1MessagePurpose(String value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1MessagePurpose_QNAME, String.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "messageType", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<String> createIFMCardTransactionTypeV1MessageType(String value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1MessageType_QNAME, String.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "pinUpdateDate", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMCardTransactionTypeV1PinUpdateDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1PinUpdateDate_QNAME, XMLGregorianCalendar.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "processingIndicatorCd", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<String> createIFMCardTransactionTypeV1ProcessingIndicatorCd(String value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1ProcessingIndicatorCd_QNAME, String.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "recurringPaymentIndicator", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<String> createIFMCardTransactionTypeV1RecurringPaymentIndicator(String value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1RecurringPaymentIndicator_QNAME, String.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "recurringTransactionResults", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<Integer> createIFMCardTransactionTypeV1RecurringTransactionResults(Integer value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1RecurringTransactionResults_QNAME, Integer.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "terminalVerificationResults", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<String> createIFMCardTransactionTypeV1TerminalVerificationResults(String value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1TerminalVerificationResults_QNAME, String.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "track1Name", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<String> createIFMCardTransactionTypeV1Track1Name(String value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1Track1Name_QNAME, String.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "track2EquivalentData", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<String> createIFMCardTransactionTypeV1Track2EquivalentData(String value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1Track2EquivalentData_QNAME, String.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "track1_2_Indicator", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<String> createIFMCardTransactionTypeV1Track12Indicator(String value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1Track12Indicator_QNAME, String.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "transactionSequenceCounter", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<String> createIFMCardTransactionTypeV1TransactionSequenceCounter(String value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1TransactionSequenceCounter_QNAME, String.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "transactionIdEMVTransactionCd", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<Integer> createIFMCardTransactionTypeV1TransactionIdEMVTransactionCd(Integer value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1TransactionIdEMVTransactionCd_QNAME, Integer.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "unstructuredEMVData", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<String> createIFMCardTransactionTypeV1UnstructuredEMVData(String value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1UnstructuredEMVData_QNAME, String.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "verificationCd", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<String> createIFMCardTransactionTypeV1VerificationCd(String value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1VerificationCd_QNAME, String.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "verificationPresence", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<String> createIFMCardTransactionTypeV1VerificationPresence(String value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1VerificationPresence_QNAME, String.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "verificationTypeCd", scope = IFMCardTransactionTypeV1 .class)
    public JAXBElement<String> createIFMCardTransactionTypeV1VerificationTypeCd(String value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1VerificationTypeCd_QNAME, String.class, IFMCardTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "stream1", scope = IFMDataStreamsDataTypeV1 .class)
    public JAXBElement<String> createIFMDataStreamsDataTypeV1Stream1(String value) {
        return new JAXBElement<>(_IFMDataStreamsDataTypeV1Stream1_QNAME, String.class, IFMDataStreamsDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "stream2", scope = IFMDataStreamsDataTypeV1 .class)
    public JAXBElement<String> createIFMDataStreamsDataTypeV1Stream2(String value) {
        return new JAXBElement<>(_IFMDataStreamsDataTypeV1Stream2_QNAME, String.class, IFMDataStreamsDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "stream3", scope = IFMDataStreamsDataTypeV1 .class)
    public JAXBElement<String> createIFMDataStreamsDataTypeV1Stream3(String value) {
        return new JAXBElement<>(_IFMDataStreamsDataTypeV1Stream3_QNAME, String.class, IFMDataStreamsDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "stream4", scope = IFMDataStreamsDataTypeV1 .class)
    public JAXBElement<String> createIFMDataStreamsDataTypeV1Stream4(String value) {
        return new JAXBElement<>(_IFMDataStreamsDataTypeV1Stream4_QNAME, String.class, IFMDataStreamsDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "stream5", scope = IFMDataStreamsDataTypeV1 .class)
    public JAXBElement<String> createIFMDataStreamsDataTypeV1Stream5(String value) {
        return new JAXBElement<>(_IFMDataStreamsDataTypeV1Stream5_QNAME, String.class, IFMDataStreamsDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "stream6", scope = IFMDataStreamsDataTypeV1 .class)
    public JAXBElement<String> createIFMDataStreamsDataTypeV1Stream6(String value) {
        return new JAXBElement<>(_IFMDataStreamsDataTypeV1Stream6_QNAME, String.class, IFMDataStreamsDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "stream7", scope = IFMDataStreamsDataTypeV1 .class)
    public JAXBElement<String> createIFMDataStreamsDataTypeV1Stream7(String value) {
        return new JAXBElement<>(_IFMDataStreamsDataTypeV1Stream7_QNAME, String.class, IFMDataStreamsDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "stream8", scope = IFMDataStreamsDataTypeV1 .class)
    public JAXBElement<String> createIFMDataStreamsDataTypeV1Stream8(String value) {
        return new JAXBElement<>(_IFMDataStreamsDataTypeV1Stream8_QNAME, String.class, IFMDataStreamsDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "stream9", scope = IFMDataStreamsDataTypeV1 .class)
    public JAXBElement<String> createIFMDataStreamsDataTypeV1Stream9(String value) {
        return new JAXBElement<>(_IFMDataStreamsDataTypeV1Stream9_QNAME, String.class, IFMDataStreamsDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cb1", scope = IFMCustomDataTypeV2 .class)
    public JAXBElement<Boolean> createIFMCustomDataTypeV2Cb1(Boolean value) {
        return new JAXBElement<>(_IFMCustomDataTypeV2Cb1_QNAME, Boolean.class, IFMCustomDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cb10", scope = IFMCustomDataTypeV2 .class)
    public JAXBElement<Boolean> createIFMCustomDataTypeV2Cb10(Boolean value) {
        return new JAXBElement<>(_IFMCustomDataTypeV2Cb10_QNAME, Boolean.class, IFMCustomDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cb11", scope = IFMCustomDataTypeV2 .class)
    public JAXBElement<Boolean> createIFMCustomDataTypeV2Cb11(Boolean value) {
        return new JAXBElement<>(_IFMCustomDataTypeV2Cb11_QNAME, Boolean.class, IFMCustomDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cb12", scope = IFMCustomDataTypeV2 .class)
    public JAXBElement<Boolean> createIFMCustomDataTypeV2Cb12(Boolean value) {
        return new JAXBElement<>(_IFMCustomDataTypeV2Cb12_QNAME, Boolean.class, IFMCustomDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cb13", scope = IFMCustomDataTypeV2 .class)
    public JAXBElement<Boolean> createIFMCustomDataTypeV2Cb13(Boolean value) {
        return new JAXBElement<>(_IFMCustomDataTypeV2Cb13_QNAME, Boolean.class, IFMCustomDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "POBox", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1POBox(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1POBox_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "addressLine1", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1AddressLine1(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1AddressLine1_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "addressLine2", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1AddressLine2(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1AddressLine2_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "addressLine3", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1AddressLine3(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1AddressLine3_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "branchKey", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1BranchKey(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1BranchKey_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "city", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1City(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1City_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "classificationCode", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1ClassificationCode(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1ClassificationCode_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "classificationName", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1ClassificationName(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1ClassificationName_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "countryCd", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1CountryCd(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1CountryCd_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "departmentCode", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1DepartmentCode(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1DepartmentCode_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "departmentName", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1DepartmentName(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1DepartmentName_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "email", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1Email(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1Email_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "firstName", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1FirstName(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1FirstName_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "hireDate", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMTrxEmployeeDataTypeV1HireDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1HireDate_QNAME, XMLGregorianCalendar.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "lastName", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1LastName(String value) {
        return new JAXBElement<>(_IFMPartyReferenceTypeV4LastName_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "maidenName", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1MaidenName(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1MaidenName_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "managerId", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1ManagerId(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1ManagerId_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "middleName", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1MiddleName(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1MiddleName_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "mobilePhone", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1MobilePhone(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1MobilePhone_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "name", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1Name(String value) {
        return new JAXBElement<>(_FFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleTypeName_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "partyKey", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1PartyKey(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1PartyKey_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "phone1", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1Phone1(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1Phone1_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "phone2", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1Phone2(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1Phone2_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "phone3", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1Phone3(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1Phone3_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "positionStartDate", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMTrxEmployeeDataTypeV1PositionStartDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1PositionStartDate_QNAME, XMLGregorianCalendar.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "secondaryManagerId", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1SecondaryManagerId(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1SecondaryManagerId_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "state", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1State(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1State_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "statusCode", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1StatusCode(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1StatusCode_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "statusDescription", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1StatusDescription(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1StatusDescription_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "title", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1Title(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1Title_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "userName", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1UserName(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1UserName_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "zipPostCode", scope = IFMTrxEmployeeDataTypeV1 .class)
    public JAXBElement<String> createIFMTrxEmployeeDataTypeV1ZipPostCode(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1ZipPostCode_QNAME, String.class, IFMTrxEmployeeDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "actimizeInputFileName", scope = IFMBaseTransactionATypeV5 .class)
    public JAXBElement<String> createIFMBaseTransactionATypeV5ActimizeInputFileName(String value) {
        return new JAXBElement<>(_IFMBaseTransactionATypeV5ActimizeInputFileName_QNAME, String.class, IFMBaseTransactionATypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "actionInitiatorCd", scope = IFMBaseTransactionATypeV5 .class)
    public JAXBElement<String> createIFMBaseTransactionATypeV5ActionInitiatorCd(String value) {
        return new JAXBElement<>(_IFMBaseTransactionATypeV5ActionInitiatorCd_QNAME, String.class, IFMBaseTransactionATypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "branchKey", scope = IFMBaseTransactionATypeV5 .class)
    public JAXBElement<String> createIFMBaseTransactionATypeV5BranchKey(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1BranchKey_QNAME, String.class, IFMBaseTransactionATypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cardKey", scope = IFMBaseTransactionATypeV5 .class)
    public JAXBElement<String> createIFMBaseTransactionATypeV5CardKey(String value) {
        return new JAXBElement<>(_IFMBaseTransactionATypeV5CardKey_QNAME, String.class, IFMBaseTransactionATypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "channel", scope = IFMBaseTransactionATypeV5 .class)
    public JAXBElement<String> createIFMBaseTransactionATypeV5Channel(String value) {
        return new JAXBElement<>(_IFMBaseTransactionATypeV5Channel_QNAME, String.class, IFMBaseTransactionATypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "dataSetId", scope = IFMBaseTransactionATypeV5 .class)
    public JAXBElement<String> createIFMBaseTransactionATypeV5DataSetId(String value) {
        return new JAXBElement<>(_IFMBaseTransactionATypeV5DataSetId_QNAME, String.class, IFMBaseTransactionATypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "employeeKey", scope = IFMBaseTransactionATypeV5 .class)
    public JAXBElement<String> createIFMBaseTransactionATypeV5EmployeeKey(String value) {
        return new JAXBElement<>(_IFMBaseTransactionATypeV5EmployeeKey_QNAME, String.class, IFMBaseTransactionATypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "executingTerminalId", scope = IFMBaseTransactionATypeV5 .class)
    public JAXBElement<String> createIFMBaseTransactionATypeV5ExecutingTerminalId(String value) {
        return new JAXBElement<>(_IFMBaseTransactionATypeV5ExecutingTerminalId_QNAME, String.class, IFMBaseTransactionATypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "executingUserId", scope = IFMBaseTransactionATypeV5 .class)
    public JAXBElement<String> createIFMBaseTransactionATypeV5ExecutingUserId(String value) {
        return new JAXBElement<>(_IFMBaseTransactionATypeV5ExecutingUserId_QNAME, String.class, IFMBaseTransactionATypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isOpenBankingGatewayTransaction", scope = IFMBaseTransactionATypeV5 .class)
    public JAXBElement<Boolean> createIFMBaseTransactionATypeV5IsOpenBankingGatewayTransaction(Boolean value) {
        return new JAXBElement<>(_IFMBaseTransactionATypeV5IsOpenBankingGatewayTransaction_QNAME, Boolean.class, IFMBaseTransactionATypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "messageCreationDateTime", scope = IFMBaseTransactionATypeV5 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMBaseTransactionATypeV5MessageCreationDateTime(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMBaseTransactionATypeV5MessageCreationDateTime_QNAME, XMLGregorianCalendar.class, IFMBaseTransactionATypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "partyKey", scope = IFMBaseTransactionATypeV5 .class)
    public JAXBElement<String> createIFMBaseTransactionATypeV5PartyKey(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1PartyKey_QNAME, String.class, IFMBaseTransactionATypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "productBrand", scope = IFMBaseTransactionATypeV5 .class)
    public JAXBElement<String> createIFMBaseTransactionATypeV5ProductBrand(String value) {
        return new JAXBElement<>(_IFMBaseTransactionATypeV5ProductBrand_QNAME, String.class, IFMBaseTransactionATypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "resendDueToFailureInd", scope = IFMBaseTransactionATypeV5 .class)
    public JAXBElement<Boolean> createIFMBaseTransactionATypeV5ResendDueToFailureInd(Boolean value) {
        return new JAXBElement<>(_IFMBaseTransactionATypeV5ResendDueToFailureInd_QNAME, Boolean.class, IFMBaseTransactionATypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "sessionKey", scope = IFMBaseTransactionATypeV5 .class)
    public JAXBElement<String> createIFMBaseTransactionATypeV5SessionKey(String value) {
        return new JAXBElement<>(_IFMBaseTransactionATypeV5SessionKey_QNAME, String.class, IFMBaseTransactionATypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "sourceCd", scope = IFMBaseTransactionATypeV5 .class)
    public JAXBElement<String> createIFMBaseTransactionATypeV5SourceCd(String value) {
        return new JAXBElement<>(_IFMBaseTransactionATypeV5SourceCd_QNAME, String.class, IFMBaseTransactionATypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "tenantId", scope = IFMBaseTransactionATypeV5 .class)
    public JAXBElement<String> createIFMBaseTransactionATypeV5TenantId(String value) {
        return new JAXBElement<>(_IFMBaseTransactionATypeV5TenantId_QNAME, String.class, IFMBaseTransactionATypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "transactionDateTime", scope = IFMBaseTransactionATypeV5 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMBaseTransactionATypeV5TransactionDateTime(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMBaseTransactionATypeV5TransactionDateTime_QNAME, XMLGregorianCalendar.class, IFMBaseTransactionATypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "transactionNormalizedDateTime", scope = IFMBaseTransactionATypeV5 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMBaseTransactionATypeV5TransactionNormalizedDateTime(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMBaseTransactionATypeV5TransactionNormalizedDateTime_QNAME, XMLGregorianCalendar.class, IFMBaseTransactionATypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "transactionReference", scope = IFMBaseTransactionATypeV5 .class)
    public JAXBElement<String> createIFMBaseTransactionATypeV5TransactionReference(String value) {
        return new JAXBElement<>(_IFMBaseTransactionATypeV5TransactionReference_QNAME, String.class, IFMBaseTransactionATypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "transactionSendingSystemCd", scope = IFMBaseTransactionATypeV5 .class)
    public JAXBElement<String> createIFMBaseTransactionATypeV5TransactionSendingSystemCd(String value) {
        return new JAXBElement<>(_IFMBaseTransactionATypeV5TransactionSendingSystemCd_QNAME, String.class, IFMBaseTransactionATypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "transferApprovingUserId", scope = IFMBaseTransactionATypeV5 .class)
    public JAXBElement<String> createIFMBaseTransactionATypeV5TransferApprovingUserId(String value) {
        return new JAXBElement<>(_IFMBaseTransactionATypeV5TransferApprovingUserId_QNAME, String.class, IFMBaseTransactionATypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "userId", scope = IFMBaseTransactionATypeV5 .class)
    public JAXBElement<String> createIFMBaseTransactionATypeV5UserId(String value) {
        return new JAXBElement<>(_IFMBaseTransactionATypeV5UserId_QNAME, String.class, IFMBaseTransactionATypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "creditItemCount", scope = IFMDepositMetadataV2 .class)
    public JAXBElement<Integer> createIFMDepositMetadataV2CreditItemCount(Integer value) {
        return new JAXBElement<>(_IFMDepositMetadataV2CreditItemCount_QNAME, Integer.class, IFMDepositMetadataV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "netNormalizedAmount", scope = IFMDepositMetadataV2 .class)
    public JAXBElement<BigDecimal> createIFMDepositMetadataV2NetNormalizedAmount(BigDecimal value) {
        return new JAXBElement<>(_IFMDepositMetadataV2NetNormalizedAmount_QNAME, BigDecimal.class, IFMDepositMetadataV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "totalCreditsCashNormalizedAmount", scope = IFMDepositMetadataV2 .class)
    public JAXBElement<BigDecimal> createIFMDepositMetadataV2TotalCreditsCashNormalizedAmount(BigDecimal value) {
        return new JAXBElement<>(_IFMDepositMetadataV2TotalCreditsCashNormalizedAmount_QNAME, BigDecimal.class, IFMDepositMetadataV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "totalCreditItemNormalizedAmount", scope = IFMDepositMetadataV2 .class)
    public JAXBElement<BigDecimal> createIFMDepositMetadataV2TotalCreditItemNormalizedAmount(BigDecimal value) {
        return new JAXBElement<>(_IFMDepositMetadataV2TotalCreditItemNormalizedAmount_QNAME, BigDecimal.class, IFMDepositMetadataV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "totalDebitCashNormalizedAmount", scope = IFMDepositMetadataV2 .class)
    public JAXBElement<BigDecimal> createIFMDepositMetadataV2TotalDebitCashNormalizedAmount(BigDecimal value) {
        return new JAXBElement<>(_IFMDepositMetadataV2TotalDebitCashNormalizedAmount_QNAME, BigDecimal.class, IFMDepositMetadataV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "clearingSystemReference", scope = IFMTransferTransactionTypeV4 .class)
    public JAXBElement<String> createIFMTransferTransactionTypeV4ClearingSystemReference(String value) {
        return new JAXBElement<>(_IFMTransferTransactionTypeV4ClearingSystemReference_QNAME, String.class, IFMTransferTransactionTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "createdFromTemplateInd", scope = IFMTransferTransactionTypeV4 .class)
    public JAXBElement<Boolean> createIFMTransferTransactionTypeV4CreatedFromTemplateInd(Boolean value) {
        return new JAXBElement<>(_IFMTransferTransactionTypeV4CreatedFromTemplateInd_QNAME, Boolean.class, IFMTransferTransactionTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "emailNotificationInd", scope = IFMTransferTransactionTypeV4 .class)
    public JAXBElement<Boolean> createIFMTransferTransactionTypeV4EmailNotificationInd(Boolean value) {
        return new JAXBElement<>(_IFMTransferTransactionTypeV4EmailNotificationInd_QNAME, Boolean.class, IFMTransferTransactionTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "executionDate", scope = IFMTransferTransactionTypeV4 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMTransferTransactionTypeV4ExecutionDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMTransferTransactionTypeV4ExecutionDate_QNAME, XMLGregorianCalendar.class, IFMTransferTransactionTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isAddEditPayee", scope = IFMTransferTransactionTypeV4 .class)
    public JAXBElement<Boolean> createIFMTransferTransactionTypeV4IsAddEditPayee(Boolean value) {
        return new JAXBElement<>(_IFMTransferTransactionTypeV4IsAddEditPayee_QNAME, Boolean.class, IFMTransferTransactionTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isAddEditPayor", scope = IFMTransferTransactionTypeV4 .class)
    public JAXBElement<Boolean> createIFMTransferTransactionTypeV4IsAddEditPayor(Boolean value) {
        return new JAXBElement<>(_IFMTransferTransactionTypeV4IsAddEditPayor_QNAME, Boolean.class, IFMTransferTransactionTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isEbill", scope = IFMTransferTransactionTypeV4 .class)
    public JAXBElement<Boolean> createIFMTransferTransactionTypeV4IsEbill(Boolean value) {
        return new JAXBElement<>(_IFMTransferTransactionTypeV4IsEbill_QNAME, Boolean.class, IFMTransferTransactionTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isLastTransactionInBatch", scope = IFMTransferTransactionTypeV4 .class)
    public JAXBElement<Boolean> createIFMTransferTransactionTypeV4IsLastTransactionInBatch(Boolean value) {
        return new JAXBElement<>(_IFMTransferTransactionTypeV4IsLastTransactionInBatch_QNAME, Boolean.class, IFMTransferTransactionTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isStandingOrder", scope = IFMTransferTransactionTypeV4 .class)
    public JAXBElement<Boolean> createIFMTransferTransactionTypeV4IsStandingOrder(Boolean value) {
        return new JAXBElement<>(_IFMTransferTransactionTypeV4IsStandingOrder_QNAME, Boolean.class, IFMTransferTransactionTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "numberOfApprovalsRequired", scope = IFMTransferTransactionTypeV4 .class)
    public JAXBElement<Integer> createIFMTransferTransactionTypeV4NumberOfApprovalsRequired(Integer value) {
        return new JAXBElement<>(_IFMTransferTransactionTypeV4NumberOfApprovalsRequired_QNAME, Integer.class, IFMTransferTransactionTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "originatorIdentifierForPayee", scope = IFMTransferTransactionTypeV4 .class)
    public JAXBElement<String> createIFMTransferTransactionTypeV4OriginatorIdentifierForPayee(String value) {
        return new JAXBElement<>(_IFMTransferTransactionTypeV4OriginatorIdentifierForPayee_QNAME, String.class, IFMTransferTransactionTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "originatorIdentifierForPayor", scope = IFMTransferTransactionTypeV4 .class)
    public JAXBElement<String> createIFMTransferTransactionTypeV4OriginatorIdentifierForPayor(String value) {
        return new JAXBElement<>(_IFMTransferTransactionTypeV4OriginatorIdentifierForPayor_QNAME, String.class, IFMTransferTransactionTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "payeeCreateUpdateDate", scope = IFMTransferTransactionTypeV4 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMTransferTransactionTypeV4PayeeCreateUpdateDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMTransferTransactionTypeV4PayeeCreateUpdateDate_QNAME, XMLGregorianCalendar.class, IFMTransferTransactionTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "paymentSpeedCd", scope = IFMTransferTransactionTypeV4 .class)
    public JAXBElement<Integer> createIFMTransferTransactionTypeV4PaymentSpeedCd(Integer value) {
        return new JAXBElement<>(_IFMTransferTransactionTypeV4PaymentSpeedCd_QNAME, Integer.class, IFMTransferTransactionTypeV4 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "accountKey", scope = IFMBaseTransactionBTypeV2 .class)
    public JAXBElement<String> createIFMBaseTransactionBTypeV2AccountKey(String value) {
        return new JAXBElement<>(_IFMBaseTransactionBTypeV2AccountKey_QNAME, String.class, IFMBaseTransactionBTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "overrideTypeCd", scope = IFMBaseTransactionBTypeV2 .class)
    public JAXBElement<String> createIFMBaseTransactionBTypeV2OverrideTypeCd(String value) {
        return new JAXBElement<>(_IFMBaseTransactionBTypeV2OverrideTypeCd_QNAME, String.class, IFMBaseTransactionBTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "secondaryTransactionType", scope = IFMBaseTransactionBTypeV2 .class)
    public JAXBElement<String> createIFMBaseTransactionBTypeV2SecondaryTransactionType(String value) {
        return new JAXBElement<>(_IFMBaseTransactionBTypeV2SecondaryTransactionType_QNAME, String.class, IFMBaseTransactionBTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "thirdPartyProviderCustomerName", scope = IFMBaseTransactionBTypeV2 .class)
    public JAXBElement<String> createIFMBaseTransactionBTypeV2ThirdPartyProviderCustomerName(String value) {
        return new JAXBElement<>(_IFMBaseTransactionBTypeV2ThirdPartyProviderCustomerName_QNAME, String.class, IFMBaseTransactionBTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "addendaRecordCount", scope = IFMMonetaryTransactionBTypeV5 .class)
    public JAXBElement<Integer> createIFMMonetaryTransactionBTypeV5AddendaRecordCount(Integer value) {
        return new JAXBElement<>(_IFMMonetaryTransactionBTypeV5AddendaRecordCount_QNAME, Integer.class, IFMMonetaryTransactionBTypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "fundsDirectionCd", scope = IFMMonetaryTransactionBTypeV5 .class)
    public JAXBElement<String> createIFMMonetaryTransactionBTypeV5FundsDirectionCd(String value) {
        return new JAXBElement<>(_IFMMonetaryTransactionBTypeV5FundsDirectionCd_QNAME, String.class, IFMMonetaryTransactionBTypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "instrumentDate", scope = IFMMonetaryTransactionBTypeV5 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMMonetaryTransactionBTypeV5InstrumentDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMMonetaryTransactionBTypeV5InstrumentDate_QNAME, XMLGregorianCalendar.class, IFMMonetaryTransactionBTypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "instrumentNumber", scope = IFMMonetaryTransactionBTypeV5 .class)
    public JAXBElement<String> createIFMMonetaryTransactionBTypeV5InstrumentNumber(String value) {
        return new JAXBElement<>(_IFMMonetaryTransactionBTypeV5InstrumentNumber_QNAME, String.class, IFMMonetaryTransactionBTypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "instrumentTypeCd", scope = IFMMonetaryTransactionBTypeV5 .class)
    public JAXBElement<String> createIFMMonetaryTransactionBTypeV5InstrumentTypeCd(String value) {
        return new JAXBElement<>(_IFMMonetaryTransactionBTypeV5InstrumentTypeCd_QNAME, String.class, IFMMonetaryTransactionBTypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isRedeposit", scope = IFMMonetaryTransactionBTypeV5 .class)
    public JAXBElement<Boolean> createIFMMonetaryTransactionBTypeV5IsRedeposit(Boolean value) {
        return new JAXBElement<>(_IFMMonetaryTransactionBTypeV5IsRedeposit_QNAME, Boolean.class, IFMMonetaryTransactionBTypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isTruncated", scope = IFMMonetaryTransactionBTypeV5 .class)
    public JAXBElement<Boolean> createIFMMonetaryTransactionBTypeV5IsTruncated(Boolean value) {
        return new JAXBElement<>(_IFMMonetaryTransactionBTypeV5IsTruncated_QNAME, Boolean.class, IFMMonetaryTransactionBTypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isTxnOnUs", scope = IFMMonetaryTransactionBTypeV5 .class)
    public JAXBElement<Boolean> createIFMMonetaryTransactionBTypeV5IsTxnOnUs(Boolean value) {
        return new JAXBElement<>(_IFMMonetaryTransactionBTypeV5IsTxnOnUs_QNAME, Boolean.class, IFMMonetaryTransactionBTypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "memo", scope = IFMMonetaryTransactionBTypeV5 .class)
    public JAXBElement<String> createIFMMonetaryTransactionBTypeV5Memo(String value) {
        return new JAXBElement<>(_IFMMonetaryTransactionBTypeV5Memo_QNAME, String.class, IFMMonetaryTransactionBTypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "oppAccountKey", scope = IFMMonetaryTransactionBTypeV5 .class)
    public JAXBElement<String> createIFMMonetaryTransactionBTypeV5OppAccountKey(String value) {
        return new JAXBElement<>(_IFMMonetaryTransactionBTypeV5OppAccountKey_QNAME, String.class, IFMMonetaryTransactionBTypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "oppPartyKey", scope = IFMMonetaryTransactionBTypeV5 .class)
    public JAXBElement<String> createIFMMonetaryTransactionBTypeV5OppPartyKey(String value) {
        return new JAXBElement<>(_IFMMonetaryTransactionBTypeV5OppPartyKey_QNAME, String.class, IFMMonetaryTransactionBTypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "payeeAccountKey", scope = IFMMonetaryTransactionBTypeV5 .class)
    public JAXBElement<String> createIFMMonetaryTransactionBTypeV5PayeeAccountKey(String value) {
        return new JAXBElement<>(_IFMMonetaryTransactionBTypeV5PayeeAccountKey_QNAME, String.class, IFMMonetaryTransactionBTypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "payeeAliasKey", scope = IFMMonetaryTransactionBTypeV5 .class)
    public JAXBElement<String> createIFMMonetaryTransactionBTypeV5PayeeAliasKey(String value) {
        return new JAXBElement<>(_IFMMonetaryTransactionBTypeV5PayeeAliasKey_QNAME, String.class, IFMMonetaryTransactionBTypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "payeeDataAccountNumber", scope = IFMMonetaryTransactionBTypeV5 .class)
    public JAXBElement<String> createIFMMonetaryTransactionBTypeV5PayeeDataAccountNumber(String value) {
        return new JAXBElement<>(_IFMMonetaryTransactionBTypeV5PayeeDataAccountNumber_QNAME, String.class, IFMMonetaryTransactionBTypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "payeePartyKey", scope = IFMMonetaryTransactionBTypeV5 .class)
    public JAXBElement<String> createIFMMonetaryTransactionBTypeV5PayeePartyKey(String value) {
        return new JAXBElement<>(_IFMMonetaryTransactionBTypeV5PayeePartyKey_QNAME, String.class, IFMMonetaryTransactionBTypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "transactionId", scope = IFMMonetaryTransactionBTypeV5 .class)
    public JAXBElement<String> createIFMMonetaryTransactionBTypeV5TransactionId(String value) {
        return new JAXBElement<>(_IFMMonetaryTransactionBTypeV5TransactionId_QNAME, String.class, IFMMonetaryTransactionBTypeV5 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "businessCategory", scope = IFMManagedPayeeTypeV1 .class)
    public JAXBElement<String> createIFMManagedPayeeTypeV1BusinessCategory(String value) {
        return new JAXBElement<>(_IFMManagedPayeeTypeV1BusinessCategory_QNAME, String.class, IFMManagedPayeeTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isManaged", scope = IFMManagedPayeeTypeV1 .class)
    public JAXBElement<Boolean> createIFMManagedPayeeTypeV1IsManaged(Boolean value) {
        return new JAXBElement<>(_IFMManagedPayeeTypeV1IsManaged_QNAME, Boolean.class, IFMManagedPayeeTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "referenceNumber", scope = IFMManagedPayeeTypeV1 .class)
    public JAXBElement<String> createIFMManagedPayeeTypeV1ReferenceNumber(String value) {
        return new JAXBElement<>(_IFMManagedPayeeTypeV1ReferenceNumber_QNAME, String.class, IFMManagedPayeeTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cashletterBankOfFirstDepositItemSequenceNumber", scope = IFMTrxCashletterMetadataTypeV1 .class)
    public JAXBElement<String> createIFMTrxCashletterMetadataTypeV1CashletterBankOfFirstDepositItemSequenceNumber(String value) {
        return new JAXBElement<>(_IFMTrxCashletterMetadataTypeV1CashletterBankOfFirstDepositItemSequenceNumber_QNAME, String.class, IFMTrxCashletterMetadataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cashletterBundleID", scope = IFMTrxCashletterMetadataTypeV1 .class)
    public JAXBElement<String> createIFMTrxCashletterMetadataTypeV1CashletterBundleID(String value) {
        return new JAXBElement<>(_IFMTrxCashletterMetadataTypeV1CashletterBundleID_QNAME, String.class, IFMTrxCashletterMetadataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cashletterCreationDateTime", scope = IFMTrxCashletterMetadataTypeV1 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMTrxCashletterMetadataTypeV1CashletterCreationDateTime(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMTrxCashletterMetadataTypeV1CashletterCreationDateTime_QNAME, XMLGregorianCalendar.class, IFMTrxCashletterMetadataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cashletterECEInstitutionItemSequenceNumber", scope = IFMTrxCashletterMetadataTypeV1 .class)
    public JAXBElement<String> createIFMTrxCashletterMetadataTypeV1CashletterECEInstitutionItemSequenceNumber(String value) {
        return new JAXBElement<>(_IFMTrxCashletterMetadataTypeV1CashletterECEInstitutionItemSequenceNumber_QNAME, String.class, IFMTrxCashletterMetadataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cashletterECEInstitutionRoutingNumber", scope = IFMTrxCashletterMetadataTypeV1 .class)
    public JAXBElement<String> createIFMTrxCashletterMetadataTypeV1CashletterECEInstitutionRoutingNumber(String value) {
        return new JAXBElement<>(_IFMTrxCashletterMetadataTypeV1CashletterECEInstitutionRoutingNumber_QNAME, String.class, IFMTrxCashletterMetadataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cashletterID", scope = IFMTrxCashletterMetadataTypeV1 .class)
    public JAXBElement<String> createIFMTrxCashletterMetadataTypeV1CashletterID(String value) {
        return new JAXBElement<>(_IFMTrxCashletterMetadataTypeV1CashletterID_QNAME, String.class, IFMTrxCashletterMetadataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cashletterMicroCreator", scope = IFMTrxCashletterMetadataTypeV1 .class)
    public JAXBElement<String> createIFMTrxCashletterMetadataTypeV1CashletterMicroCreator(String value) {
        return new JAXBElement<>(_IFMTrxCashletterMetadataTypeV1CashletterMicroCreator_QNAME, String.class, IFMTrxCashletterMetadataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cashletterMicroIndicatorCode", scope = IFMTrxCashletterMetadataTypeV1 .class)
    public JAXBElement<String> createIFMTrxCashletterMetadataTypeV1CashletterMicroIndicatorCode(String value) {
        return new JAXBElement<>(_IFMTrxCashletterMetadataTypeV1CashletterMicroIndicatorCode_QNAME, String.class, IFMTrxCashletterMetadataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cashletterMicroValidationIndicatorCode", scope = IFMTrxCashletterMetadataTypeV1 .class)
    public JAXBElement<String> createIFMTrxCashletterMetadataTypeV1CashletterMicroValidationIndicatorCode(String value) {
        return new JAXBElement<>(_IFMTrxCashletterMetadataTypeV1CashletterMicroValidationIndicatorCode_QNAME, String.class, IFMTrxCashletterMetadataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "firstSeen", scope = IFMOnlineDeviceIdentifiersTypeV1 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMOnlineDeviceIdentifiersTypeV1FirstSeen(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMCalculatedOnlineDeviceIdentifiersTypeV1FirstSeen_QNAME, XMLGregorianCalendar.class, IFMOnlineDeviceIdentifiersTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "idConfidence", scope = IFMOnlineDeviceIdentifiersTypeV1 .class)
    public JAXBElement<BigDecimal> createIFMOnlineDeviceIdentifiersTypeV1IdConfidence(BigDecimal value) {
        return new JAXBElement<>(_IFMCalculatedOnlineDeviceIdentifiersTypeV1IdConfidence_QNAME, BigDecimal.class, IFMOnlineDeviceIdentifiersTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "lastEvent", scope = IFMOnlineDeviceIdentifiersTypeV1 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMOnlineDeviceIdentifiersTypeV1LastEvent(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMCalculatedOnlineDeviceIdentifiersTypeV1LastEvent_QNAME, XMLGregorianCalendar.class, IFMOnlineDeviceIdentifiersTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "lookupCount", scope = IFMOnlineDeviceIdentifiersTypeV1 .class)
    public JAXBElement<Integer> createIFMOnlineDeviceIdentifiersTypeV1LookupCount(Integer value) {
        return new JAXBElement<>(_IFMOnlineDeviceIdentifiersTypeV1LookupCount_QNAME, Integer.class, IFMOnlineDeviceIdentifiersTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "onlineDeviceId", scope = IFMOnlineDeviceIdentifiersTypeV1 .class)
    public JAXBElement<String> createIFMOnlineDeviceIdentifiersTypeV1OnlineDeviceId(String value) {
        return new JAXBElement<>(_IFMCalculatedOnlineDeviceIdentifiersTypeV1OnlineDeviceId_QNAME, String.class, IFMOnlineDeviceIdentifiersTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "reportCount", scope = IFMOnlineDeviceIdentifiersTypeV1 .class)
    public JAXBElement<Integer> createIFMOnlineDeviceIdentifiersTypeV1ReportCount(Integer value) {
        return new JAXBElement<>(_IFMOnlineDeviceIdentifiersTypeV1ReportCount_QNAME, Integer.class, IFMOnlineDeviceIdentifiersTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "accountNumber", scope = IFMTxMICRDataTypeV2 .class)
    public JAXBElement<String> createIFMTxMICRDataTypeV2AccountNumber(String value) {
        return new JAXBElement<>(_IFMTrxAccountDataTypeV2AccountNumber_QNAME, String.class, IFMTxMICRDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "accountNumberCheckDigit", scope = IFMTxMICRDataTypeV2 .class)
    public JAXBElement<String> createIFMTxMICRDataTypeV2AccountNumberCheckDigit(String value) {
        return new JAXBElement<>(_IFMTxMICRDataTypeV2AccountNumberCheckDigit_QNAME, String.class, IFMTxMICRDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "instrumentAmount", scope = IFMTxMICRDataTypeV2 .class)
    public JAXBElement<String> createIFMTxMICRDataTypeV2InstrumentAmount(String value) {
        return new JAXBElement<>(_IFMTxMICRDataTypeV2InstrumentAmount_QNAME, String.class, IFMTxMICRDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "instrumentNumber", scope = IFMTxMICRDataTypeV2 .class)
    public JAXBElement<String> createIFMTxMICRDataTypeV2InstrumentNumber(String value) {
        return new JAXBElement<>(_IFMMonetaryTransactionBTypeV5InstrumentNumber_QNAME, String.class, IFMTxMICRDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "micrAuxiliaryOnUs", scope = IFMTxMICRDataTypeV2 .class)
    public JAXBElement<String> createIFMTxMICRDataTypeV2MicrAuxiliaryOnUs(String value) {
        return new JAXBElement<>(_IFMTxMICRDataTypeV2MicrAuxiliaryOnUs_QNAME, String.class, IFMTxMICRDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "micrExternalProcessingCode", scope = IFMTxMICRDataTypeV2 .class)
    public JAXBElement<String> createIFMTxMICRDataTypeV2MicrExternalProcessingCode(String value) {
        return new JAXBElement<>(_IFMTxMICRDataTypeV2MicrExternalProcessingCode_QNAME, String.class, IFMTxMICRDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "routingNumber", scope = IFMTxMICRDataTypeV2 .class)
    public JAXBElement<String> createIFMTxMICRDataTypeV2RoutingNumber(String value) {
        return new JAXBElement<>(_IFMPaymentSystemInformationTypeV1RoutingNumber_QNAME, String.class, IFMTxMICRDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "routingNumberCheckDigit", scope = IFMTxMICRDataTypeV2 .class)
    public JAXBElement<String> createIFMTxMICRDataTypeV2RoutingNumberCheckDigit(String value) {
        return new JAXBElement<>(_IFMTxMICRDataTypeV2RoutingNumberCheckDigit_QNAME, String.class, IFMTxMICRDataTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "addressData", scope = IFMBranchReferenceTypeV3 .class)
    public JAXBElement<IFMAddressTypeV2> createIFMBranchReferenceTypeV3AddressData(IFMAddressTypeV2 value) {
        return new JAXBElement<>(_IFMPartyReferenceTypeV4AddressData_QNAME, IFMAddressTypeV2 .class, IFMBranchReferenceTypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "name", scope = IFMBranchReferenceTypeV3 .class)
    public JAXBElement<String> createIFMBranchReferenceTypeV3Name(String value) {
        return new JAXBElement<>(_FFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleTypeName_QNAME, String.class, IFMBranchReferenceTypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "routingNumber", scope = IFMBranchReferenceTypeV3 .class)
    public JAXBElement<String> createIFMBranchReferenceTypeV3RoutingNumber(String value) {
        return new JAXBElement<>(_IFMPaymentSystemInformationTypeV1RoutingNumber_QNAME, String.class, IFMBranchReferenceTypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "routingType", scope = IFMBranchReferenceTypeV3 .class)
    public JAXBElement<String> createIFMBranchReferenceTypeV3RoutingType(String value) {
        return new JAXBElement<>(_IFMPaymentSystemInformationTypeV1RoutingType_QNAME, String.class, IFMBranchReferenceTypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "addressData1", scope = IFMContactDetailsTypeV1 .class)
    public JAXBElement<IFMAddressTypeV2> createIFMContactDetailsTypeV1AddressData1(IFMAddressTypeV2 value) {
        return new JAXBElement<>(_IFMContactDetailsTypeV1AddressData1_QNAME, IFMAddressTypeV2 .class, IFMContactDetailsTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "addressData2", scope = IFMContactDetailsTypeV1 .class)
    public JAXBElement<IFMAddressTypeV2> createIFMContactDetailsTypeV1AddressData2(IFMAddressTypeV2 value) {
        return new JAXBElement<>(_IFMContactDetailsTypeV1AddressData2_QNAME, IFMAddressTypeV2 .class, IFMContactDetailsTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "addressData3", scope = IFMContactDetailsTypeV1 .class)
    public JAXBElement<IFMAddressTypeV2> createIFMContactDetailsTypeV1AddressData3(IFMAddressTypeV2 value) {
        return new JAXBElement<>(_IFMContactDetailsTypeV1AddressData3_QNAME, IFMAddressTypeV2 .class, IFMContactDetailsTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "email1", scope = IFMContactDetailsTypeV1 .class)
    public JAXBElement<String> createIFMContactDetailsTypeV1Email1(String value) {
        return new JAXBElement<>(_IFMContactDetailsTypeV1Email1_QNAME, String.class, IFMContactDetailsTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "email2", scope = IFMContactDetailsTypeV1 .class)
    public JAXBElement<String> createIFMContactDetailsTypeV1Email2(String value) {
        return new JAXBElement<>(_IFMContactDetailsTypeV1Email2_QNAME, String.class, IFMContactDetailsTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "email3", scope = IFMContactDetailsTypeV1 .class)
    public JAXBElement<String> createIFMContactDetailsTypeV1Email3(String value) {
        return new JAXBElement<>(_IFMContactDetailsTypeV1Email3_QNAME, String.class, IFMContactDetailsTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "phone1", scope = IFMContactDetailsTypeV1 .class)
    public JAXBElement<String> createIFMContactDetailsTypeV1Phone1(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1Phone1_QNAME, String.class, IFMContactDetailsTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "phone2", scope = IFMContactDetailsTypeV1 .class)
    public JAXBElement<String> createIFMContactDetailsTypeV1Phone2(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1Phone2_QNAME, String.class, IFMContactDetailsTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "phone3", scope = IFMContactDetailsTypeV1 .class)
    public JAXBElement<String> createIFMContactDetailsTypeV1Phone3(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1Phone3_QNAME, String.class, IFMContactDetailsTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "authenticationMethod1", scope = IFMEnrollmentTransactionTypeV1 .class)
    public JAXBElement<String> createIFMEnrollmentTransactionTypeV1AuthenticationMethod1(String value) {
        return new JAXBElement<>(_IFMEnrollmentTransactionTypeV1AuthenticationMethod1_QNAME, String.class, IFMEnrollmentTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "authenticationMethod1Detail1", scope = IFMEnrollmentTransactionTypeV1 .class)
    public JAXBElement<String> createIFMEnrollmentTransactionTypeV1AuthenticationMethod1Detail1(String value) {
        return new JAXBElement<>(_IFMEnrollmentTransactionTypeV1AuthenticationMethod1Detail1_QNAME, String.class, IFMEnrollmentTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "authenticationMethod1Detail2", scope = IFMEnrollmentTransactionTypeV1 .class)
    public JAXBElement<String> createIFMEnrollmentTransactionTypeV1AuthenticationMethod1Detail2(String value) {
        return new JAXBElement<>(_IFMEnrollmentTransactionTypeV1AuthenticationMethod1Detail2_QNAME, String.class, IFMEnrollmentTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "authenticationMethod1Detail3", scope = IFMEnrollmentTransactionTypeV1 .class)
    public JAXBElement<String> createIFMEnrollmentTransactionTypeV1AuthenticationMethod1Detail3(String value) {
        return new JAXBElement<>(_IFMEnrollmentTransactionTypeV1AuthenticationMethod1Detail3_QNAME, String.class, IFMEnrollmentTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "authenticationMethod2", scope = IFMEnrollmentTransactionTypeV1 .class)
    public JAXBElement<String> createIFMEnrollmentTransactionTypeV1AuthenticationMethod2(String value) {
        return new JAXBElement<>(_IFMEnrollmentTransactionTypeV1AuthenticationMethod2_QNAME, String.class, IFMEnrollmentTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "authenticationMethod2Detail1", scope = IFMEnrollmentTransactionTypeV1 .class)
    public JAXBElement<String> createIFMEnrollmentTransactionTypeV1AuthenticationMethod2Detail1(String value) {
        return new JAXBElement<>(_IFMEnrollmentTransactionTypeV1AuthenticationMethod2Detail1_QNAME, String.class, IFMEnrollmentTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "authenticationMethod2Detail2", scope = IFMEnrollmentTransactionTypeV1 .class)
    public JAXBElement<String> createIFMEnrollmentTransactionTypeV1AuthenticationMethod2Detail2(String value) {
        return new JAXBElement<>(_IFMEnrollmentTransactionTypeV1AuthenticationMethod2Detail2_QNAME, String.class, IFMEnrollmentTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "authenticationMethod2Detail3", scope = IFMEnrollmentTransactionTypeV1 .class)
    public JAXBElement<String> createIFMEnrollmentTransactionTypeV1AuthenticationMethod2Detail3(String value) {
        return new JAXBElement<>(_IFMEnrollmentTransactionTypeV1AuthenticationMethod2Detail3_QNAME, String.class, IFMEnrollmentTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMContactDetailsTypeV1 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMContactDetailsTypeV1 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "contactDetails", scope = IFMEnrollmentTransactionTypeV1 .class)
    public JAXBElement<IFMContactDetailsTypeV1> createIFMEnrollmentTransactionTypeV1ContactDetails(IFMContactDetailsTypeV1 value) {
        return new JAXBElement<>(_IFMEnrollmentTransactionTypeV1ContactDetails_QNAME, IFMContactDetailsTypeV1 .class, IFMEnrollmentTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "identification1", scope = IFMEnrollmentTransactionTypeV1 .class)
    public JAXBElement<String> createIFMEnrollmentTransactionTypeV1Identification1(String value) {
        return new JAXBElement<>(_IFMEnrollmentTransactionTypeV1Identification1_QNAME, String.class, IFMEnrollmentTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "identification1Detail1", scope = IFMEnrollmentTransactionTypeV1 .class)
    public JAXBElement<String> createIFMEnrollmentTransactionTypeV1Identification1Detail1(String value) {
        return new JAXBElement<>(_IFMEnrollmentTransactionTypeV1Identification1Detail1_QNAME, String.class, IFMEnrollmentTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "identification1Detail2", scope = IFMEnrollmentTransactionTypeV1 .class)
    public JAXBElement<String> createIFMEnrollmentTransactionTypeV1Identification1Detail2(String value) {
        return new JAXBElement<>(_IFMEnrollmentTransactionTypeV1Identification1Detail2_QNAME, String.class, IFMEnrollmentTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "identification1Detail3", scope = IFMEnrollmentTransactionTypeV1 .class)
    public JAXBElement<String> createIFMEnrollmentTransactionTypeV1Identification1Detail3(String value) {
        return new JAXBElement<>(_IFMEnrollmentTransactionTypeV1Identification1Detail3_QNAME, String.class, IFMEnrollmentTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "identification2", scope = IFMEnrollmentTransactionTypeV1 .class)
    public JAXBElement<String> createIFMEnrollmentTransactionTypeV1Identification2(String value) {
        return new JAXBElement<>(_IFMEnrollmentTransactionTypeV1Identification2_QNAME, String.class, IFMEnrollmentTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "identification2Detail1", scope = IFMEnrollmentTransactionTypeV1 .class)
    public JAXBElement<String> createIFMEnrollmentTransactionTypeV1Identification2Detail1(String value) {
        return new JAXBElement<>(_IFMEnrollmentTransactionTypeV1Identification2Detail1_QNAME, String.class, IFMEnrollmentTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "identification2Detail2", scope = IFMEnrollmentTransactionTypeV1 .class)
    public JAXBElement<String> createIFMEnrollmentTransactionTypeV1Identification2Detail2(String value) {
        return new JAXBElement<>(_IFMEnrollmentTransactionTypeV1Identification2Detail2_QNAME, String.class, IFMEnrollmentTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "identification2Detail3", scope = IFMEnrollmentTransactionTypeV1 .class)
    public JAXBElement<String> createIFMEnrollmentTransactionTypeV1Identification2Detail3(String value) {
        return new JAXBElement<>(_IFMEnrollmentTransactionTypeV1Identification2Detail3_QNAME, String.class, IFMEnrollmentTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "serviceDate", scope = IFMEnrollmentTransactionTypeV1 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMEnrollmentTransactionTypeV1ServiceDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMEnrollmentTransactionTypeV1ServiceDate_QNAME, XMLGregorianCalendar.class, IFMEnrollmentTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "alias", scope = IFMP2PPayeeTypeV1 .class)
    public JAXBElement<String> createIFMP2PPayeeTypeV1Alias(String value) {
        return new JAXBElement<>(_IFMP2PPayorTypeV1Alias_QNAME, String.class, IFMP2PPayeeTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "aliasStatus", scope = IFMP2PPayeeTypeV1 .class)
    public JAXBElement<Boolean> createIFMP2PPayeeTypeV1AliasStatus(Boolean value) {
        return new JAXBElement<>(_IFMP2PPayeeTypeV1AliasStatus_QNAME, Boolean.class, IFMP2PPayeeTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "aliasType", scope = IFMP2PPayeeTypeV1 .class)
    public JAXBElement<String> createIFMP2PPayeeTypeV1AliasType(String value) {
        return new JAXBElement<>(_IFMP2PPayorTypeV1AliasType_QNAME, String.class, IFMP2PPayeeTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "avsResponseCd", scope = IFMPOSTransactionTypeV1 .class)
    public JAXBElement<String> createIFMPOSTransactionTypeV1AvsResponseCd(String value) {
        return new JAXBElement<>(_IFMPOSTransactionTypeV1AvsResponseCd_QNAME, String.class, IFMPOSTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cardPresenceInd", scope = IFMPOSTransactionTypeV1 .class)
    public JAXBElement<Boolean> createIFMPOSTransactionTypeV1CardPresenceInd(Boolean value) {
        return new JAXBElement<>(_IFMPOSTransactionTypeV1CardPresenceInd_QNAME, Boolean.class, IFMPOSTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cardholderPresenceIndicatorCd", scope = IFMPOSTransactionTypeV1 .class)
    public JAXBElement<String> createIFMPOSTransactionTypeV1CardholderPresenceIndicatorCd(String value) {
        return new JAXBElement<>(_IFMPOSTransactionTypeV1CardholderPresenceIndicatorCd_QNAME, String.class, IFMPOSTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cashbackAmountAsEntered", scope = IFMPOSTransactionTypeV1 .class)
    public JAXBElement<BigDecimal> createIFMPOSTransactionTypeV1CashbackAmountAsEntered(BigDecimal value) {
        return new JAXBElement<>(_IFMPOSTransactionTypeV1CashbackAmountAsEntered_QNAME, BigDecimal.class, IFMPOSTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cashbackAmountNormalizedCurrency", scope = IFMPOSTransactionTypeV1 .class)
    public JAXBElement<BigDecimal> createIFMPOSTransactionTypeV1CashbackAmountNormalizedCurrency(BigDecimal value) {
        return new JAXBElement<>(_IFMPOSTransactionTypeV1CashbackAmountNormalizedCurrency_QNAME, BigDecimal.class, IFMPOSTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cashbackInd", scope = IFMPOSTransactionTypeV1 .class)
    public JAXBElement<Boolean> createIFMPOSTransactionTypeV1CashbackInd(Boolean value) {
        return new JAXBElement<>(_IFMPOSTransactionTypeV1CashbackInd_QNAME, Boolean.class, IFMPOSTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "contactlessInd", scope = IFMPOSTransactionTypeV1 .class)
    public JAXBElement<Boolean> createIFMPOSTransactionTypeV1ContactlessInd(Boolean value) {
        return new JAXBElement<>(_IFMPOSTransactionTypeV1ContactlessInd_QNAME, Boolean.class, IFMPOSTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "electronicCommerceFlag", scope = IFMPOSTransactionTypeV1 .class)
    public JAXBElement<Boolean> createIFMPOSTransactionTypeV1ElectronicCommerceFlag(Boolean value) {
        return new JAXBElement<>(_IFMPOSTransactionTypeV1ElectronicCommerceFlag_QNAME, Boolean.class, IFMPOSTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "secure3DResponseCd", scope = IFMPOSTransactionTypeV1 .class)
    public JAXBElement<String> createIFMPOSTransactionTypeV1Secure3DResponseCd(String value) {
        return new JAXBElement<>(_IFMPOSTransactionTypeV1Secure3DResponseCd_QNAME, String.class, IFMPOSTransactionTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "interbankSettlementDate", scope = IFMBaseTransactionTypeV3 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMBaseTransactionTypeV3InterbankSettlementDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMBaseTransactionTypeV3InterbankSettlementDate_QNAME, XMLGregorianCalendar.class, IFMBaseTransactionTypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "transactionKey", scope = IFMBaseTransactionTypeV3 .class)
    public JAXBElement<String> createIFMBaseTransactionTypeV3TransactionKey(String value) {
        return new JAXBElement<>(_FFWSEvaluateGenericV22CustomOutTupleTypeTransactionKey_QNAME, String.class, IFMBaseTransactionTypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "transactionOriginationSystemCd", scope = IFMBaseTransactionTypeV3 .class)
    public JAXBElement<String> createIFMBaseTransactionTypeV3TransactionOriginationSystemCd(String value) {
        return new JAXBElement<>(_IFMBaseTransactionTypeV3TransactionOriginationSystemCd_QNAME, String.class, IFMBaseTransactionTypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "transactionType", scope = IFMBaseTransactionTypeV3 .class)
    public JAXBElement<String> createIFMBaseTransactionTypeV3TransactionType(String value) {
        return new JAXBElement<>(_IFMBaseTransactionTypeV3TransactionType_QNAME, String.class, IFMBaseTransactionTypeV3 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "authenticationChannel", scope = IFMPhoneSessionTypeV2 .class)
    public JAXBElement<String> createIFMPhoneSessionTypeV2AuthenticationChannel(String value) {
        return new JAXBElement<>(_IFMPhoneSessionTypeV2AuthenticationChannel_QNAME, String.class, IFMPhoneSessionTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "authenticationMethod", scope = IFMPhoneSessionTypeV2 .class)
    public JAXBElement<String> createIFMPhoneSessionTypeV2AuthenticationMethod(String value) {
        return new JAXBElement<>(_IFMPhoneSessionTypeV2AuthenticationMethod_QNAME, String.class, IFMPhoneSessionTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "callSegmentCnt", scope = IFMPhoneSessionTypeV2 .class)
    public JAXBElement<Integer> createIFMPhoneSessionTypeV2CallSegmentCnt(Integer value) {
        return new JAXBElement<>(_IFMPhoneSessionTypeV2CallSegmentCnt_QNAME, Integer.class, IFMPhoneSessionTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Integer }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "callSegmentId", scope = IFMPhoneSessionTypeV2 .class)
    public JAXBElement<Integer> createIFMPhoneSessionTypeV2CallSegmentId(Integer value) {
        return new JAXBElement<>(_IFMPhoneSessionTypeV2CallSegmentId_QNAME, Integer.class, IFMPhoneSessionTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "callSegmentStartTime", scope = IFMPhoneSessionTypeV2 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMPhoneSessionTypeV2CallSegmentStartTime(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMPhoneSessionTypeV2CallSegmentStartTime_QNAME, XMLGregorianCalendar.class, IFMPhoneSessionTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "callSegmentEndTime", scope = IFMPhoneSessionTypeV2 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMPhoneSessionTypeV2CallSegmentEndTime(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMPhoneSessionTypeV2CallSegmentEndTime_QNAME, XMLGregorianCalendar.class, IFMPhoneSessionTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "deviceSourceNumber", scope = IFMPhoneSessionTypeV2 .class)
    public JAXBElement<String> createIFMPhoneSessionTypeV2DeviceSourceNumber(String value) {
        return new JAXBElement<>(_IFMPhoneSessionTypeV2DeviceSourceNumber_QNAME, String.class, IFMPhoneSessionTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "duration", scope = IFMPhoneSessionTypeV2 .class)
    public JAXBElement<BigDecimal> createIFMPhoneSessionTypeV2Duration(BigDecimal value) {
        return new JAXBElement<>(_IFMPhoneSessionTypeV2Duration_QNAME, BigDecimal.class, IFMPhoneSessionTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "isInitiatedByCustomer", scope = IFMPhoneSessionTypeV2 .class)
    public JAXBElement<Boolean> createIFMPhoneSessionTypeV2IsInitiatedByCustomer(Boolean value) {
        return new JAXBElement<>(_IFMPhoneSessionTypeV2IsInitiatedByCustomer_QNAME, Boolean.class, IFMPhoneSessionTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "sessionDateTime", scope = IFMPhoneSessionTypeV2 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMPhoneSessionTypeV2SessionDateTime(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMPhoneSessionTypeV2SessionDateTime_QNAME, XMLGregorianCalendar.class, IFMPhoneSessionTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "RFPRejectReasonCd", scope = IFMRequestAndResponseDataTypeV1 .class)
    public JAXBElement<String> createIFMRequestAndResponseDataTypeV1RFPRejectReasonCd(String value) {
        return new JAXBElement<>(_IFMRequestAndResponseDataTypeV1RFPRejectReasonCd_QNAME, String.class, IFMRequestAndResponseDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "correctedEndToEndIdentification", scope = IFMRequestAndResponseDataTypeV1 .class)
    public JAXBElement<String> createIFMRequestAndResponseDataTypeV1CorrectedEndToEndIdentification(String value) {
        return new JAXBElement<>(_IFMRequestAndResponseDataTypeV1CorrectedEndToEndIdentification_QNAME, String.class, IFMRequestAndResponseDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "endToEndIdentification", scope = IFMRequestAndResponseDataTypeV1 .class)
    public JAXBElement<String> createIFMRequestAndResponseDataTypeV1EndToEndIdentification(String value) {
        return new JAXBElement<>(_IFMRequestAndResponseDataTypeV1EndToEndIdentification_QNAME, String.class, IFMRequestAndResponseDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "monetaryTransactionId", scope = IFMRequestAndResponseDataTypeV1 .class)
    public JAXBElement<String> createIFMRequestAndResponseDataTypeV1MonetaryTransactionId(String value) {
        return new JAXBElement<>(_IFMRequestAndResponseDataTypeV1MonetaryTransactionId_QNAME, String.class, IFMRequestAndResponseDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "payByDate", scope = IFMRequestAndResponseDataTypeV1 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMRequestAndResponseDataTypeV1PayByDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMRequestAndResponseDataTypeV1PayByDate_QNAME, XMLGregorianCalendar.class, IFMRequestAndResponseDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "paymentNetworkMessageType", scope = IFMRequestAndResponseDataTypeV1 .class)
    public JAXBElement<String> createIFMRequestAndResponseDataTypeV1PaymentNetworkMessageType(String value) {
        return new JAXBElement<>(_IFMRequestAndResponseDataTypeV1PaymentNetworkMessageType_QNAME, String.class, IFMRequestAndResponseDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "paymentRequestId", scope = IFMRequestAndResponseDataTypeV1 .class)
    public JAXBElement<String> createIFMRequestAndResponseDataTypeV1PaymentRequestId(String value) {
        return new JAXBElement<>(_IFMRequestAndResponseDataTypeV1PaymentRequestId_QNAME, String.class, IFMRequestAndResponseDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "refundRequested", scope = IFMRequestAndResponseDataTypeV1 .class)
    public JAXBElement<String> createIFMRequestAndResponseDataTypeV1RefundRequested(String value) {
        return new JAXBElement<>(_IFMRequestAndResponseDataTypeV1RefundRequested_QNAME, String.class, IFMRequestAndResponseDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "refundedMonetaryTransactionDate", scope = IFMRequestAndResponseDataTypeV1 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMRequestAndResponseDataTypeV1RefundedMonetaryTransactionDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMRequestAndResponseDataTypeV1RefundedMonetaryTransactionDate_QNAME, XMLGregorianCalendar.class, IFMRequestAndResponseDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "refundedMonetaryTransactionId", scope = IFMRequestAndResponseDataTypeV1 .class)
    public JAXBElement<String> createIFMRequestAndResponseDataTypeV1RefundedMonetaryTransactionId(String value) {
        return new JAXBElement<>(_IFMRequestAndResponseDataTypeV1RefundedMonetaryTransactionId_QNAME, String.class, IFMRequestAndResponseDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "relatedMessageCreationDateTime", scope = IFMRequestAndResponseDataTypeV1 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMRequestAndResponseDataTypeV1RelatedMessageCreationDateTime(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMRequestAndResponseDataTypeV1RelatedMessageCreationDateTime_QNAME, XMLGregorianCalendar.class, IFMRequestAndResponseDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "relatedMessageId", scope = IFMRequestAndResponseDataTypeV1 .class)
    public JAXBElement<String> createIFMRequestAndResponseDataTypeV1RelatedMessageId(String value) {
        return new JAXBElement<>(_IFMRequestAndResponseDataTypeV1RelatedMessageId_QNAME, String.class, IFMRequestAndResponseDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "requestForInformationId", scope = IFMRequestAndResponseDataTypeV1 .class)
    public JAXBElement<String> createIFMRequestAndResponseDataTypeV1RequestForInformationId(String value) {
        return new JAXBElement<>(_IFMRequestAndResponseDataTypeV1RequestForInformationId_QNAME, String.class, IFMRequestAndResponseDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "requestForInformationReasonCd", scope = IFMRequestAndResponseDataTypeV1 .class)
    public JAXBElement<String> createIFMRequestAndResponseDataTypeV1RequestForInformationReasonCd(String value) {
        return new JAXBElement<>(_IFMRequestAndResponseDataTypeV1RequestForInformationReasonCd_QNAME, String.class, IFMRequestAndResponseDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "responseInformationNotAvailableInd", scope = IFMRequestAndResponseDataTypeV1 .class)
    public JAXBElement<Boolean> createIFMRequestAndResponseDataTypeV1ResponseInformationNotAvailableInd(Boolean value) {
        return new JAXBElement<>(_IFMRequestAndResponseDataTypeV1ResponseInformationNotAvailableInd_QNAME, Boolean.class, IFMRequestAndResponseDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "responseToRequestCd", scope = IFMRequestAndResponseDataTypeV1 .class)
    public JAXBElement<String> createIFMRequestAndResponseDataTypeV1ResponseToRequestCd(String value) {
        return new JAXBElement<>(_IFMRequestAndResponseDataTypeV1ResponseToRequestCd_QNAME, String.class, IFMRequestAndResponseDataTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "email1", scope = IFMContactReferenceTypeV1 .class)
    public JAXBElement<String> createIFMContactReferenceTypeV1Email1(String value) {
        return new JAXBElement<>(_IFMContactDetailsTypeV1Email1_QNAME, String.class, IFMContactReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "email2", scope = IFMContactReferenceTypeV1 .class)
    public JAXBElement<String> createIFMContactReferenceTypeV1Email2(String value) {
        return new JAXBElement<>(_IFMContactDetailsTypeV1Email2_QNAME, String.class, IFMContactReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "email3", scope = IFMContactReferenceTypeV1 .class)
    public JAXBElement<String> createIFMContactReferenceTypeV1Email3(String value) {
        return new JAXBElement<>(_IFMContactDetailsTypeV1Email3_QNAME, String.class, IFMContactReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "mobilePhone", scope = IFMContactReferenceTypeV1 .class)
    public JAXBElement<String> createIFMContactReferenceTypeV1MobilePhone(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1MobilePhone_QNAME, String.class, IFMContactReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "phone1", scope = IFMContactReferenceTypeV1 .class)
    public JAXBElement<String> createIFMContactReferenceTypeV1Phone1(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1Phone1_QNAME, String.class, IFMContactReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "phone2", scope = IFMContactReferenceTypeV1 .class)
    public JAXBElement<String> createIFMContactReferenceTypeV1Phone2(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1Phone2_QNAME, String.class, IFMContactReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "phone3", scope = IFMContactReferenceTypeV1 .class)
    public JAXBElement<String> createIFMContactReferenceTypeV1Phone3(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1Phone3_QNAME, String.class, IFMContactReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "addressUpdateDate", scope = IFMReferenceUpdateDatesTypeV1 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMReferenceUpdateDatesTypeV1AddressUpdateDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMReferenceUpdateDatesTypeV1AddressUpdateDate_QNAME, XMLGregorianCalendar.class, IFMReferenceUpdateDatesTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "emailUpdateDate", scope = IFMReferenceUpdateDatesTypeV1 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMReferenceUpdateDatesTypeV1EmailUpdateDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMReferenceUpdateDatesTypeV1EmailUpdateDate_QNAME, XMLGregorianCalendar.class, IFMReferenceUpdateDatesTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "mobilePhoneUpdateDate", scope = IFMReferenceUpdateDatesTypeV1 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMReferenceUpdateDatesTypeV1MobilePhoneUpdateDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMReferenceUpdateDatesTypeV1MobilePhoneUpdateDate_QNAME, XMLGregorianCalendar.class, IFMReferenceUpdateDatesTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "phone1UpdateDate", scope = IFMReferenceUpdateDatesTypeV1 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMReferenceUpdateDatesTypeV1Phone1UpdateDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMReferenceUpdateDatesTypeV1Phone1UpdateDate_QNAME, XMLGregorianCalendar.class, IFMReferenceUpdateDatesTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "phone2UpdateDate", scope = IFMReferenceUpdateDatesTypeV1 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMReferenceUpdateDatesTypeV1Phone2UpdateDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMReferenceUpdateDatesTypeV1Phone2UpdateDate_QNAME, XMLGregorianCalendar.class, IFMReferenceUpdateDatesTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "phone3UpdateDate", scope = IFMReferenceUpdateDatesTypeV1 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMReferenceUpdateDatesTypeV1Phone3UpdateDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMReferenceUpdateDatesTypeV1Phone3UpdateDate_QNAME, XMLGregorianCalendar.class, IFMReferenceUpdateDatesTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "pinUpdateDate", scope = IFMReferenceUpdateDatesTypeV1 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMReferenceUpdateDatesTypeV1PinUpdateDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMCardTransactionTypeV1PinUpdateDate_QNAME, XMLGregorianCalendar.class, IFMReferenceUpdateDatesTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "POBox", scope = IFMAddressTypeV2 .class)
    public JAXBElement<String> createIFMAddressTypeV2POBox(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1POBox_QNAME, String.class, IFMAddressTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "addressLine1", scope = IFMAddressTypeV2 .class)
    public JAXBElement<String> createIFMAddressTypeV2AddressLine1(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1AddressLine1_QNAME, String.class, IFMAddressTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "addressLine2", scope = IFMAddressTypeV2 .class)
    public JAXBElement<String> createIFMAddressTypeV2AddressLine2(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1AddressLine2_QNAME, String.class, IFMAddressTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "addressLine3", scope = IFMAddressTypeV2 .class)
    public JAXBElement<String> createIFMAddressTypeV2AddressLine3(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1AddressLine3_QNAME, String.class, IFMAddressTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "city", scope = IFMAddressTypeV2 .class)
    public JAXBElement<String> createIFMAddressTypeV2City(String value) {
        return new JAXBElement<>(_IFMTrxEmployeeDataTypeV1City_QNAME, String.class, IFMAddressTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "country", scope = IFMAddressTypeV2 .class)
    public JAXBElement<String> createIFMAddressTypeV2Country(String value) {
        return new JAXBElement<>(_IFMAddressTypeV2Country_QNAME, String.class, IFMAddressTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "zipPostcode", scope = IFMAddressTypeV2 .class)
    public JAXBElement<String> createIFMAddressTypeV2ZipPostcode(String value) {
        return new JAXBElement<>(_IFMAddressTypeV2ZipPostcode_QNAME, String.class, IFMAddressTypeV2 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "addressData", scope = IFMUserReferenceTypeV1 .class)
    public JAXBElement<IFMAddressTypeV2> createIFMUserReferenceTypeV1AddressData(IFMAddressTypeV2 value) {
        return new JAXBElement<>(_IFMPartyReferenceTypeV4AddressData_QNAME, IFMAddressTypeV2 .class, IFMUserReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "birthDate", scope = IFMUserReferenceTypeV1 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMUserReferenceTypeV1BirthDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMUserReferenceTypeV1BirthDate_QNAME, XMLGregorianCalendar.class, IFMUserReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMContactReferenceTypeV1 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMContactReferenceTypeV1 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "contactReference", scope = IFMUserReferenceTypeV1 .class)
    public JAXBElement<IFMContactReferenceTypeV1> createIFMUserReferenceTypeV1ContactReference(IFMContactReferenceTypeV1 value) {
        return new JAXBElement<>(_IFMPartyReferenceTypeV4ContactReference_QNAME, IFMContactReferenceTypeV1 .class, IFMUserReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "name", scope = IFMUserReferenceTypeV1 .class)
    public JAXBElement<String> createIFMUserReferenceTypeV1Name(String value) {
        return new JAXBElement<>(_FFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleTypeName_QNAME, String.class, IFMUserReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "onlineServiceJoinDate", scope = IFMUserReferenceTypeV1 .class)
    public JAXBElement<XMLGregorianCalendar> createIFMUserReferenceTypeV1OnlineServiceJoinDate(XMLGregorianCalendar value) {
        return new JAXBElement<>(_IFMPartyReferenceTypeV4OnlineServiceJoinDate_QNAME, XMLGregorianCalendar.class, IFMUserReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMReferenceUpdateDatesTypeV1 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMReferenceUpdateDatesTypeV1 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "referenceUpdateDates", scope = IFMUserReferenceTypeV1 .class)
    public JAXBElement<IFMReferenceUpdateDatesTypeV1> createIFMUserReferenceTypeV1ReferenceUpdateDates(IFMReferenceUpdateDatesTypeV1 value) {
        return new JAXBElement<>(_IFMPartyReferenceTypeV4ReferenceUpdateDates_QNAME, IFMReferenceUpdateDatesTypeV1 .class, IFMUserReferenceTypeV1 .class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMAccountReferenceTypeV4 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMAccountReferenceTypeV4 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "accountReference", scope = TFWSEvaluateGenericV2GenericType.class)
    public JAXBElement<IFMAccountReferenceTypeV4> createTFWSEvaluateGenericV2GenericTypeAccountReference(IFMAccountReferenceTypeV4 value) {
        return new JAXBElement<>(_TFWSEvaluateGenericV2GenericTypeAccountReference_QNAME, IFMAccountReferenceTypeV4 .class, TFWSEvaluateGenericV2GenericType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "addressData", scope = TFWSEvaluateGenericV2GenericType.class)
    public JAXBElement<IFMAddressTypeV2> createTFWSEvaluateGenericV2GenericTypeAddressData(IFMAddressTypeV2 value) {
        return new JAXBElement<>(_IFMPartyReferenceTypeV4AddressData_QNAME, IFMAddressTypeV2 .class, TFWSEvaluateGenericV2GenericType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMAmountTypeV3 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMAmountTypeV3 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "amount", scope = TFWSEvaluateGenericV2GenericType.class)
    public JAXBElement<IFMAmountTypeV3> createTFWSEvaluateGenericV2GenericTypeAmount(IFMAmountTypeV3 value) {
        return new JAXBElement<>(_TFWSEvaluateGenericV2GenericTypeAmount_QNAME, IFMAmountTypeV3 .class, TFWSEvaluateGenericV2GenericType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMBaseTransactionTypeV3 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMBaseTransactionTypeV3 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "baseTransaction", scope = TFWSEvaluateGenericV2GenericType.class)
    public JAXBElement<IFMBaseTransactionTypeV3> createTFWSEvaluateGenericV2GenericTypeBaseTransaction(IFMBaseTransactionTypeV3 value) {
        return new JAXBElement<>(_TFWSEvaluateGenericV2GenericTypeBaseTransaction_QNAME, IFMBaseTransactionTypeV3 .class, TFWSEvaluateGenericV2GenericType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMBulkPaymentMetadataTypeV1 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMBulkPaymentMetadataTypeV1 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "bulkPaymentMetadata", scope = TFWSEvaluateGenericV2GenericType.class)
    public JAXBElement<IFMBulkPaymentMetadataTypeV1> createTFWSEvaluateGenericV2GenericTypeBulkPaymentMetadata(IFMBulkPaymentMetadataTypeV1 value) {
        return new JAXBElement<>(_TFWSEvaluateGenericV2GenericTypeBulkPaymentMetadata_QNAME, IFMBulkPaymentMetadataTypeV1 .class, TFWSEvaluateGenericV2GenericType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMCalculatedOnlineDeviceIdentifiersTypeV1 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMCalculatedOnlineDeviceIdentifiersTypeV1 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "calculatedOnlineDeviceIdentifiers", scope = TFWSEvaluateGenericV2GenericType.class)
    public JAXBElement<IFMCalculatedOnlineDeviceIdentifiersTypeV1> createTFWSEvaluateGenericV2GenericTypeCalculatedOnlineDeviceIdentifiers(IFMCalculatedOnlineDeviceIdentifiersTypeV1 value) {
        return new JAXBElement<>(_TFWSEvaluateGenericV2GenericTypeCalculatedOnlineDeviceIdentifiers_QNAME, IFMCalculatedOnlineDeviceIdentifiersTypeV1 .class, TFWSEvaluateGenericV2GenericType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMCardDeviceTypeV1 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMCardDeviceTypeV1 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cardDevice", scope = TFWSEvaluateGenericV2GenericType.class)
    public JAXBElement<IFMCardDeviceTypeV1> createTFWSEvaluateGenericV2GenericTypeCardDevice(IFMCardDeviceTypeV1 value) {
        return new JAXBElement<>(_TFWSEvaluateGenericV2GenericTypeCardDevice_QNAME, IFMCardDeviceTypeV1 .class, TFWSEvaluateGenericV2GenericType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMCardReferenceTypeV1 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMCardReferenceTypeV1 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cardReference", scope = TFWSEvaluateGenericV2GenericType.class)
    public JAXBElement<IFMCardReferenceTypeV1> createTFWSEvaluateGenericV2GenericTypeCardReference(IFMCardReferenceTypeV1 value) {
        return new JAXBElement<>(_TFWSEvaluateGenericV2GenericTypeCardReference_QNAME, IFMCardReferenceTypeV1 .class, TFWSEvaluateGenericV2GenericType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMCardTransactionTypeV1 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMCardTransactionTypeV1 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "cardTransaction", scope = TFWSEvaluateGenericV2GenericType.class)
    public JAXBElement<IFMCardTransactionTypeV1> createTFWSEvaluateGenericV2GenericTypeCardTransaction(IFMCardTransactionTypeV1 value) {
        return new JAXBElement<>(_TFWSEvaluateGenericV2GenericTypeCardTransaction_QNAME, IFMCardTransactionTypeV1 .class, TFWSEvaluateGenericV2GenericType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMCustomDataTypeV2 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMCustomDataTypeV2 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "customData", scope = TFWSEvaluateGenericV2GenericType.class)
    public JAXBElement<IFMCustomDataTypeV2> createTFWSEvaluateGenericV2GenericTypeCustomData(IFMCustomDataTypeV2 value) {
        return new JAXBElement<>(_TFWSEvaluateGenericV2GenericTypeCustomData_QNAME, IFMCustomDataTypeV2 .class, TFWSEvaluateGenericV2GenericType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMEnrollmentTransactionTypeV1 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMEnrollmentTransactionTypeV1 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "enrollmentTransaction", scope = TFWSEvaluateGenericV2GenericType.class)
    public JAXBElement<IFMEnrollmentTransactionTypeV1> createTFWSEvaluateGenericV2GenericTypeEnrollmentTransaction(IFMEnrollmentTransactionTypeV1 value) {
        return new JAXBElement<>(_TFWSEvaluateGenericV2GenericTypeEnrollmentTransaction_QNAME, IFMEnrollmentTransactionTypeV1 .class, TFWSEvaluateGenericV2GenericType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMBranchReferenceTypeV3 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMBranchReferenceTypeV3 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "externalBranchReference", scope = TFWSEvaluateGenericV2GenericType.class)
    public JAXBElement<IFMBranchReferenceTypeV3> createTFWSEvaluateGenericV2GenericTypeExternalBranchReference(IFMBranchReferenceTypeV3 value) {
        return new JAXBElement<>(_TFWSEvaluateGenericV2GenericTypeExternalBranchReference_QNAME, IFMBranchReferenceTypeV3 .class, TFWSEvaluateGenericV2GenericType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMExternalSystemScoreDataV3 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMExternalSystemScoreDataV3 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "externalSystemScoreData", scope = TFWSEvaluateGenericV2GenericType.class)
    public JAXBElement<IFMExternalSystemScoreDataV3> createTFWSEvaluateGenericV2GenericTypeExternalSystemScoreData(IFMExternalSystemScoreDataV3 value) {
        return new JAXBElement<>(_TFWSEvaluateGenericV2GenericTypeExternalSystemScoreData_QNAME, IFMExternalSystemScoreDataV3 .class, TFWSEvaluateGenericV2GenericType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMBranchReferenceTypeV3 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMBranchReferenceTypeV3 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "holdingBranchReference", scope = TFWSEvaluateGenericV2GenericType.class)
    public JAXBElement<IFMBranchReferenceTypeV3> createTFWSEvaluateGenericV2GenericTypeHoldingBranchReference(IFMBranchReferenceTypeV3 value) {
        return new JAXBElement<>(_TFWSEvaluateGenericV2GenericTypeHoldingBranchReference_QNAME, IFMBranchReferenceTypeV3 .class, TFWSEvaluateGenericV2GenericType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMIdentificationTypeV1 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMIdentificationTypeV1 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "identification", scope = TFWSEvaluateGenericV2GenericType.class)
    public JAXBElement<IFMIdentificationTypeV1> createTFWSEvaluateGenericV2GenericTypeIdentification(IFMIdentificationTypeV1 value) {
        return new JAXBElement<>(_TFWSEvaluateGenericV2GenericTypeIdentification_QNAME, IFMIdentificationTypeV1 .class, TFWSEvaluateGenericV2GenericType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMManagedPayeeTypeV1 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMManagedPayeeTypeV1 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "managedPayee", scope = TFWSEvaluateGenericV2GenericType.class)
    public JAXBElement<IFMManagedPayeeTypeV1> createTFWSEvaluateGenericV2GenericTypeManagedPayee(IFMManagedPayeeTypeV1 value) {
        return new JAXBElement<>(_TFWSEvaluateGenericV2GenericTypeManagedPayee_QNAME, IFMManagedPayeeTypeV1 .class, TFWSEvaluateGenericV2GenericType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMMerchantTransactionTypeV1 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMMerchantTransactionTypeV1 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "merchantTransaction", scope = TFWSEvaluateGenericV2GenericType.class)
    public JAXBElement<IFMMerchantTransactionTypeV1> createTFWSEvaluateGenericV2GenericTypeMerchantTransaction(IFMMerchantTransactionTypeV1 value) {
        return new JAXBElement<>(_TFWSEvaluateGenericV2GenericTypeMerchantTransaction_QNAME, IFMMerchantTransactionTypeV1 .class, TFWSEvaluateGenericV2GenericType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMOnlineSessionTypeV4 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMOnlineSessionTypeV4 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "onlineSession", scope = TFWSEvaluateGenericV2GenericType.class)
    public JAXBElement<IFMOnlineSessionTypeV4> createTFWSEvaluateGenericV2GenericTypeOnlineSession(IFMOnlineSessionTypeV4 value) {
        return new JAXBElement<>(_TFWSEvaluateGenericV2GenericTypeOnlineSession_QNAME, IFMOnlineSessionTypeV4 .class, TFWSEvaluateGenericV2GenericType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMPartyRelationReferenceTypeV1 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMPartyRelationReferenceTypeV1 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "partyRelationReference", scope = TFWSEvaluateGenericV2GenericType.class)
    public JAXBElement<IFMPartyRelationReferenceTypeV1> createTFWSEvaluateGenericV2GenericTypePartyRelationReference(IFMPartyRelationReferenceTypeV1 value) {
        return new JAXBElement<>(_IFMAccountReferenceTypeV4PartyRelationReference_QNAME, IFMPartyRelationReferenceTypeV1 .class, TFWSEvaluateGenericV2GenericType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMPartyReferenceTypeV4 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMPartyReferenceTypeV4 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "partyReference", scope = TFWSEvaluateGenericV2GenericType.class)
    public JAXBElement<IFMPartyReferenceTypeV4> createTFWSEvaluateGenericV2GenericTypePartyReference(IFMPartyReferenceTypeV4 value) {
        return new JAXBElement<>(_TFWSEvaluateGenericV2GenericTypePartyReference_QNAME, IFMPartyReferenceTypeV4 .class, TFWSEvaluateGenericV2GenericType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMRejectDataTypeV2 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMRejectDataTypeV2 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "rejectData", scope = TFWSEvaluateGenericV2GenericType.class)
    public JAXBElement<IFMRejectDataTypeV2> createTFWSEvaluateGenericV2GenericTypeRejectData(IFMRejectDataTypeV2 value) {
        return new JAXBElement<>(_TFWSEvaluateGenericV2GenericTypeRejectData_QNAME, IFMRejectDataTypeV2 .class, TFWSEvaluateGenericV2GenericType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMRemittanceInformationTypeV2 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMRemittanceInformationTypeV2 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "remittanceInformation", scope = TFWSEvaluateGenericV2GenericType.class)
    public JAXBElement<IFMRemittanceInformationTypeV2> createTFWSEvaluateGenericV2GenericTypeRemittanceInformation(IFMRemittanceInformationTypeV2 value) {
        return new JAXBElement<>(_TFWSEvaluateGenericV2GenericTypeRemittanceInformation_QNAME, IFMRemittanceInformationTypeV2 .class, TFWSEvaluateGenericV2GenericType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMRequestForInformationTypeV1 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMRequestForInformationTypeV1 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "requestForInformation", scope = TFWSEvaluateGenericV2GenericType.class)
    public JAXBElement<IFMRequestForInformationTypeV1> createTFWSEvaluateGenericV2GenericTypeRequestForInformation(IFMRequestForInformationTypeV1 value) {
        return new JAXBElement<>(_TFWSEvaluateGenericV2GenericTypeRequestForInformation_QNAME, IFMRequestForInformationTypeV1 .class, TFWSEvaluateGenericV2GenericType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMServicesTransactionTypeV1 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMServicesTransactionTypeV1 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "servicesTransaction", scope = TFWSEvaluateGenericV2GenericType.class)
    public JAXBElement<IFMServicesTransactionTypeV1> createTFWSEvaluateGenericV2GenericTypeServicesTransaction(IFMServicesTransactionTypeV1 value) {
        return new JAXBElement<>(_TFWSEvaluateGenericV2GenericTypeServicesTransaction_QNAME, IFMServicesTransactionTypeV1 .class, TFWSEvaluateGenericV2GenericType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMTrxPartyDataTypeV3 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMTrxPartyDataTypeV3 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "trxPartyData", scope = TFWSEvaluateGenericV2GenericType.class)
    public JAXBElement<IFMTrxPartyDataTypeV3> createTFWSEvaluateGenericV2GenericTypeTrxPartyData(IFMTrxPartyDataTypeV3 value) {
        return new JAXBElement<>(_TFWSEvaluateGenericV2GenericTypeTrxPartyData_QNAME, IFMTrxPartyDataTypeV3 .class, TFWSEvaluateGenericV2GenericType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMUserDefinedComplexTypesV1 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMUserDefinedComplexTypesV1 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "userDefined", scope = TFWSEvaluateGenericV2GenericType.class)
    public JAXBElement<IFMUserDefinedComplexTypesV1> createTFWSEvaluateGenericV2GenericTypeUserDefined(IFMUserDefinedComplexTypesV1 value) {
        return new JAXBElement<>(_TFWSEvaluateGenericV2GenericTypeUserDefined_QNAME, IFMUserDefinedComplexTypesV1 .class, TFWSEvaluateGenericV2GenericType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMUserReferenceTypeV1 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMUserReferenceTypeV1 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "userReference", scope = TFWSEvaluateGenericV2GenericType.class)
    public JAXBElement<IFMUserReferenceTypeV1> createTFWSEvaluateGenericV2GenericTypeUserReference(IFMUserReferenceTypeV1 value) {
        return new JAXBElement<>(_TFWSEvaluateGenericV2GenericTypeUserReference_QNAME, IFMUserReferenceTypeV1 .class, TFWSEvaluateGenericV2GenericType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IFMVersionDataTypeV1 }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IFMVersionDataTypeV1 }{@code >}
     */
    @XmlElementDecl(namespace = "http://eh.actimize.com", name = "versionData", scope = TFWSEvaluateGenericV2GenericType.class)
    public JAXBElement<IFMVersionDataTypeV1> createTFWSEvaluateGenericV2GenericTypeVersionData(IFMVersionDataTypeV1 value) {
        return new JAXBElement<>(_TFWSEvaluateGenericV2GenericTypeVersionData_QNAME, IFMVersionDataTypeV1 .class, TFWSEvaluateGenericV2GenericType.class, value);
    }

}
