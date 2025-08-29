
package com.fraud.client;

import java.math.BigDecimal;
import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMCardTransactionType_V1 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMCardTransactionType_V1">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="applicationInterchangeProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="applicationTransactionCounter" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         <element name="applicationVersionNumber" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         <element name="authenticationMethodUsed" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="authorizationDecisionCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="authorizationResponseCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="cardholderVerificationMethodList" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="cvmCd" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         <element name="cvmConditionCd" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         <element name="cvmResultsCd" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         <element name="feeAmountInOriginalCurrency" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="feeAmtInNormalizedCurrency" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="isContactlessCardContactedTransaction" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="isSingleUsePANTransaction" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="memberId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="messagePurpose" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="messageType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="pinUpdateDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="processingIndicatorCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="recurringPaymentIndicator" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="recurringTransactionResults" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         <element name="terminalVerificationResults" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="track1Name" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="track2EquivalentData" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="track1_2_Indicator" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="transactionSequenceCounter" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="transactionIdEMVTransactionCd" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         <element name="unstructuredEMVData" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="verificationCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="verificationPresence" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="verificationTypeCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMCardTransactionType_V1", propOrder = {
    "applicationInterchangeProfile",
    "applicationTransactionCounter",
    "applicationVersionNumber",
    "authenticationMethodUsed",
    "authorizationDecisionCd",
    "authorizationResponseCd",
    "cardholderVerificationMethodList",
    "cvmCd",
    "cvmConditionCd",
    "cvmResultsCd",
    "feeAmountInOriginalCurrency",
    "feeAmtInNormalizedCurrency",
    "isContactlessCardContactedTransaction",
    "isSingleUsePANTransaction",
    "memberId",
    "messagePurpose",
    "messageType",
    "pinUpdateDate",
    "processingIndicatorCd",
    "recurringPaymentIndicator",
    "recurringTransactionResults",
    "terminalVerificationResults",
    "track1Name",
    "track2EquivalentData",
    "track12Indicator",
    "transactionSequenceCounter",
    "transactionIdEMVTransactionCd",
    "unstructuredEMVData",
    "verificationCd",
    "verificationPresence",
    "verificationTypeCd"
})
public class IFMCardTransactionTypeV1 {

    @XmlElementRef(name = "applicationInterchangeProfile", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> applicationInterchangeProfile;
    @XmlElementRef(name = "applicationTransactionCounter", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> applicationTransactionCounter;
    @XmlElementRef(name = "applicationVersionNumber", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> applicationVersionNumber;
    @XmlElementRef(name = "authenticationMethodUsed", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> authenticationMethodUsed;
    @XmlElementRef(name = "authorizationDecisionCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> authorizationDecisionCd;
    @XmlElementRef(name = "authorizationResponseCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> authorizationResponseCd;
    @XmlElementRef(name = "cardholderVerificationMethodList", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> cardholderVerificationMethodList;
    @XmlElementRef(name = "cvmCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> cvmCd;
    @XmlElementRef(name = "cvmConditionCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> cvmConditionCd;
    @XmlElementRef(name = "cvmResultsCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> cvmResultsCd;
    @XmlElementRef(name = "feeAmountInOriginalCurrency", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> feeAmountInOriginalCurrency;
    @XmlElementRef(name = "feeAmtInNormalizedCurrency", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> feeAmtInNormalizedCurrency;
    @XmlElementRef(name = "isContactlessCardContactedTransaction", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> isContactlessCardContactedTransaction;
    @XmlElementRef(name = "isSingleUsePANTransaction", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> isSingleUsePANTransaction;
    @XmlElementRef(name = "memberId", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> memberId;
    @XmlElementRef(name = "messagePurpose", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> messagePurpose;
    @XmlElementRef(name = "messageType", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> messageType;
    @XmlElementRef(name = "pinUpdateDate", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> pinUpdateDate;
    @XmlElementRef(name = "processingIndicatorCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> processingIndicatorCd;
    @XmlElementRef(name = "recurringPaymentIndicator", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> recurringPaymentIndicator;
    @XmlElementRef(name = "recurringTransactionResults", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> recurringTransactionResults;
    @XmlElementRef(name = "terminalVerificationResults", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> terminalVerificationResults;
    @XmlElementRef(name = "track1Name", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> track1Name;
    @XmlElementRef(name = "track2EquivalentData", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> track2EquivalentData;
    @XmlElementRef(name = "track1_2_Indicator", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> track12Indicator;
    @XmlElementRef(name = "transactionSequenceCounter", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> transactionSequenceCounter;
    @XmlElementRef(name = "transactionIdEMVTransactionCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> transactionIdEMVTransactionCd;
    @XmlElementRef(name = "unstructuredEMVData", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> unstructuredEMVData;
    @XmlElementRef(name = "verificationCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> verificationCd;
    @XmlElementRef(name = "verificationPresence", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> verificationPresence;
    @XmlElementRef(name = "verificationTypeCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> verificationTypeCd;

    /**
     * Gets the value of the applicationInterchangeProfile property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getApplicationInterchangeProfile() {
        return applicationInterchangeProfile;
    }

    /**
     * Sets the value of the applicationInterchangeProfile property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setApplicationInterchangeProfile(JAXBElement<String> value) {
        this.applicationInterchangeProfile = value;
    }

    /**
     * Gets the value of the applicationTransactionCounter property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getApplicationTransactionCounter() {
        return applicationTransactionCounter;
    }

    /**
     * Sets the value of the applicationTransactionCounter property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setApplicationTransactionCounter(JAXBElement<Integer> value) {
        this.applicationTransactionCounter = value;
    }

    /**
     * Gets the value of the applicationVersionNumber property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getApplicationVersionNumber() {
        return applicationVersionNumber;
    }

    /**
     * Sets the value of the applicationVersionNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setApplicationVersionNumber(JAXBElement<Integer> value) {
        this.applicationVersionNumber = value;
    }

    /**
     * Gets the value of the authenticationMethodUsed property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getAuthenticationMethodUsed() {
        return authenticationMethodUsed;
    }

    /**
     * Sets the value of the authenticationMethodUsed property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAuthenticationMethodUsed(JAXBElement<String> value) {
        this.authenticationMethodUsed = value;
    }

    /**
     * Gets the value of the authorizationDecisionCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getAuthorizationDecisionCd() {
        return authorizationDecisionCd;
    }

    /**
     * Sets the value of the authorizationDecisionCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAuthorizationDecisionCd(JAXBElement<String> value) {
        this.authorizationDecisionCd = value;
    }

    /**
     * Gets the value of the authorizationResponseCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getAuthorizationResponseCd() {
        return authorizationResponseCd;
    }

    /**
     * Sets the value of the authorizationResponseCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAuthorizationResponseCd(JAXBElement<String> value) {
        this.authorizationResponseCd = value;
    }

    /**
     * Gets the value of the cardholderVerificationMethodList property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getCardholderVerificationMethodList() {
        return cardholderVerificationMethodList;
    }

    /**
     * Sets the value of the cardholderVerificationMethodList property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCardholderVerificationMethodList(JAXBElement<String> value) {
        this.cardholderVerificationMethodList = value;
    }

    /**
     * Gets the value of the cvmCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getCvmCd() {
        return cvmCd;
    }

    /**
     * Sets the value of the cvmCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setCvmCd(JAXBElement<Integer> value) {
        this.cvmCd = value;
    }

    /**
     * Gets the value of the cvmConditionCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getCvmConditionCd() {
        return cvmConditionCd;
    }

    /**
     * Sets the value of the cvmConditionCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setCvmConditionCd(JAXBElement<Integer> value) {
        this.cvmConditionCd = value;
    }

    /**
     * Gets the value of the cvmResultsCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getCvmResultsCd() {
        return cvmResultsCd;
    }

    /**
     * Sets the value of the cvmResultsCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setCvmResultsCd(JAXBElement<Integer> value) {
        this.cvmResultsCd = value;
    }

    /**
     * Gets the value of the feeAmountInOriginalCurrency property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getFeeAmountInOriginalCurrency() {
        return feeAmountInOriginalCurrency;
    }

    /**
     * Sets the value of the feeAmountInOriginalCurrency property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setFeeAmountInOriginalCurrency(JAXBElement<BigDecimal> value) {
        this.feeAmountInOriginalCurrency = value;
    }

    /**
     * Gets the value of the feeAmtInNormalizedCurrency property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getFeeAmtInNormalizedCurrency() {
        return feeAmtInNormalizedCurrency;
    }

    /**
     * Sets the value of the feeAmtInNormalizedCurrency property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setFeeAmtInNormalizedCurrency(JAXBElement<BigDecimal> value) {
        this.feeAmtInNormalizedCurrency = value;
    }

    /**
     * Gets the value of the isContactlessCardContactedTransaction property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getIsContactlessCardContactedTransaction() {
        return isContactlessCardContactedTransaction;
    }

    /**
     * Sets the value of the isContactlessCardContactedTransaction property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setIsContactlessCardContactedTransaction(JAXBElement<Boolean> value) {
        this.isContactlessCardContactedTransaction = value;
    }

    /**
     * Gets the value of the isSingleUsePANTransaction property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getIsSingleUsePANTransaction() {
        return isSingleUsePANTransaction;
    }

    /**
     * Sets the value of the isSingleUsePANTransaction property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setIsSingleUsePANTransaction(JAXBElement<Boolean> value) {
        this.isSingleUsePANTransaction = value;
    }

    /**
     * Gets the value of the memberId property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getMemberId() {
        return memberId;
    }

    /**
     * Sets the value of the memberId property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMemberId(JAXBElement<String> value) {
        this.memberId = value;
    }

    /**
     * Gets the value of the messagePurpose property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getMessagePurpose() {
        return messagePurpose;
    }

    /**
     * Sets the value of the messagePurpose property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMessagePurpose(JAXBElement<String> value) {
        this.messagePurpose = value;
    }

    /**
     * Gets the value of the messageType property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getMessageType() {
        return messageType;
    }

    /**
     * Sets the value of the messageType property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMessageType(JAXBElement<String> value) {
        this.messageType = value;
    }

    /**
     * Gets the value of the pinUpdateDate property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getPinUpdateDate() {
        return pinUpdateDate;
    }

    /**
     * Sets the value of the pinUpdateDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setPinUpdateDate(JAXBElement<XMLGregorianCalendar> value) {
        this.pinUpdateDate = value;
    }

    /**
     * Gets the value of the processingIndicatorCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getProcessingIndicatorCd() {
        return processingIndicatorCd;
    }

    /**
     * Sets the value of the processingIndicatorCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setProcessingIndicatorCd(JAXBElement<String> value) {
        this.processingIndicatorCd = value;
    }

    /**
     * Gets the value of the recurringPaymentIndicator property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getRecurringPaymentIndicator() {
        return recurringPaymentIndicator;
    }

    /**
     * Sets the value of the recurringPaymentIndicator property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setRecurringPaymentIndicator(JAXBElement<String> value) {
        this.recurringPaymentIndicator = value;
    }

    /**
     * Gets the value of the recurringTransactionResults property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getRecurringTransactionResults() {
        return recurringTransactionResults;
    }

    /**
     * Sets the value of the recurringTransactionResults property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setRecurringTransactionResults(JAXBElement<Integer> value) {
        this.recurringTransactionResults = value;
    }

    /**
     * Gets the value of the terminalVerificationResults property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getTerminalVerificationResults() {
        return terminalVerificationResults;
    }

    /**
     * Sets the value of the terminalVerificationResults property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTerminalVerificationResults(JAXBElement<String> value) {
        this.terminalVerificationResults = value;
    }

    /**
     * Gets the value of the track1Name property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getTrack1Name() {
        return track1Name;
    }

    /**
     * Sets the value of the track1Name property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTrack1Name(JAXBElement<String> value) {
        this.track1Name = value;
    }

    /**
     * Gets the value of the track2EquivalentData property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getTrack2EquivalentData() {
        return track2EquivalentData;
    }

    /**
     * Sets the value of the track2EquivalentData property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTrack2EquivalentData(JAXBElement<String> value) {
        this.track2EquivalentData = value;
    }

    /**
     * Gets the value of the track12Indicator property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getTrack12Indicator() {
        return track12Indicator;
    }

    /**
     * Sets the value of the track12Indicator property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTrack12Indicator(JAXBElement<String> value) {
        this.track12Indicator = value;
    }

    /**
     * Gets the value of the transactionSequenceCounter property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getTransactionSequenceCounter() {
        return transactionSequenceCounter;
    }

    /**
     * Sets the value of the transactionSequenceCounter property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTransactionSequenceCounter(JAXBElement<String> value) {
        this.transactionSequenceCounter = value;
    }

    /**
     * Gets the value of the transactionIdEMVTransactionCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getTransactionIdEMVTransactionCd() {
        return transactionIdEMVTransactionCd;
    }

    /**
     * Sets the value of the transactionIdEMVTransactionCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setTransactionIdEMVTransactionCd(JAXBElement<Integer> value) {
        this.transactionIdEMVTransactionCd = value;
    }

    /**
     * Gets the value of the unstructuredEMVData property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getUnstructuredEMVData() {
        return unstructuredEMVData;
    }

    /**
     * Sets the value of the unstructuredEMVData property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setUnstructuredEMVData(JAXBElement<String> value) {
        this.unstructuredEMVData = value;
    }

    /**
     * Gets the value of the verificationCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getVerificationCd() {
        return verificationCd;
    }

    /**
     * Sets the value of the verificationCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setVerificationCd(JAXBElement<String> value) {
        this.verificationCd = value;
    }

    /**
     * Gets the value of the verificationPresence property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getVerificationPresence() {
        return verificationPresence;
    }

    /**
     * Sets the value of the verificationPresence property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setVerificationPresence(JAXBElement<String> value) {
        this.verificationPresence = value;
    }

    /**
     * Gets the value of the verificationTypeCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getVerificationTypeCd() {
        return verificationTypeCd;
    }

    /**
     * Sets the value of the verificationTypeCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setVerificationTypeCd(JAXBElement<String> value) {
        this.verificationTypeCd = value;
    }

}
