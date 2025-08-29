
package com.fraud.client;

import java.math.BigDecimal;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMPOSTransactionType_V1 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMPOSTransactionType_V1">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="avsResponseCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="cardPresenceInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="cardholderPresenceIndicatorCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="cashbackAmountAsEntered" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="cashbackAmountNormalizedCurrency" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="cashbackInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="contactlessInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="electronicCommerceFlag" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="secure3DResponseCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMPOSTransactionType_V1", propOrder = {
    "avsResponseCd",
    "cardPresenceInd",
    "cardholderPresenceIndicatorCd",
    "cashbackAmountAsEntered",
    "cashbackAmountNormalizedCurrency",
    "cashbackInd",
    "contactlessInd",
    "electronicCommerceFlag",
    "secure3DResponseCd"
})
public class IFMPOSTransactionTypeV1 {

    @XmlElementRef(name = "avsResponseCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> avsResponseCd;
    @XmlElementRef(name = "cardPresenceInd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> cardPresenceInd;
    @XmlElementRef(name = "cardholderPresenceIndicatorCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> cardholderPresenceIndicatorCd;
    @XmlElementRef(name = "cashbackAmountAsEntered", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> cashbackAmountAsEntered;
    @XmlElementRef(name = "cashbackAmountNormalizedCurrency", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> cashbackAmountNormalizedCurrency;
    @XmlElementRef(name = "cashbackInd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> cashbackInd;
    @XmlElementRef(name = "contactlessInd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> contactlessInd;
    @XmlElementRef(name = "electronicCommerceFlag", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> electronicCommerceFlag;
    @XmlElementRef(name = "secure3DResponseCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> secure3DResponseCd;

    /**
     * Gets the value of the avsResponseCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getAvsResponseCd() {
        return avsResponseCd;
    }

    /**
     * Sets the value of the avsResponseCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAvsResponseCd(JAXBElement<String> value) {
        this.avsResponseCd = value;
    }

    /**
     * Gets the value of the cardPresenceInd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getCardPresenceInd() {
        return cardPresenceInd;
    }

    /**
     * Sets the value of the cardPresenceInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setCardPresenceInd(JAXBElement<Boolean> value) {
        this.cardPresenceInd = value;
    }

    /**
     * Gets the value of the cardholderPresenceIndicatorCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getCardholderPresenceIndicatorCd() {
        return cardholderPresenceIndicatorCd;
    }

    /**
     * Sets the value of the cardholderPresenceIndicatorCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCardholderPresenceIndicatorCd(JAXBElement<String> value) {
        this.cardholderPresenceIndicatorCd = value;
    }

    /**
     * Gets the value of the cashbackAmountAsEntered property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getCashbackAmountAsEntered() {
        return cashbackAmountAsEntered;
    }

    /**
     * Sets the value of the cashbackAmountAsEntered property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setCashbackAmountAsEntered(JAXBElement<BigDecimal> value) {
        this.cashbackAmountAsEntered = value;
    }

    /**
     * Gets the value of the cashbackAmountNormalizedCurrency property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getCashbackAmountNormalizedCurrency() {
        return cashbackAmountNormalizedCurrency;
    }

    /**
     * Sets the value of the cashbackAmountNormalizedCurrency property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setCashbackAmountNormalizedCurrency(JAXBElement<BigDecimal> value) {
        this.cashbackAmountNormalizedCurrency = value;
    }

    /**
     * Gets the value of the cashbackInd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getCashbackInd() {
        return cashbackInd;
    }

    /**
     * Sets the value of the cashbackInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setCashbackInd(JAXBElement<Boolean> value) {
        this.cashbackInd = value;
    }

    /**
     * Gets the value of the contactlessInd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getContactlessInd() {
        return contactlessInd;
    }

    /**
     * Sets the value of the contactlessInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setContactlessInd(JAXBElement<Boolean> value) {
        this.contactlessInd = value;
    }

    /**
     * Gets the value of the electronicCommerceFlag property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getElectronicCommerceFlag() {
        return electronicCommerceFlag;
    }

    /**
     * Sets the value of the electronicCommerceFlag property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setElectronicCommerceFlag(JAXBElement<Boolean> value) {
        this.electronicCommerceFlag = value;
    }

    /**
     * Gets the value of the secure3DResponseCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getSecure3DResponseCd() {
        return secure3DResponseCd;
    }

    /**
     * Sets the value of the secure3DResponseCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setSecure3DResponseCd(JAXBElement<String> value) {
        this.secure3DResponseCd = value;
    }

}
