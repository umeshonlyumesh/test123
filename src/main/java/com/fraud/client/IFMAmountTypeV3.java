
package com.fraud.client;

import java.math.BigDecimal;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMAmountType_V3 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMAmountType_V3">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="RFPAmountAsEntered" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="RFPAmountCurrencyCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="RFPAmountNormalizedCurrency" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="accountAmount" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="normalizedAmount" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="oppAccountAmount" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="originalAmount" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMAmountType_V3", propOrder = {
    "rfpAmountAsEntered",
    "rfpAmountCurrencyCd",
    "rfpAmountNormalizedCurrency",
    "accountAmount",
    "normalizedAmount",
    "oppAccountAmount",
    "originalAmount"
})
public class IFMAmountTypeV3 {

    @XmlElementRef(name = "RFPAmountAsEntered", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> rfpAmountAsEntered;
    @XmlElementRef(name = "RFPAmountCurrencyCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> rfpAmountCurrencyCd;
    @XmlElementRef(name = "RFPAmountNormalizedCurrency", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> rfpAmountNormalizedCurrency;
    @XmlElementRef(name = "accountAmount", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> accountAmount;
    @XmlElementRef(name = "normalizedAmount", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> normalizedAmount;
    @XmlElementRef(name = "oppAccountAmount", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> oppAccountAmount;
    @XmlElementRef(name = "originalAmount", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> originalAmount;

    /**
     * Gets the value of the rfpAmountAsEntered property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getRFPAmountAsEntered() {
        return rfpAmountAsEntered;
    }

    /**
     * Sets the value of the rfpAmountAsEntered property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setRFPAmountAsEntered(JAXBElement<BigDecimal> value) {
        this.rfpAmountAsEntered = value;
    }

    /**
     * Gets the value of the rfpAmountCurrencyCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getRFPAmountCurrencyCd() {
        return rfpAmountCurrencyCd;
    }

    /**
     * Sets the value of the rfpAmountCurrencyCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setRFPAmountCurrencyCd(JAXBElement<String> value) {
        this.rfpAmountCurrencyCd = value;
    }

    /**
     * Gets the value of the rfpAmountNormalizedCurrency property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getRFPAmountNormalizedCurrency() {
        return rfpAmountNormalizedCurrency;
    }

    /**
     * Sets the value of the rfpAmountNormalizedCurrency property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setRFPAmountNormalizedCurrency(JAXBElement<BigDecimal> value) {
        this.rfpAmountNormalizedCurrency = value;
    }

    /**
     * Gets the value of the accountAmount property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getAccountAmount() {
        return accountAmount;
    }

    /**
     * Sets the value of the accountAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setAccountAmount(JAXBElement<BigDecimal> value) {
        this.accountAmount = value;
    }

    /**
     * Gets the value of the normalizedAmount property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getNormalizedAmount() {
        return normalizedAmount;
    }

    /**
     * Sets the value of the normalizedAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setNormalizedAmount(JAXBElement<BigDecimal> value) {
        this.normalizedAmount = value;
    }

    /**
     * Gets the value of the oppAccountAmount property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getOppAccountAmount() {
        return oppAccountAmount;
    }

    /**
     * Sets the value of the oppAccountAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setOppAccountAmount(JAXBElement<BigDecimal> value) {
        this.oppAccountAmount = value;
    }

    /**
     * Gets the value of the originalAmount property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getOriginalAmount() {
        return originalAmount;
    }

    /**
     * Sets the value of the originalAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setOriginalAmount(JAXBElement<BigDecimal> value) {
        this.originalAmount = value;
    }

}
