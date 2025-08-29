
package com.fraud.client;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMOpenBankingAndTPPDataType_V2 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMOpenBankingAndTPPDataType_V2">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="apiID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="apiInvocationPurpose" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="apiVersion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="invokingSystemName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="thirdPartyProviderAppID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="thirdPartyProviderAppVersion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="thirdPartyProviderEntitlementToken" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="thirdPartyProviderRoutingNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="thirdPartyProviderFIROutingType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="thirdPartyProviderID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="thirdPartyProviderName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMOpenBankingAndTPPDataType_V2", propOrder = {
    "apiID",
    "apiInvocationPurpose",
    "apiVersion",
    "invokingSystemName",
    "thirdPartyProviderAppID",
    "thirdPartyProviderAppVersion",
    "thirdPartyProviderEntitlementToken",
    "thirdPartyProviderRoutingNumber",
    "thirdPartyProviderFIROutingType",
    "thirdPartyProviderID",
    "thirdPartyProviderName"
})
public class IFMOpenBankingAndTPPDataTypeV2 {

    @XmlElementRef(name = "apiID", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> apiID;
    @XmlElementRef(name = "apiInvocationPurpose", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> apiInvocationPurpose;
    @XmlElementRef(name = "apiVersion", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> apiVersion;
    @XmlElementRef(name = "invokingSystemName", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> invokingSystemName;
    @XmlElementRef(name = "thirdPartyProviderAppID", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> thirdPartyProviderAppID;
    @XmlElementRef(name = "thirdPartyProviderAppVersion", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> thirdPartyProviderAppVersion;
    @XmlElementRef(name = "thirdPartyProviderEntitlementToken", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> thirdPartyProviderEntitlementToken;
    @XmlElementRef(name = "thirdPartyProviderRoutingNumber", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> thirdPartyProviderRoutingNumber;
    @XmlElementRef(name = "thirdPartyProviderFIROutingType", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> thirdPartyProviderFIROutingType;
    @XmlElementRef(name = "thirdPartyProviderID", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> thirdPartyProviderID;
    @XmlElementRef(name = "thirdPartyProviderName", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> thirdPartyProviderName;

    /**
     * Gets the value of the apiID property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getApiID() {
        return apiID;
    }

    /**
     * Sets the value of the apiID property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setApiID(JAXBElement<String> value) {
        this.apiID = value;
    }

    /**
     * Gets the value of the apiInvocationPurpose property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getApiInvocationPurpose() {
        return apiInvocationPurpose;
    }

    /**
     * Sets the value of the apiInvocationPurpose property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setApiInvocationPurpose(JAXBElement<String> value) {
        this.apiInvocationPurpose = value;
    }

    /**
     * Gets the value of the apiVersion property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getApiVersion() {
        return apiVersion;
    }

    /**
     * Sets the value of the apiVersion property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setApiVersion(JAXBElement<String> value) {
        this.apiVersion = value;
    }

    /**
     * Gets the value of the invokingSystemName property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getInvokingSystemName() {
        return invokingSystemName;
    }

    /**
     * Sets the value of the invokingSystemName property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setInvokingSystemName(JAXBElement<String> value) {
        this.invokingSystemName = value;
    }

    /**
     * Gets the value of the thirdPartyProviderAppID property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getThirdPartyProviderAppID() {
        return thirdPartyProviderAppID;
    }

    /**
     * Sets the value of the thirdPartyProviderAppID property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setThirdPartyProviderAppID(JAXBElement<String> value) {
        this.thirdPartyProviderAppID = value;
    }

    /**
     * Gets the value of the thirdPartyProviderAppVersion property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getThirdPartyProviderAppVersion() {
        return thirdPartyProviderAppVersion;
    }

    /**
     * Sets the value of the thirdPartyProviderAppVersion property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setThirdPartyProviderAppVersion(JAXBElement<String> value) {
        this.thirdPartyProviderAppVersion = value;
    }

    /**
     * Gets the value of the thirdPartyProviderEntitlementToken property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getThirdPartyProviderEntitlementToken() {
        return thirdPartyProviderEntitlementToken;
    }

    /**
     * Sets the value of the thirdPartyProviderEntitlementToken property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setThirdPartyProviderEntitlementToken(JAXBElement<String> value) {
        this.thirdPartyProviderEntitlementToken = value;
    }

    /**
     * Gets the value of the thirdPartyProviderRoutingNumber property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getThirdPartyProviderRoutingNumber() {
        return thirdPartyProviderRoutingNumber;
    }

    /**
     * Sets the value of the thirdPartyProviderRoutingNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setThirdPartyProviderRoutingNumber(JAXBElement<String> value) {
        this.thirdPartyProviderRoutingNumber = value;
    }

    /**
     * Gets the value of the thirdPartyProviderFIROutingType property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getThirdPartyProviderFIROutingType() {
        return thirdPartyProviderFIROutingType;
    }

    /**
     * Sets the value of the thirdPartyProviderFIROutingType property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setThirdPartyProviderFIROutingType(JAXBElement<String> value) {
        this.thirdPartyProviderFIROutingType = value;
    }

    /**
     * Gets the value of the thirdPartyProviderID property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getThirdPartyProviderID() {
        return thirdPartyProviderID;
    }

    /**
     * Sets the value of the thirdPartyProviderID property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setThirdPartyProviderID(JAXBElement<String> value) {
        this.thirdPartyProviderID = value;
    }

    /**
     * Gets the value of the thirdPartyProviderName property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getThirdPartyProviderName() {
        return thirdPartyProviderName;
    }

    /**
     * Sets the value of the thirdPartyProviderName property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setThirdPartyProviderName(JAXBElement<String> value) {
        this.thirdPartyProviderName = value;
    }

}
