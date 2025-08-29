
package com.fraud.client;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMTxMICRDataType_V2 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMTxMICRDataType_V2">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="accountNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="accountNumberCheckDigit" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="instrumentAmount" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="instrumentNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="micrAuxiliaryOnUs" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="micrExternalProcessingCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="routingNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="routingNumberCheckDigit" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMTxMICRDataType_V2", propOrder = {
    "accountNumber",
    "accountNumberCheckDigit",
    "instrumentAmount",
    "instrumentNumber",
    "micrAuxiliaryOnUs",
    "micrExternalProcessingCode",
    "routingNumber",
    "routingNumberCheckDigit"
})
public class IFMTxMICRDataTypeV2 {

    @XmlElementRef(name = "accountNumber", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> accountNumber;
    @XmlElementRef(name = "accountNumberCheckDigit", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> accountNumberCheckDigit;
    @XmlElementRef(name = "instrumentAmount", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> instrumentAmount;
    @XmlElementRef(name = "instrumentNumber", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> instrumentNumber;
    @XmlElementRef(name = "micrAuxiliaryOnUs", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> micrAuxiliaryOnUs;
    @XmlElementRef(name = "micrExternalProcessingCode", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> micrExternalProcessingCode;
    @XmlElementRef(name = "routingNumber", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> routingNumber;
    @XmlElementRef(name = "routingNumberCheckDigit", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> routingNumberCheckDigit;

    /**
     * Gets the value of the accountNumber property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getAccountNumber() {
        return accountNumber;
    }

    /**
     * Sets the value of the accountNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAccountNumber(JAXBElement<String> value) {
        this.accountNumber = value;
    }

    /**
     * Gets the value of the accountNumberCheckDigit property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getAccountNumberCheckDigit() {
        return accountNumberCheckDigit;
    }

    /**
     * Sets the value of the accountNumberCheckDigit property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAccountNumberCheckDigit(JAXBElement<String> value) {
        this.accountNumberCheckDigit = value;
    }

    /**
     * Gets the value of the instrumentAmount property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getInstrumentAmount() {
        return instrumentAmount;
    }

    /**
     * Sets the value of the instrumentAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setInstrumentAmount(JAXBElement<String> value) {
        this.instrumentAmount = value;
    }

    /**
     * Gets the value of the instrumentNumber property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getInstrumentNumber() {
        return instrumentNumber;
    }

    /**
     * Sets the value of the instrumentNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setInstrumentNumber(JAXBElement<String> value) {
        this.instrumentNumber = value;
    }

    /**
     * Gets the value of the micrAuxiliaryOnUs property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getMicrAuxiliaryOnUs() {
        return micrAuxiliaryOnUs;
    }

    /**
     * Sets the value of the micrAuxiliaryOnUs property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMicrAuxiliaryOnUs(JAXBElement<String> value) {
        this.micrAuxiliaryOnUs = value;
    }

    /**
     * Gets the value of the micrExternalProcessingCode property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getMicrExternalProcessingCode() {
        return micrExternalProcessingCode;
    }

    /**
     * Sets the value of the micrExternalProcessingCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMicrExternalProcessingCode(JAXBElement<String> value) {
        this.micrExternalProcessingCode = value;
    }

    /**
     * Gets the value of the routingNumber property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getRoutingNumber() {
        return routingNumber;
    }

    /**
     * Sets the value of the routingNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setRoutingNumber(JAXBElement<String> value) {
        this.routingNumber = value;
    }

    /**
     * Gets the value of the routingNumberCheckDigit property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getRoutingNumberCheckDigit() {
        return routingNumberCheckDigit;
    }

    /**
     * Sets the value of the routingNumberCheckDigit property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setRoutingNumberCheckDigit(JAXBElement<String> value) {
        this.routingNumberCheckDigit = value;
    }

}
