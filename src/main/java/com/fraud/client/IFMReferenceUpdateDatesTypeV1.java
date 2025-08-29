
package com.fraud.client;

import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMReferenceUpdateDatesType_V1 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMReferenceUpdateDatesType_V1">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="addressUpdateDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="emailUpdateDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="mobilePhoneUpdateDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="phone1UpdateDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="phone2UpdateDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="phone3UpdateDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="pinUpdateDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMReferenceUpdateDatesType_V1", propOrder = {
    "addressUpdateDate",
    "emailUpdateDate",
    "mobilePhoneUpdateDate",
    "phone1UpdateDate",
    "phone2UpdateDate",
    "phone3UpdateDate",
    "pinUpdateDate"
})
public class IFMReferenceUpdateDatesTypeV1 {

    @XmlElementRef(name = "addressUpdateDate", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> addressUpdateDate;
    @XmlElementRef(name = "emailUpdateDate", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> emailUpdateDate;
    @XmlElementRef(name = "mobilePhoneUpdateDate", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> mobilePhoneUpdateDate;
    @XmlElementRef(name = "phone1UpdateDate", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> phone1UpdateDate;
    @XmlElementRef(name = "phone2UpdateDate", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> phone2UpdateDate;
    @XmlElementRef(name = "phone3UpdateDate", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> phone3UpdateDate;
    @XmlElementRef(name = "pinUpdateDate", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> pinUpdateDate;

    /**
     * Gets the value of the addressUpdateDate property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getAddressUpdateDate() {
        return addressUpdateDate;
    }

    /**
     * Sets the value of the addressUpdateDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setAddressUpdateDate(JAXBElement<XMLGregorianCalendar> value) {
        this.addressUpdateDate = value;
    }

    /**
     * Gets the value of the emailUpdateDate property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getEmailUpdateDate() {
        return emailUpdateDate;
    }

    /**
     * Sets the value of the emailUpdateDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setEmailUpdateDate(JAXBElement<XMLGregorianCalendar> value) {
        this.emailUpdateDate = value;
    }

    /**
     * Gets the value of the mobilePhoneUpdateDate property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getMobilePhoneUpdateDate() {
        return mobilePhoneUpdateDate;
    }

    /**
     * Sets the value of the mobilePhoneUpdateDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setMobilePhoneUpdateDate(JAXBElement<XMLGregorianCalendar> value) {
        this.mobilePhoneUpdateDate = value;
    }

    /**
     * Gets the value of the phone1UpdateDate property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getPhone1UpdateDate() {
        return phone1UpdateDate;
    }

    /**
     * Sets the value of the phone1UpdateDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setPhone1UpdateDate(JAXBElement<XMLGregorianCalendar> value) {
        this.phone1UpdateDate = value;
    }

    /**
     * Gets the value of the phone2UpdateDate property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getPhone2UpdateDate() {
        return phone2UpdateDate;
    }

    /**
     * Sets the value of the phone2UpdateDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setPhone2UpdateDate(JAXBElement<XMLGregorianCalendar> value) {
        this.phone2UpdateDate = value;
    }

    /**
     * Gets the value of the phone3UpdateDate property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getPhone3UpdateDate() {
        return phone3UpdateDate;
    }

    /**
     * Sets the value of the phone3UpdateDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setPhone3UpdateDate(JAXBElement<XMLGregorianCalendar> value) {
        this.phone3UpdateDate = value;
    }

    /**
     * Gets the value of the pinUpdateDate property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getPinUpdateDate() {
        return pinUpdateDate;
    }

    /**
     * Sets the value of the pinUpdateDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setPinUpdateDate(JAXBElement<XMLGregorianCalendar> value) {
        this.pinUpdateDate = value;
    }

}
