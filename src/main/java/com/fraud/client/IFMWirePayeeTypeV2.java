
package com.fraud.client;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMWirePayeeType_V2 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMWirePayeeType_V2">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="bankToBankInfo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="creditBankInfo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="intermediaryBankRoutingNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="intermediaryBankRoutingTypeCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="originatorToBeneficiaryInfo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="wirePayeeAddress" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMWirePayeeType_V2", propOrder = {
    "bankToBankInfo",
    "creditBankInfo",
    "intermediaryBankRoutingNumber",
    "intermediaryBankRoutingTypeCd",
    "originatorToBeneficiaryInfo",
    "wirePayeeAddress"
})
public class IFMWirePayeeTypeV2 {

    @XmlElementRef(name = "bankToBankInfo", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> bankToBankInfo;
    @XmlElementRef(name = "creditBankInfo", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> creditBankInfo;
    @XmlElementRef(name = "intermediaryBankRoutingNumber", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> intermediaryBankRoutingNumber;
    @XmlElementRef(name = "intermediaryBankRoutingTypeCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> intermediaryBankRoutingTypeCd;
    @XmlElementRef(name = "originatorToBeneficiaryInfo", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> originatorToBeneficiaryInfo;
    @XmlElementRef(name = "wirePayeeAddress", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> wirePayeeAddress;

    /**
     * Gets the value of the bankToBankInfo property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getBankToBankInfo() {
        return bankToBankInfo;
    }

    /**
     * Sets the value of the bankToBankInfo property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setBankToBankInfo(JAXBElement<String> value) {
        this.bankToBankInfo = value;
    }

    /**
     * Gets the value of the creditBankInfo property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getCreditBankInfo() {
        return creditBankInfo;
    }

    /**
     * Sets the value of the creditBankInfo property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCreditBankInfo(JAXBElement<String> value) {
        this.creditBankInfo = value;
    }

    /**
     * Gets the value of the intermediaryBankRoutingNumber property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIntermediaryBankRoutingNumber() {
        return intermediaryBankRoutingNumber;
    }

    /**
     * Sets the value of the intermediaryBankRoutingNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIntermediaryBankRoutingNumber(JAXBElement<String> value) {
        this.intermediaryBankRoutingNumber = value;
    }

    /**
     * Gets the value of the intermediaryBankRoutingTypeCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIntermediaryBankRoutingTypeCd() {
        return intermediaryBankRoutingTypeCd;
    }

    /**
     * Sets the value of the intermediaryBankRoutingTypeCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIntermediaryBankRoutingTypeCd(JAXBElement<String> value) {
        this.intermediaryBankRoutingTypeCd = value;
    }

    /**
     * Gets the value of the originatorToBeneficiaryInfo property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getOriginatorToBeneficiaryInfo() {
        return originatorToBeneficiaryInfo;
    }

    /**
     * Sets the value of the originatorToBeneficiaryInfo property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setOriginatorToBeneficiaryInfo(JAXBElement<String> value) {
        this.originatorToBeneficiaryInfo = value;
    }

    /**
     * Gets the value of the wirePayeeAddress property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getWirePayeeAddress() {
        return wirePayeeAddress;
    }

    /**
     * Sets the value of the wirePayeeAddress property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setWirePayeeAddress(JAXBElement<String> value) {
        this.wirePayeeAddress = value;
    }

}
