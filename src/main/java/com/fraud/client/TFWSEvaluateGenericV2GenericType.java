
package com.fraud.client;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for TF_WS_evaluateGeneric_V2_Generic_Type complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="TF_WS_evaluateGeneric_V2_Generic_Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="accountReference" type="{http://eh.actimize.com}IFMAccountReferenceType_V4" minOccurs="0"/>
 *         <element name="addressData" type="{http://eh.actimize.com}IFMAddressType_V2" minOccurs="0"/>
 *         <element name="amount" type="{http://eh.actimize.com}IFMAmountType_V3" minOccurs="0"/>
 *         <element name="baseTransaction" type="{http://eh.actimize.com}IFMBaseTransactionType_V3" minOccurs="0"/>
 *         <element name="bulkPaymentMetadata" type="{http://eh.actimize.com}IFMBulkPaymentMetadataType_V1" minOccurs="0"/>
 *         <element name="calculatedOnlineDeviceIdentifiers" type="{http://eh.actimize.com}IFMCalculatedOnlineDeviceIdentifiersType_V1" minOccurs="0"/>
 *         <element name="cardDevice" type="{http://eh.actimize.com}IFMCardDeviceType_V1" minOccurs="0"/>
 *         <element name="cardReference" type="{http://eh.actimize.com}IFMCardReferenceType_V1" minOccurs="0"/>
 *         <element name="cardTransaction" type="{http://eh.actimize.com}IFMCardTransactionType_V1" minOccurs="0"/>
 *         <element name="customData" type="{http://eh.actimize.com}IFMCustomDataType_V2" minOccurs="0"/>
 *         <element name="enrollmentTransaction" type="{http://eh.actimize.com}IFMEnrollmentTransactionType_V1" minOccurs="0"/>
 *         <element name="externalBranchReference" type="{http://eh.actimize.com}IFMBranchReferenceType_V3" minOccurs="0"/>
 *         <element name="externalSystemScoreData" type="{http://eh.actimize.com}IFMExternalSystemScoreData_V3" minOccurs="0"/>
 *         <element name="holdingBranchReference" type="{http://eh.actimize.com}IFMBranchReferenceType_V3" minOccurs="0"/>
 *         <element name="identification" type="{http://eh.actimize.com}IFMIdentificationType_V1" minOccurs="0"/>
 *         <element name="managedPayee" type="{http://eh.actimize.com}IFMManagedPayeeType_V1" minOccurs="0"/>
 *         <element name="merchantTransaction" type="{http://eh.actimize.com}IFMMerchantTransactionType_V1" minOccurs="0"/>
 *         <element name="onlineSession" type="{http://eh.actimize.com}IFMOnlineSessionType_V4" minOccurs="0"/>
 *         <element name="partyRelationReference" type="{http://eh.actimize.com}IFMPartyRelationReferenceType_V1" minOccurs="0"/>
 *         <element name="partyReference" type="{http://eh.actimize.com}IFMPartyReferenceType_V4" minOccurs="0"/>
 *         <element name="rejectData" type="{http://eh.actimize.com}IFMRejectDataType_V2" minOccurs="0"/>
 *         <element name="remittanceInformation" type="{http://eh.actimize.com}IFMRemittanceInformationType_V2" minOccurs="0"/>
 *         <element name="requestForInformation" type="{http://eh.actimize.com}IFMRequestForInformationType_V1" minOccurs="0"/>
 *         <element name="servicesTransaction" type="{http://eh.actimize.com}IFMServicesTransactionType_V1" minOccurs="0"/>
 *         <element name="trxPartyData" type="{http://eh.actimize.com}IFMTrxPartyDataType_V3" minOccurs="0"/>
 *         <element name="userDefined" type="{http://eh.actimize.com}IFMUserDefinedComplexTypes_V1" minOccurs="0"/>
 *         <element name="userReference" type="{http://eh.actimize.com}IFMUserReferenceType_V1" minOccurs="0"/>
 *         <element name="versionData" type="{http://eh.actimize.com}IFMVersionDataType_V1" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TF_WS_evaluateGeneric_V2_Generic_Type", propOrder = {
    "accountReference",
    "addressData",
    "amount",
    "baseTransaction",
    "bulkPaymentMetadata",
    "calculatedOnlineDeviceIdentifiers",
    "cardDevice",
    "cardReference",
    "cardTransaction",
    "customData",
    "enrollmentTransaction",
    "externalBranchReference",
    "externalSystemScoreData",
    "holdingBranchReference",
    "identification",
    "managedPayee",
    "merchantTransaction",
    "onlineSession",
    "partyRelationReference",
    "partyReference",
    "rejectData",
    "remittanceInformation",
    "requestForInformation",
    "servicesTransaction",
    "trxPartyData",
    "userDefined",
    "userReference",
    "versionData"
})
public class TFWSEvaluateGenericV2GenericType {

    @XmlElementRef(name = "accountReference", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMAccountReferenceTypeV4> accountReference;
    @XmlElementRef(name = "addressData", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMAddressTypeV2> addressData;
    @XmlElementRef(name = "amount", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMAmountTypeV3> amount;
    @XmlElementRef(name = "baseTransaction", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMBaseTransactionTypeV3> baseTransaction;
    @XmlElementRef(name = "bulkPaymentMetadata", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMBulkPaymentMetadataTypeV1> bulkPaymentMetadata;
    @XmlElementRef(name = "calculatedOnlineDeviceIdentifiers", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMCalculatedOnlineDeviceIdentifiersTypeV1> calculatedOnlineDeviceIdentifiers;
    @XmlElementRef(name = "cardDevice", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMCardDeviceTypeV1> cardDevice;
    @XmlElementRef(name = "cardReference", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMCardReferenceTypeV1> cardReference;
    @XmlElementRef(name = "cardTransaction", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMCardTransactionTypeV1> cardTransaction;
    @XmlElementRef(name = "customData", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMCustomDataTypeV2> customData;
    @XmlElementRef(name = "enrollmentTransaction", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMEnrollmentTransactionTypeV1> enrollmentTransaction;
    @XmlElementRef(name = "externalBranchReference", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMBranchReferenceTypeV3> externalBranchReference;
    @XmlElementRef(name = "externalSystemScoreData", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMExternalSystemScoreDataV3> externalSystemScoreData;
    @XmlElementRef(name = "holdingBranchReference", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMBranchReferenceTypeV3> holdingBranchReference;
    @XmlElementRef(name = "identification", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMIdentificationTypeV1> identification;
    @XmlElementRef(name = "managedPayee", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMManagedPayeeTypeV1> managedPayee;
    @XmlElementRef(name = "merchantTransaction", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMMerchantTransactionTypeV1> merchantTransaction;
    @XmlElementRef(name = "onlineSession", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMOnlineSessionTypeV4> onlineSession;
    @XmlElementRef(name = "partyRelationReference", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMPartyRelationReferenceTypeV1> partyRelationReference;
    @XmlElementRef(name = "partyReference", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMPartyReferenceTypeV4> partyReference;
    @XmlElementRef(name = "rejectData", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMRejectDataTypeV2> rejectData;
    @XmlElementRef(name = "remittanceInformation", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMRemittanceInformationTypeV2> remittanceInformation;
    @XmlElementRef(name = "requestForInformation", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMRequestForInformationTypeV1> requestForInformation;
    @XmlElementRef(name = "servicesTransaction", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMServicesTransactionTypeV1> servicesTransaction;
    @XmlElementRef(name = "trxPartyData", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMTrxPartyDataTypeV3> trxPartyData;
    @XmlElementRef(name = "userDefined", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMUserDefinedComplexTypesV1> userDefined;
    @XmlElementRef(name = "userReference", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMUserReferenceTypeV1> userReference;
    @XmlElementRef(name = "versionData", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMVersionDataTypeV1> versionData;

    /**
     * Gets the value of the accountReference property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMAccountReferenceTypeV4 }{@code >}
     *     
     */
    public JAXBElement<IFMAccountReferenceTypeV4> getAccountReference() {
        return accountReference;
    }

    /**
     * Sets the value of the accountReference property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMAccountReferenceTypeV4 }{@code >}
     *     
     */
    public void setAccountReference(JAXBElement<IFMAccountReferenceTypeV4> value) {
        this.accountReference = value;
    }

    /**
     * Gets the value of the addressData property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     *     
     */
    public JAXBElement<IFMAddressTypeV2> getAddressData() {
        return addressData;
    }

    /**
     * Sets the value of the addressData property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     *     
     */
    public void setAddressData(JAXBElement<IFMAddressTypeV2> value) {
        this.addressData = value;
    }

    /**
     * Gets the value of the amount property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMAmountTypeV3 }{@code >}
     *     
     */
    public JAXBElement<IFMAmountTypeV3> getAmount() {
        return amount;
    }

    /**
     * Sets the value of the amount property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMAmountTypeV3 }{@code >}
     *     
     */
    public void setAmount(JAXBElement<IFMAmountTypeV3> value) {
        this.amount = value;
    }

    /**
     * Gets the value of the baseTransaction property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMBaseTransactionTypeV3 }{@code >}
     *     
     */
    public JAXBElement<IFMBaseTransactionTypeV3> getBaseTransaction() {
        return baseTransaction;
    }

    /**
     * Sets the value of the baseTransaction property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMBaseTransactionTypeV3 }{@code >}
     *     
     */
    public void setBaseTransaction(JAXBElement<IFMBaseTransactionTypeV3> value) {
        this.baseTransaction = value;
    }

    /**
     * Gets the value of the bulkPaymentMetadata property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMBulkPaymentMetadataTypeV1 }{@code >}
     *     
     */
    public JAXBElement<IFMBulkPaymentMetadataTypeV1> getBulkPaymentMetadata() {
        return bulkPaymentMetadata;
    }

    /**
     * Sets the value of the bulkPaymentMetadata property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMBulkPaymentMetadataTypeV1 }{@code >}
     *     
     */
    public void setBulkPaymentMetadata(JAXBElement<IFMBulkPaymentMetadataTypeV1> value) {
        this.bulkPaymentMetadata = value;
    }

    /**
     * Gets the value of the calculatedOnlineDeviceIdentifiers property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMCalculatedOnlineDeviceIdentifiersTypeV1 }{@code >}
     *     
     */
    public JAXBElement<IFMCalculatedOnlineDeviceIdentifiersTypeV1> getCalculatedOnlineDeviceIdentifiers() {
        return calculatedOnlineDeviceIdentifiers;
    }

    /**
     * Sets the value of the calculatedOnlineDeviceIdentifiers property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMCalculatedOnlineDeviceIdentifiersTypeV1 }{@code >}
     *     
     */
    public void setCalculatedOnlineDeviceIdentifiers(JAXBElement<IFMCalculatedOnlineDeviceIdentifiersTypeV1> value) {
        this.calculatedOnlineDeviceIdentifiers = value;
    }

    /**
     * Gets the value of the cardDevice property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMCardDeviceTypeV1 }{@code >}
     *     
     */
    public JAXBElement<IFMCardDeviceTypeV1> getCardDevice() {
        return cardDevice;
    }

    /**
     * Sets the value of the cardDevice property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMCardDeviceTypeV1 }{@code >}
     *     
     */
    public void setCardDevice(JAXBElement<IFMCardDeviceTypeV1> value) {
        this.cardDevice = value;
    }

    /**
     * Gets the value of the cardReference property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMCardReferenceTypeV1 }{@code >}
     *     
     */
    public JAXBElement<IFMCardReferenceTypeV1> getCardReference() {
        return cardReference;
    }

    /**
     * Sets the value of the cardReference property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMCardReferenceTypeV1 }{@code >}
     *     
     */
    public void setCardReference(JAXBElement<IFMCardReferenceTypeV1> value) {
        this.cardReference = value;
    }

    /**
     * Gets the value of the cardTransaction property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMCardTransactionTypeV1 }{@code >}
     *     
     */
    public JAXBElement<IFMCardTransactionTypeV1> getCardTransaction() {
        return cardTransaction;
    }

    /**
     * Sets the value of the cardTransaction property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMCardTransactionTypeV1 }{@code >}
     *     
     */
    public void setCardTransaction(JAXBElement<IFMCardTransactionTypeV1> value) {
        this.cardTransaction = value;
    }

    /**
     * Gets the value of the customData property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMCustomDataTypeV2 }{@code >}
     *     
     */
    public JAXBElement<IFMCustomDataTypeV2> getCustomData() {
        return customData;
    }

    /**
     * Sets the value of the customData property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMCustomDataTypeV2 }{@code >}
     *     
     */
    public void setCustomData(JAXBElement<IFMCustomDataTypeV2> value) {
        this.customData = value;
    }

    /**
     * Gets the value of the enrollmentTransaction property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMEnrollmentTransactionTypeV1 }{@code >}
     *     
     */
    public JAXBElement<IFMEnrollmentTransactionTypeV1> getEnrollmentTransaction() {
        return enrollmentTransaction;
    }

    /**
     * Sets the value of the enrollmentTransaction property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMEnrollmentTransactionTypeV1 }{@code >}
     *     
     */
    public void setEnrollmentTransaction(JAXBElement<IFMEnrollmentTransactionTypeV1> value) {
        this.enrollmentTransaction = value;
    }

    /**
     * Gets the value of the externalBranchReference property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMBranchReferenceTypeV3 }{@code >}
     *     
     */
    public JAXBElement<IFMBranchReferenceTypeV3> getExternalBranchReference() {
        return externalBranchReference;
    }

    /**
     * Sets the value of the externalBranchReference property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMBranchReferenceTypeV3 }{@code >}
     *     
     */
    public void setExternalBranchReference(JAXBElement<IFMBranchReferenceTypeV3> value) {
        this.externalBranchReference = value;
    }

    /**
     * Gets the value of the externalSystemScoreData property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMExternalSystemScoreDataV3 }{@code >}
     *     
     */
    public JAXBElement<IFMExternalSystemScoreDataV3> getExternalSystemScoreData() {
        return externalSystemScoreData;
    }

    /**
     * Sets the value of the externalSystemScoreData property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMExternalSystemScoreDataV3 }{@code >}
     *     
     */
    public void setExternalSystemScoreData(JAXBElement<IFMExternalSystemScoreDataV3> value) {
        this.externalSystemScoreData = value;
    }

    /**
     * Gets the value of the holdingBranchReference property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMBranchReferenceTypeV3 }{@code >}
     *     
     */
    public JAXBElement<IFMBranchReferenceTypeV3> getHoldingBranchReference() {
        return holdingBranchReference;
    }

    /**
     * Sets the value of the holdingBranchReference property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMBranchReferenceTypeV3 }{@code >}
     *     
     */
    public void setHoldingBranchReference(JAXBElement<IFMBranchReferenceTypeV3> value) {
        this.holdingBranchReference = value;
    }

    /**
     * Gets the value of the identification property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMIdentificationTypeV1 }{@code >}
     *     
     */
    public JAXBElement<IFMIdentificationTypeV1> getIdentification() {
        return identification;
    }

    /**
     * Sets the value of the identification property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMIdentificationTypeV1 }{@code >}
     *     
     */
    public void setIdentification(JAXBElement<IFMIdentificationTypeV1> value) {
        this.identification = value;
    }

    /**
     * Gets the value of the managedPayee property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMManagedPayeeTypeV1 }{@code >}
     *     
     */
    public JAXBElement<IFMManagedPayeeTypeV1> getManagedPayee() {
        return managedPayee;
    }

    /**
     * Sets the value of the managedPayee property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMManagedPayeeTypeV1 }{@code >}
     *     
     */
    public void setManagedPayee(JAXBElement<IFMManagedPayeeTypeV1> value) {
        this.managedPayee = value;
    }

    /**
     * Gets the value of the merchantTransaction property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMMerchantTransactionTypeV1 }{@code >}
     *     
     */
    public JAXBElement<IFMMerchantTransactionTypeV1> getMerchantTransaction() {
        return merchantTransaction;
    }

    /**
     * Sets the value of the merchantTransaction property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMMerchantTransactionTypeV1 }{@code >}
     *     
     */
    public void setMerchantTransaction(JAXBElement<IFMMerchantTransactionTypeV1> value) {
        this.merchantTransaction = value;
    }

    /**
     * Gets the value of the onlineSession property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMOnlineSessionTypeV4 }{@code >}
     *     
     */
    public JAXBElement<IFMOnlineSessionTypeV4> getOnlineSession() {
        return onlineSession;
    }

    /**
     * Sets the value of the onlineSession property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMOnlineSessionTypeV4 }{@code >}
     *     
     */
    public void setOnlineSession(JAXBElement<IFMOnlineSessionTypeV4> value) {
        this.onlineSession = value;
    }

    /**
     * Gets the value of the partyRelationReference property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMPartyRelationReferenceTypeV1 }{@code >}
     *     
     */
    public JAXBElement<IFMPartyRelationReferenceTypeV1> getPartyRelationReference() {
        return partyRelationReference;
    }

    /**
     * Sets the value of the partyRelationReference property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMPartyRelationReferenceTypeV1 }{@code >}
     *     
     */
    public void setPartyRelationReference(JAXBElement<IFMPartyRelationReferenceTypeV1> value) {
        this.partyRelationReference = value;
    }

    /**
     * Gets the value of the partyReference property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMPartyReferenceTypeV4 }{@code >}
     *     
     */
    public JAXBElement<IFMPartyReferenceTypeV4> getPartyReference() {
        return partyReference;
    }

    /**
     * Sets the value of the partyReference property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMPartyReferenceTypeV4 }{@code >}
     *     
     */
    public void setPartyReference(JAXBElement<IFMPartyReferenceTypeV4> value) {
        this.partyReference = value;
    }

    /**
     * Gets the value of the rejectData property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMRejectDataTypeV2 }{@code >}
     *     
     */
    public JAXBElement<IFMRejectDataTypeV2> getRejectData() {
        return rejectData;
    }

    /**
     * Sets the value of the rejectData property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMRejectDataTypeV2 }{@code >}
     *     
     */
    public void setRejectData(JAXBElement<IFMRejectDataTypeV2> value) {
        this.rejectData = value;
    }

    /**
     * Gets the value of the remittanceInformation property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMRemittanceInformationTypeV2 }{@code >}
     *     
     */
    public JAXBElement<IFMRemittanceInformationTypeV2> getRemittanceInformation() {
        return remittanceInformation;
    }

    /**
     * Sets the value of the remittanceInformation property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMRemittanceInformationTypeV2 }{@code >}
     *     
     */
    public void setRemittanceInformation(JAXBElement<IFMRemittanceInformationTypeV2> value) {
        this.remittanceInformation = value;
    }

    /**
     * Gets the value of the requestForInformation property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMRequestForInformationTypeV1 }{@code >}
     *     
     */
    public JAXBElement<IFMRequestForInformationTypeV1> getRequestForInformation() {
        return requestForInformation;
    }

    /**
     * Sets the value of the requestForInformation property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMRequestForInformationTypeV1 }{@code >}
     *     
     */
    public void setRequestForInformation(JAXBElement<IFMRequestForInformationTypeV1> value) {
        this.requestForInformation = value;
    }

    /**
     * Gets the value of the servicesTransaction property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMServicesTransactionTypeV1 }{@code >}
     *     
     */
    public JAXBElement<IFMServicesTransactionTypeV1> getServicesTransaction() {
        return servicesTransaction;
    }

    /**
     * Sets the value of the servicesTransaction property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMServicesTransactionTypeV1 }{@code >}
     *     
     */
    public void setServicesTransaction(JAXBElement<IFMServicesTransactionTypeV1> value) {
        this.servicesTransaction = value;
    }

    /**
     * Gets the value of the trxPartyData property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMTrxPartyDataTypeV3 }{@code >}
     *     
     */
    public JAXBElement<IFMTrxPartyDataTypeV3> getTrxPartyData() {
        return trxPartyData;
    }

    /**
     * Sets the value of the trxPartyData property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMTrxPartyDataTypeV3 }{@code >}
     *     
     */
    public void setTrxPartyData(JAXBElement<IFMTrxPartyDataTypeV3> value) {
        this.trxPartyData = value;
    }

    /**
     * Gets the value of the userDefined property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMUserDefinedComplexTypesV1 }{@code >}
     *     
     */
    public JAXBElement<IFMUserDefinedComplexTypesV1> getUserDefined() {
        return userDefined;
    }

    /**
     * Sets the value of the userDefined property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMUserDefinedComplexTypesV1 }{@code >}
     *     
     */
    public void setUserDefined(JAXBElement<IFMUserDefinedComplexTypesV1> value) {
        this.userDefined = value;
    }

    /**
     * Gets the value of the userReference property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMUserReferenceTypeV1 }{@code >}
     *     
     */
    public JAXBElement<IFMUserReferenceTypeV1> getUserReference() {
        return userReference;
    }

    /**
     * Sets the value of the userReference property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMUserReferenceTypeV1 }{@code >}
     *     
     */
    public void setUserReference(JAXBElement<IFMUserReferenceTypeV1> value) {
        this.userReference = value;
    }

    /**
     * Gets the value of the versionData property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMVersionDataTypeV1 }{@code >}
     *     
     */
    public JAXBElement<IFMVersionDataTypeV1> getVersionData() {
        return versionData;
    }

    /**
     * Sets the value of the versionData property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMVersionDataTypeV1 }{@code >}
     *     
     */
    public void setVersionData(JAXBElement<IFMVersionDataTypeV1> value) {
        this.versionData = value;
    }

}
