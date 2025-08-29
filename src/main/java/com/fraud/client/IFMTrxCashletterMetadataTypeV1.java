
package com.fraud.client;

import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMTrxCashletterMetadataType_V1 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMTrxCashletterMetadataType_V1">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="cashletterBankOfFirstDepositItemSequenceNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="cashletterBundleID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="cashletterCreationDateTime" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="cashletterECEInstitutionItemSequenceNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="cashletterECEInstitutionRoutingNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="cashletterID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="cashletterMicroCreator" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="cashletterMicroIndicatorCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="cashletterMicroValidationIndicatorCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMTrxCashletterMetadataType_V1", propOrder = {
    "cashletterBankOfFirstDepositItemSequenceNumber",
    "cashletterBundleID",
    "cashletterCreationDateTime",
    "cashletterECEInstitutionItemSequenceNumber",
    "cashletterECEInstitutionRoutingNumber",
    "cashletterID",
    "cashletterMicroCreator",
    "cashletterMicroIndicatorCode",
    "cashletterMicroValidationIndicatorCode"
})
public class IFMTrxCashletterMetadataTypeV1 {

    @XmlElementRef(name = "cashletterBankOfFirstDepositItemSequenceNumber", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> cashletterBankOfFirstDepositItemSequenceNumber;
    @XmlElementRef(name = "cashletterBundleID", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> cashletterBundleID;
    @XmlElementRef(name = "cashletterCreationDateTime", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> cashletterCreationDateTime;
    @XmlElementRef(name = "cashletterECEInstitutionItemSequenceNumber", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> cashletterECEInstitutionItemSequenceNumber;
    @XmlElementRef(name = "cashletterECEInstitutionRoutingNumber", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> cashletterECEInstitutionRoutingNumber;
    @XmlElementRef(name = "cashletterID", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> cashletterID;
    @XmlElementRef(name = "cashletterMicroCreator", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> cashletterMicroCreator;
    @XmlElementRef(name = "cashletterMicroIndicatorCode", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> cashletterMicroIndicatorCode;
    @XmlElementRef(name = "cashletterMicroValidationIndicatorCode", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> cashletterMicroValidationIndicatorCode;

    /**
     * Gets the value of the cashletterBankOfFirstDepositItemSequenceNumber property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getCashletterBankOfFirstDepositItemSequenceNumber() {
        return cashletterBankOfFirstDepositItemSequenceNumber;
    }

    /**
     * Sets the value of the cashletterBankOfFirstDepositItemSequenceNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCashletterBankOfFirstDepositItemSequenceNumber(JAXBElement<String> value) {
        this.cashletterBankOfFirstDepositItemSequenceNumber = value;
    }

    /**
     * Gets the value of the cashletterBundleID property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getCashletterBundleID() {
        return cashletterBundleID;
    }

    /**
     * Sets the value of the cashletterBundleID property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCashletterBundleID(JAXBElement<String> value) {
        this.cashletterBundleID = value;
    }

    /**
     * Gets the value of the cashletterCreationDateTime property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getCashletterCreationDateTime() {
        return cashletterCreationDateTime;
    }

    /**
     * Sets the value of the cashletterCreationDateTime property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setCashletterCreationDateTime(JAXBElement<XMLGregorianCalendar> value) {
        this.cashletterCreationDateTime = value;
    }

    /**
     * Gets the value of the cashletterECEInstitutionItemSequenceNumber property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getCashletterECEInstitutionItemSequenceNumber() {
        return cashletterECEInstitutionItemSequenceNumber;
    }

    /**
     * Sets the value of the cashletterECEInstitutionItemSequenceNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCashletterECEInstitutionItemSequenceNumber(JAXBElement<String> value) {
        this.cashletterECEInstitutionItemSequenceNumber = value;
    }

    /**
     * Gets the value of the cashletterECEInstitutionRoutingNumber property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getCashletterECEInstitutionRoutingNumber() {
        return cashletterECEInstitutionRoutingNumber;
    }

    /**
     * Sets the value of the cashletterECEInstitutionRoutingNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCashletterECEInstitutionRoutingNumber(JAXBElement<String> value) {
        this.cashletterECEInstitutionRoutingNumber = value;
    }

    /**
     * Gets the value of the cashletterID property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getCashletterID() {
        return cashletterID;
    }

    /**
     * Sets the value of the cashletterID property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCashletterID(JAXBElement<String> value) {
        this.cashletterID = value;
    }

    /**
     * Gets the value of the cashletterMicroCreator property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getCashletterMicroCreator() {
        return cashletterMicroCreator;
    }

    /**
     * Sets the value of the cashletterMicroCreator property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCashletterMicroCreator(JAXBElement<String> value) {
        this.cashletterMicroCreator = value;
    }

    /**
     * Gets the value of the cashletterMicroIndicatorCode property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getCashletterMicroIndicatorCode() {
        return cashletterMicroIndicatorCode;
    }

    /**
     * Sets the value of the cashletterMicroIndicatorCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCashletterMicroIndicatorCode(JAXBElement<String> value) {
        this.cashletterMicroIndicatorCode = value;
    }

    /**
     * Gets the value of the cashletterMicroValidationIndicatorCode property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getCashletterMicroValidationIndicatorCode() {
        return cashletterMicroValidationIndicatorCode;
    }

    /**
     * Sets the value of the cashletterMicroValidationIndicatorCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCashletterMicroValidationIndicatorCode(JAXBElement<String> value) {
        this.cashletterMicroValidationIndicatorCode = value;
    }

}
