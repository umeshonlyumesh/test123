
package com.fraud.client;

import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMEnrollmentTransactionType_V1 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMEnrollmentTransactionType_V1">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="authenticationMethod1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="authenticationMethod1Detail1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="authenticationMethod1Detail2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="authenticationMethod1Detail3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="authenticationMethod2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="authenticationMethod2Detail1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="authenticationMethod2Detail2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="authenticationMethod2Detail3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="contactDetails" type="{http://eh.actimize.com}IFMContactDetailsType_V1" minOccurs="0"/>
 *         <element name="identification1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="identification1Detail1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="identification1Detail2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="identification1Detail3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="identification2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="identification2Detail1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="identification2Detail2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="identification2Detail3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="serviceDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMEnrollmentTransactionType_V1", propOrder = {
    "authenticationMethod1",
    "authenticationMethod1Detail1",
    "authenticationMethod1Detail2",
    "authenticationMethod1Detail3",
    "authenticationMethod2",
    "authenticationMethod2Detail1",
    "authenticationMethod2Detail2",
    "authenticationMethod2Detail3",
    "contactDetails",
    "identification1",
    "identification1Detail1",
    "identification1Detail2",
    "identification1Detail3",
    "identification2",
    "identification2Detail1",
    "identification2Detail2",
    "identification2Detail3",
    "serviceDate"
})
public class IFMEnrollmentTransactionTypeV1 {

    @XmlElementRef(name = "authenticationMethod1", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> authenticationMethod1;
    @XmlElementRef(name = "authenticationMethod1Detail1", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> authenticationMethod1Detail1;
    @XmlElementRef(name = "authenticationMethod1Detail2", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> authenticationMethod1Detail2;
    @XmlElementRef(name = "authenticationMethod1Detail3", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> authenticationMethod1Detail3;
    @XmlElementRef(name = "authenticationMethod2", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> authenticationMethod2;
    @XmlElementRef(name = "authenticationMethod2Detail1", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> authenticationMethod2Detail1;
    @XmlElementRef(name = "authenticationMethod2Detail2", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> authenticationMethod2Detail2;
    @XmlElementRef(name = "authenticationMethod2Detail3", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> authenticationMethod2Detail3;
    @XmlElementRef(name = "contactDetails", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMContactDetailsTypeV1> contactDetails;
    @XmlElementRef(name = "identification1", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> identification1;
    @XmlElementRef(name = "identification1Detail1", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> identification1Detail1;
    @XmlElementRef(name = "identification1Detail2", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> identification1Detail2;
    @XmlElementRef(name = "identification1Detail3", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> identification1Detail3;
    @XmlElementRef(name = "identification2", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> identification2;
    @XmlElementRef(name = "identification2Detail1", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> identification2Detail1;
    @XmlElementRef(name = "identification2Detail2", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> identification2Detail2;
    @XmlElementRef(name = "identification2Detail3", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> identification2Detail3;
    @XmlElementRef(name = "serviceDate", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> serviceDate;

    /**
     * Gets the value of the authenticationMethod1 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getAuthenticationMethod1() {
        return authenticationMethod1;
    }

    /**
     * Sets the value of the authenticationMethod1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAuthenticationMethod1(JAXBElement<String> value) {
        this.authenticationMethod1 = value;
    }

    /**
     * Gets the value of the authenticationMethod1Detail1 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getAuthenticationMethod1Detail1() {
        return authenticationMethod1Detail1;
    }

    /**
     * Sets the value of the authenticationMethod1Detail1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAuthenticationMethod1Detail1(JAXBElement<String> value) {
        this.authenticationMethod1Detail1 = value;
    }

    /**
     * Gets the value of the authenticationMethod1Detail2 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getAuthenticationMethod1Detail2() {
        return authenticationMethod1Detail2;
    }

    /**
     * Sets the value of the authenticationMethod1Detail2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAuthenticationMethod1Detail2(JAXBElement<String> value) {
        this.authenticationMethod1Detail2 = value;
    }

    /**
     * Gets the value of the authenticationMethod1Detail3 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getAuthenticationMethod1Detail3() {
        return authenticationMethod1Detail3;
    }

    /**
     * Sets the value of the authenticationMethod1Detail3 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAuthenticationMethod1Detail3(JAXBElement<String> value) {
        this.authenticationMethod1Detail3 = value;
    }

    /**
     * Gets the value of the authenticationMethod2 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getAuthenticationMethod2() {
        return authenticationMethod2;
    }

    /**
     * Sets the value of the authenticationMethod2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAuthenticationMethod2(JAXBElement<String> value) {
        this.authenticationMethod2 = value;
    }

    /**
     * Gets the value of the authenticationMethod2Detail1 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getAuthenticationMethod2Detail1() {
        return authenticationMethod2Detail1;
    }

    /**
     * Sets the value of the authenticationMethod2Detail1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAuthenticationMethod2Detail1(JAXBElement<String> value) {
        this.authenticationMethod2Detail1 = value;
    }

    /**
     * Gets the value of the authenticationMethod2Detail2 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getAuthenticationMethod2Detail2() {
        return authenticationMethod2Detail2;
    }

    /**
     * Sets the value of the authenticationMethod2Detail2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAuthenticationMethod2Detail2(JAXBElement<String> value) {
        this.authenticationMethod2Detail2 = value;
    }

    /**
     * Gets the value of the authenticationMethod2Detail3 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getAuthenticationMethod2Detail3() {
        return authenticationMethod2Detail3;
    }

    /**
     * Sets the value of the authenticationMethod2Detail3 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAuthenticationMethod2Detail3(JAXBElement<String> value) {
        this.authenticationMethod2Detail3 = value;
    }

    /**
     * Gets the value of the contactDetails property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMContactDetailsTypeV1 }{@code >}
     *     
     */
    public JAXBElement<IFMContactDetailsTypeV1> getContactDetails() {
        return contactDetails;
    }

    /**
     * Sets the value of the contactDetails property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMContactDetailsTypeV1 }{@code >}
     *     
     */
    public void setContactDetails(JAXBElement<IFMContactDetailsTypeV1> value) {
        this.contactDetails = value;
    }

    /**
     * Gets the value of the identification1 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIdentification1() {
        return identification1;
    }

    /**
     * Sets the value of the identification1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIdentification1(JAXBElement<String> value) {
        this.identification1 = value;
    }

    /**
     * Gets the value of the identification1Detail1 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIdentification1Detail1() {
        return identification1Detail1;
    }

    /**
     * Sets the value of the identification1Detail1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIdentification1Detail1(JAXBElement<String> value) {
        this.identification1Detail1 = value;
    }

    /**
     * Gets the value of the identification1Detail2 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIdentification1Detail2() {
        return identification1Detail2;
    }

    /**
     * Sets the value of the identification1Detail2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIdentification1Detail2(JAXBElement<String> value) {
        this.identification1Detail2 = value;
    }

    /**
     * Gets the value of the identification1Detail3 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIdentification1Detail3() {
        return identification1Detail3;
    }

    /**
     * Sets the value of the identification1Detail3 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIdentification1Detail3(JAXBElement<String> value) {
        this.identification1Detail3 = value;
    }

    /**
     * Gets the value of the identification2 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIdentification2() {
        return identification2;
    }

    /**
     * Sets the value of the identification2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIdentification2(JAXBElement<String> value) {
        this.identification2 = value;
    }

    /**
     * Gets the value of the identification2Detail1 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIdentification2Detail1() {
        return identification2Detail1;
    }

    /**
     * Sets the value of the identification2Detail1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIdentification2Detail1(JAXBElement<String> value) {
        this.identification2Detail1 = value;
    }

    /**
     * Gets the value of the identification2Detail2 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIdentification2Detail2() {
        return identification2Detail2;
    }

    /**
     * Sets the value of the identification2Detail2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIdentification2Detail2(JAXBElement<String> value) {
        this.identification2Detail2 = value;
    }

    /**
     * Gets the value of the identification2Detail3 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIdentification2Detail3() {
        return identification2Detail3;
    }

    /**
     * Sets the value of the identification2Detail3 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIdentification2Detail3(JAXBElement<String> value) {
        this.identification2Detail3 = value;
    }

    /**
     * Gets the value of the serviceDate property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getServiceDate() {
        return serviceDate;
    }

    /**
     * Sets the value of the serviceDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setServiceDate(JAXBElement<XMLGregorianCalendar> value) {
        this.serviceDate = value;
    }

}
