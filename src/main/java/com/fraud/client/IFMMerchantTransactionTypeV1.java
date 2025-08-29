
package com.fraud.client;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMMerchantTransactionType_V1 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMMerchantTransactionType_V1">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="amexRefNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="bin" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="cardIssuerReferenceData" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ecommerceSecurityCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="electronicTerminalType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="paymentTypeIndicator" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="productTypeCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="referenceData" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMMerchantTransactionType_V1", propOrder = {
    "amexRefNumber",
    "bin",
    "cardIssuerReferenceData",
    "ecommerceSecurityCd",
    "electronicTerminalType",
    "paymentTypeIndicator",
    "productTypeCd",
    "referenceData"
})
public class IFMMerchantTransactionTypeV1 {

    @XmlElementRef(name = "amexRefNumber", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> amexRefNumber;
    @XmlElementRef(name = "bin", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> bin;
    @XmlElementRef(name = "cardIssuerReferenceData", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> cardIssuerReferenceData;
    @XmlElementRef(name = "ecommerceSecurityCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> ecommerceSecurityCd;
    @XmlElementRef(name = "electronicTerminalType", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> electronicTerminalType;
    @XmlElementRef(name = "paymentTypeIndicator", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> paymentTypeIndicator;
    @XmlElementRef(name = "productTypeCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> productTypeCd;
    @XmlElementRef(name = "referenceData", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> referenceData;

    /**
     * Gets the value of the amexRefNumber property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getAmexRefNumber() {
        return amexRefNumber;
    }

    /**
     * Sets the value of the amexRefNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAmexRefNumber(JAXBElement<String> value) {
        this.amexRefNumber = value;
    }

    /**
     * Gets the value of the bin property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getBin() {
        return bin;
    }

    /**
     * Sets the value of the bin property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setBin(JAXBElement<String> value) {
        this.bin = value;
    }

    /**
     * Gets the value of the cardIssuerReferenceData property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getCardIssuerReferenceData() {
        return cardIssuerReferenceData;
    }

    /**
     * Sets the value of the cardIssuerReferenceData property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCardIssuerReferenceData(JAXBElement<String> value) {
        this.cardIssuerReferenceData = value;
    }

    /**
     * Gets the value of the ecommerceSecurityCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getEcommerceSecurityCd() {
        return ecommerceSecurityCd;
    }

    /**
     * Sets the value of the ecommerceSecurityCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setEcommerceSecurityCd(JAXBElement<String> value) {
        this.ecommerceSecurityCd = value;
    }

    /**
     * Gets the value of the electronicTerminalType property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getElectronicTerminalType() {
        return electronicTerminalType;
    }

    /**
     * Sets the value of the electronicTerminalType property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setElectronicTerminalType(JAXBElement<String> value) {
        this.electronicTerminalType = value;
    }

    /**
     * Gets the value of the paymentTypeIndicator property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getPaymentTypeIndicator() {
        return paymentTypeIndicator;
    }

    /**
     * Sets the value of the paymentTypeIndicator property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setPaymentTypeIndicator(JAXBElement<String> value) {
        this.paymentTypeIndicator = value;
    }

    /**
     * Gets the value of the productTypeCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getProductTypeCd() {
        return productTypeCd;
    }

    /**
     * Sets the value of the productTypeCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setProductTypeCd(JAXBElement<String> value) {
        this.productTypeCd = value;
    }

    /**
     * Gets the value of the referenceData property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getReferenceData() {
        return referenceData;
    }

    /**
     * Sets the value of the referenceData property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setReferenceData(JAXBElement<String> value) {
        this.referenceData = value;
    }

}
