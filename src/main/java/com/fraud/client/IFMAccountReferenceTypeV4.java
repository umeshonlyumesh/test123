
package com.fraud.client;

import java.math.BigDecimal;
import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMAccountReferenceType_V4 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMAccountReferenceType_V4">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="accountName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="accountStatementGenerationDayOfMonth" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         <element name="accountType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="addressData" type="{http://eh.actimize.com}IFMAddressType_V2" minOccurs="0"/>
 *         <element name="contactReference" type="{http://eh.actimize.com}IFMContactReferenceType_V1" minOccurs="0"/>
 *         <element name="holdingBranchKey" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="isEmployeeOwned" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="isPositivePay" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="isSweepAccount" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="numberOfRelatedParties" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         <element name="openDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="openingBranchKey" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="openingChannelCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="overdraftLimit" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="partyRelationReference" type="{http://eh.actimize.com}IFMPartyRelationReferenceType_V1" minOccurs="0"/>
 *         <element name="primaryPartyKey" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="referenceUpdateDate" type="{http://eh.actimize.com}IFMReferenceUpdateDatesType_V1" minOccurs="0"/>
 *         <element name="renewalDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="status" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMAccountReferenceType_V4", propOrder = {
    "accountName",
    "accountStatementGenerationDayOfMonth",
    "accountType",
    "addressData",
    "contactReference",
    "holdingBranchKey",
    "isEmployeeOwned",
    "isPositivePay",
    "isSweepAccount",
    "numberOfRelatedParties",
    "openDate",
    "openingBranchKey",
    "openingChannelCd",
    "overdraftLimit",
    "partyRelationReference",
    "primaryPartyKey",
    "referenceUpdateDate",
    "renewalDate",
    "status"
})
public class IFMAccountReferenceTypeV4 {

    @XmlElementRef(name = "accountName", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> accountName;
    @XmlElementRef(name = "accountStatementGenerationDayOfMonth", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> accountStatementGenerationDayOfMonth;
    @XmlElementRef(name = "accountType", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> accountType;
    @XmlElementRef(name = "addressData", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMAddressTypeV2> addressData;
    @XmlElementRef(name = "contactReference", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMContactReferenceTypeV1> contactReference;
    @XmlElementRef(name = "holdingBranchKey", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> holdingBranchKey;
    @XmlElementRef(name = "isEmployeeOwned", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> isEmployeeOwned;
    @XmlElementRef(name = "isPositivePay", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> isPositivePay;
    @XmlElementRef(name = "isSweepAccount", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> isSweepAccount;
    @XmlElementRef(name = "numberOfRelatedParties", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> numberOfRelatedParties;
    @XmlElementRef(name = "openDate", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> openDate;
    @XmlElementRef(name = "openingBranchKey", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> openingBranchKey;
    @XmlElementRef(name = "openingChannelCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> openingChannelCd;
    @XmlElementRef(name = "overdraftLimit", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> overdraftLimit;
    @XmlElementRef(name = "partyRelationReference", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMPartyRelationReferenceTypeV1> partyRelationReference;
    @XmlElementRef(name = "primaryPartyKey", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> primaryPartyKey;
    @XmlElementRef(name = "referenceUpdateDate", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMReferenceUpdateDatesTypeV1> referenceUpdateDate;
    @XmlElementRef(name = "renewalDate", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> renewalDate;
    @XmlElementRef(name = "status", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> status;

    /**
     * Gets the value of the accountName property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getAccountName() {
        return accountName;
    }

    /**
     * Sets the value of the accountName property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAccountName(JAXBElement<String> value) {
        this.accountName = value;
    }

    /**
     * Gets the value of the accountStatementGenerationDayOfMonth property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getAccountStatementGenerationDayOfMonth() {
        return accountStatementGenerationDayOfMonth;
    }

    /**
     * Sets the value of the accountStatementGenerationDayOfMonth property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setAccountStatementGenerationDayOfMonth(JAXBElement<Integer> value) {
        this.accountStatementGenerationDayOfMonth = value;
    }

    /**
     * Gets the value of the accountType property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getAccountType() {
        return accountType;
    }

    /**
     * Sets the value of the accountType property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAccountType(JAXBElement<String> value) {
        this.accountType = value;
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
     * Gets the value of the contactReference property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMContactReferenceTypeV1 }{@code >}
     *     
     */
    public JAXBElement<IFMContactReferenceTypeV1> getContactReference() {
        return contactReference;
    }

    /**
     * Sets the value of the contactReference property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMContactReferenceTypeV1 }{@code >}
     *     
     */
    public void setContactReference(JAXBElement<IFMContactReferenceTypeV1> value) {
        this.contactReference = value;
    }

    /**
     * Gets the value of the holdingBranchKey property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getHoldingBranchKey() {
        return holdingBranchKey;
    }

    /**
     * Sets the value of the holdingBranchKey property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setHoldingBranchKey(JAXBElement<String> value) {
        this.holdingBranchKey = value;
    }

    /**
     * Gets the value of the isEmployeeOwned property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getIsEmployeeOwned() {
        return isEmployeeOwned;
    }

    /**
     * Sets the value of the isEmployeeOwned property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setIsEmployeeOwned(JAXBElement<Boolean> value) {
        this.isEmployeeOwned = value;
    }

    /**
     * Gets the value of the isPositivePay property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getIsPositivePay() {
        return isPositivePay;
    }

    /**
     * Sets the value of the isPositivePay property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setIsPositivePay(JAXBElement<Boolean> value) {
        this.isPositivePay = value;
    }

    /**
     * Gets the value of the isSweepAccount property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getIsSweepAccount() {
        return isSweepAccount;
    }

    /**
     * Sets the value of the isSweepAccount property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setIsSweepAccount(JAXBElement<Boolean> value) {
        this.isSweepAccount = value;
    }

    /**
     * Gets the value of the numberOfRelatedParties property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getNumberOfRelatedParties() {
        return numberOfRelatedParties;
    }

    /**
     * Sets the value of the numberOfRelatedParties property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setNumberOfRelatedParties(JAXBElement<Integer> value) {
        this.numberOfRelatedParties = value;
    }

    /**
     * Gets the value of the openDate property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getOpenDate() {
        return openDate;
    }

    /**
     * Sets the value of the openDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setOpenDate(JAXBElement<XMLGregorianCalendar> value) {
        this.openDate = value;
    }

    /**
     * Gets the value of the openingBranchKey property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getOpeningBranchKey() {
        return openingBranchKey;
    }

    /**
     * Sets the value of the openingBranchKey property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setOpeningBranchKey(JAXBElement<String> value) {
        this.openingBranchKey = value;
    }

    /**
     * Gets the value of the openingChannelCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getOpeningChannelCd() {
        return openingChannelCd;
    }

    /**
     * Sets the value of the openingChannelCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setOpeningChannelCd(JAXBElement<String> value) {
        this.openingChannelCd = value;
    }

    /**
     * Gets the value of the overdraftLimit property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getOverdraftLimit() {
        return overdraftLimit;
    }

    /**
     * Sets the value of the overdraftLimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setOverdraftLimit(JAXBElement<BigDecimal> value) {
        this.overdraftLimit = value;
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
     * Gets the value of the primaryPartyKey property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getPrimaryPartyKey() {
        return primaryPartyKey;
    }

    /**
     * Sets the value of the primaryPartyKey property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setPrimaryPartyKey(JAXBElement<String> value) {
        this.primaryPartyKey = value;
    }

    /**
     * Gets the value of the referenceUpdateDate property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMReferenceUpdateDatesTypeV1 }{@code >}
     *     
     */
    public JAXBElement<IFMReferenceUpdateDatesTypeV1> getReferenceUpdateDate() {
        return referenceUpdateDate;
    }

    /**
     * Sets the value of the referenceUpdateDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMReferenceUpdateDatesTypeV1 }{@code >}
     *     
     */
    public void setReferenceUpdateDate(JAXBElement<IFMReferenceUpdateDatesTypeV1> value) {
        this.referenceUpdateDate = value;
    }

    /**
     * Gets the value of the renewalDate property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getRenewalDate() {
        return renewalDate;
    }

    /**
     * Sets the value of the renewalDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setRenewalDate(JAXBElement<XMLGregorianCalendar> value) {
        this.renewalDate = value;
    }

    /**
     * Gets the value of the status property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getStatus() {
        return status;
    }

    /**
     * Sets the value of the status property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setStatus(JAXBElement<String> value) {
        this.status = value;
    }

}
