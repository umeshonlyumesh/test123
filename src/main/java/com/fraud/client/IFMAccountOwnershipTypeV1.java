
package com.fraud.client;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMAccountOwnershipType_V1 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMAccountOwnershipType_V1">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="bankingInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="creditCardInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="insuranceInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="investmentsInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="loanInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="longSavingsInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="mortgageInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="savingsInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMAccountOwnershipType_V1", propOrder = {
    "bankingInd",
    "creditCardInd",
    "insuranceInd",
    "investmentsInd",
    "loanInd",
    "longSavingsInd",
    "mortgageInd",
    "savingsInd"
})
public class IFMAccountOwnershipTypeV1 {

    @XmlElementRef(name = "bankingInd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> bankingInd;
    @XmlElementRef(name = "creditCardInd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> creditCardInd;
    @XmlElementRef(name = "insuranceInd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> insuranceInd;
    @XmlElementRef(name = "investmentsInd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> investmentsInd;
    @XmlElementRef(name = "loanInd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> loanInd;
    @XmlElementRef(name = "longSavingsInd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> longSavingsInd;
    @XmlElementRef(name = "mortgageInd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> mortgageInd;
    @XmlElementRef(name = "savingsInd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> savingsInd;

    /**
     * Gets the value of the bankingInd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getBankingInd() {
        return bankingInd;
    }

    /**
     * Sets the value of the bankingInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setBankingInd(JAXBElement<Boolean> value) {
        this.bankingInd = value;
    }

    /**
     * Gets the value of the creditCardInd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getCreditCardInd() {
        return creditCardInd;
    }

    /**
     * Sets the value of the creditCardInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setCreditCardInd(JAXBElement<Boolean> value) {
        this.creditCardInd = value;
    }

    /**
     * Gets the value of the insuranceInd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getInsuranceInd() {
        return insuranceInd;
    }

    /**
     * Sets the value of the insuranceInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setInsuranceInd(JAXBElement<Boolean> value) {
        this.insuranceInd = value;
    }

    /**
     * Gets the value of the investmentsInd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getInvestmentsInd() {
        return investmentsInd;
    }

    /**
     * Sets the value of the investmentsInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setInvestmentsInd(JAXBElement<Boolean> value) {
        this.investmentsInd = value;
    }

    /**
     * Gets the value of the loanInd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getLoanInd() {
        return loanInd;
    }

    /**
     * Sets the value of the loanInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setLoanInd(JAXBElement<Boolean> value) {
        this.loanInd = value;
    }

    /**
     * Gets the value of the longSavingsInd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getLongSavingsInd() {
        return longSavingsInd;
    }

    /**
     * Sets the value of the longSavingsInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setLongSavingsInd(JAXBElement<Boolean> value) {
        this.longSavingsInd = value;
    }

    /**
     * Gets the value of the mortgageInd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getMortgageInd() {
        return mortgageInd;
    }

    /**
     * Sets the value of the mortgageInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setMortgageInd(JAXBElement<Boolean> value) {
        this.mortgageInd = value;
    }

    /**
     * Gets the value of the savingsInd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getSavingsInd() {
        return savingsInd;
    }

    /**
     * Sets the value of the savingsInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setSavingsInd(JAXBElement<Boolean> value) {
        this.savingsInd = value;
    }

}
