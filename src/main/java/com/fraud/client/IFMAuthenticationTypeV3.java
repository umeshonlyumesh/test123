
package com.fraud.client;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMAuthenticationType_V3 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMAuthenticationType_V3">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="authenticationMatchInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="authenticationCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="authenticationReturnCodeDescription" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="fraudsterDescription" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMAuthenticationType_V3", propOrder = {
    "authenticationMatchInd",
    "authenticationCode",
    "authenticationReturnCodeDescription",
    "fraudsterDescription"
})
public class IFMAuthenticationTypeV3 {

    @XmlElementRef(name = "authenticationMatchInd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> authenticationMatchInd;
    @XmlElementRef(name = "authenticationCode", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> authenticationCode;
    @XmlElementRef(name = "authenticationReturnCodeDescription", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> authenticationReturnCodeDescription;
    @XmlElementRef(name = "fraudsterDescription", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> fraudsterDescription;

    /**
     * Gets the value of the authenticationMatchInd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getAuthenticationMatchInd() {
        return authenticationMatchInd;
    }

    /**
     * Sets the value of the authenticationMatchInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setAuthenticationMatchInd(JAXBElement<Boolean> value) {
        this.authenticationMatchInd = value;
    }

    /**
     * Gets the value of the authenticationCode property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getAuthenticationCode() {
        return authenticationCode;
    }

    /**
     * Sets the value of the authenticationCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAuthenticationCode(JAXBElement<String> value) {
        this.authenticationCode = value;
    }

    /**
     * Gets the value of the authenticationReturnCodeDescription property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getAuthenticationReturnCodeDescription() {
        return authenticationReturnCodeDescription;
    }

    /**
     * Sets the value of the authenticationReturnCodeDescription property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAuthenticationReturnCodeDescription(JAXBElement<String> value) {
        this.authenticationReturnCodeDescription = value;
    }

    /**
     * Gets the value of the fraudsterDescription property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getFraudsterDescription() {
        return fraudsterDescription;
    }

    /**
     * Sets the value of the fraudsterDescription property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setFraudsterDescription(JAXBElement<String> value) {
        this.fraudsterDescription = value;
    }

}
