
package com.fraud.client;

import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMPartyReferenceType_V4 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMPartyReferenceType_V4">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="accountOwnershipReference" type="{http://eh.actimize.com}IFMAccountOwnershipType_V1" minOccurs="0"/>
 *         <element name="addressData" type="{http://eh.actimize.com}IFMAddressType_V2" minOccurs="0"/>
 *         <element name="birthIncorpDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="contactReference" type="{http://eh.actimize.com}IFMContactReferenceType_V1" minOccurs="0"/>
 *         <element name="effectiveDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="industryCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="industryName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="industrySectorCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="industrySectorName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="isOurEmployee" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="lastName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="name" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="onlineServiceJoinDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="partyType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="referenceUpdateDates" type="{http://eh.actimize.com}IFMReferenceUpdateDatesType_V1" minOccurs="0"/>
 *         <element name="taxId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMPartyReferenceType_V4", propOrder = {
    "accountOwnershipReference",
    "addressData",
    "birthIncorpDate",
    "contactReference",
    "effectiveDate",
    "industryCode",
    "industryName",
    "industrySectorCode",
    "industrySectorName",
    "isOurEmployee",
    "lastName",
    "name",
    "onlineServiceJoinDate",
    "partyType",
    "referenceUpdateDates",
    "taxId"
})
public class IFMPartyReferenceTypeV4 {

    @XmlElementRef(name = "accountOwnershipReference", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMAccountOwnershipTypeV1> accountOwnershipReference;
    @XmlElementRef(name = "addressData", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMAddressTypeV2> addressData;
    @XmlElementRef(name = "birthIncorpDate", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> birthIncorpDate;
    @XmlElementRef(name = "contactReference", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMContactReferenceTypeV1> contactReference;
    @XmlElementRef(name = "effectiveDate", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> effectiveDate;
    @XmlElementRef(name = "industryCode", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> industryCode;
    @XmlElementRef(name = "industryName", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> industryName;
    @XmlElementRef(name = "industrySectorCode", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> industrySectorCode;
    @XmlElementRef(name = "industrySectorName", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> industrySectorName;
    @XmlElementRef(name = "isOurEmployee", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> isOurEmployee;
    @XmlElementRef(name = "lastName", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> lastName;
    @XmlElementRef(name = "name", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> name;
    @XmlElementRef(name = "onlineServiceJoinDate", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> onlineServiceJoinDate;
    @XmlElementRef(name = "partyType", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> partyType;
    @XmlElementRef(name = "referenceUpdateDates", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMReferenceUpdateDatesTypeV1> referenceUpdateDates;
    @XmlElementRef(name = "taxId", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> taxId;

    /**
     * Gets the value of the accountOwnershipReference property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMAccountOwnershipTypeV1 }{@code >}
     *     
     */
    public JAXBElement<IFMAccountOwnershipTypeV1> getAccountOwnershipReference() {
        return accountOwnershipReference;
    }

    /**
     * Sets the value of the accountOwnershipReference property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMAccountOwnershipTypeV1 }{@code >}
     *     
     */
    public void setAccountOwnershipReference(JAXBElement<IFMAccountOwnershipTypeV1> value) {
        this.accountOwnershipReference = value;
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
     * Gets the value of the birthIncorpDate property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getBirthIncorpDate() {
        return birthIncorpDate;
    }

    /**
     * Sets the value of the birthIncorpDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setBirthIncorpDate(JAXBElement<XMLGregorianCalendar> value) {
        this.birthIncorpDate = value;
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
     * Gets the value of the effectiveDate property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getEffectiveDate() {
        return effectiveDate;
    }

    /**
     * Sets the value of the effectiveDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setEffectiveDate(JAXBElement<XMLGregorianCalendar> value) {
        this.effectiveDate = value;
    }

    /**
     * Gets the value of the industryCode property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIndustryCode() {
        return industryCode;
    }

    /**
     * Sets the value of the industryCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIndustryCode(JAXBElement<String> value) {
        this.industryCode = value;
    }

    /**
     * Gets the value of the industryName property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIndustryName() {
        return industryName;
    }

    /**
     * Sets the value of the industryName property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIndustryName(JAXBElement<String> value) {
        this.industryName = value;
    }

    /**
     * Gets the value of the industrySectorCode property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIndustrySectorCode() {
        return industrySectorCode;
    }

    /**
     * Sets the value of the industrySectorCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIndustrySectorCode(JAXBElement<String> value) {
        this.industrySectorCode = value;
    }

    /**
     * Gets the value of the industrySectorName property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIndustrySectorName() {
        return industrySectorName;
    }

    /**
     * Sets the value of the industrySectorName property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIndustrySectorName(JAXBElement<String> value) {
        this.industrySectorName = value;
    }

    /**
     * Gets the value of the isOurEmployee property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getIsOurEmployee() {
        return isOurEmployee;
    }

    /**
     * Sets the value of the isOurEmployee property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setIsOurEmployee(JAXBElement<Boolean> value) {
        this.isOurEmployee = value;
    }

    /**
     * Gets the value of the lastName property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getLastName() {
        return lastName;
    }

    /**
     * Sets the value of the lastName property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setLastName(JAXBElement<String> value) {
        this.lastName = value;
    }

    /**
     * Gets the value of the name property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getName() {
        return name;
    }

    /**
     * Sets the value of the name property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setName(JAXBElement<String> value) {
        this.name = value;
    }

    /**
     * Gets the value of the onlineServiceJoinDate property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getOnlineServiceJoinDate() {
        return onlineServiceJoinDate;
    }

    /**
     * Sets the value of the onlineServiceJoinDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setOnlineServiceJoinDate(JAXBElement<XMLGregorianCalendar> value) {
        this.onlineServiceJoinDate = value;
    }

    /**
     * Gets the value of the partyType property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getPartyType() {
        return partyType;
    }

    /**
     * Sets the value of the partyType property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setPartyType(JAXBElement<String> value) {
        this.partyType = value;
    }

    /**
     * Gets the value of the referenceUpdateDates property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMReferenceUpdateDatesTypeV1 }{@code >}
     *     
     */
    public JAXBElement<IFMReferenceUpdateDatesTypeV1> getReferenceUpdateDates() {
        return referenceUpdateDates;
    }

    /**
     * Sets the value of the referenceUpdateDates property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMReferenceUpdateDatesTypeV1 }{@code >}
     *     
     */
    public void setReferenceUpdateDates(JAXBElement<IFMReferenceUpdateDatesTypeV1> value) {
        this.referenceUpdateDates = value;
    }

    /**
     * Gets the value of the taxId property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getTaxId() {
        return taxId;
    }

    /**
     * Sets the value of the taxId property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTaxId(JAXBElement<String> value) {
        this.taxId = value;
    }

}
