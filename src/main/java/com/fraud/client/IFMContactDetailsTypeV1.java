
package com.fraud.client;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMContactDetailsType_V1 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMContactDetailsType_V1">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="addressData1" type="{http://eh.actimize.com}IFMAddressType_V2" minOccurs="0"/>
 *         <element name="addressData2" type="{http://eh.actimize.com}IFMAddressType_V2" minOccurs="0"/>
 *         <element name="addressData3" type="{http://eh.actimize.com}IFMAddressType_V2" minOccurs="0"/>
 *         <element name="email1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="email2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="email3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="phone1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="phone2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="phone3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMContactDetailsType_V1", propOrder = {
    "addressData1",
    "addressData2",
    "addressData3",
    "email1",
    "email2",
    "email3",
    "phone1",
    "phone2",
    "phone3"
})
public class IFMContactDetailsTypeV1 {

    @XmlElementRef(name = "addressData1", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMAddressTypeV2> addressData1;
    @XmlElementRef(name = "addressData2", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMAddressTypeV2> addressData2;
    @XmlElementRef(name = "addressData3", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMAddressTypeV2> addressData3;
    @XmlElementRef(name = "email1", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> email1;
    @XmlElementRef(name = "email2", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> email2;
    @XmlElementRef(name = "email3", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> email3;
    @XmlElementRef(name = "phone1", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> phone1;
    @XmlElementRef(name = "phone2", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> phone2;
    @XmlElementRef(name = "phone3", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> phone3;

    /**
     * Gets the value of the addressData1 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     *     
     */
    public JAXBElement<IFMAddressTypeV2> getAddressData1() {
        return addressData1;
    }

    /**
     * Sets the value of the addressData1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     *     
     */
    public void setAddressData1(JAXBElement<IFMAddressTypeV2> value) {
        this.addressData1 = value;
    }

    /**
     * Gets the value of the addressData2 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     *     
     */
    public JAXBElement<IFMAddressTypeV2> getAddressData2() {
        return addressData2;
    }

    /**
     * Sets the value of the addressData2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     *     
     */
    public void setAddressData2(JAXBElement<IFMAddressTypeV2> value) {
        this.addressData2 = value;
    }

    /**
     * Gets the value of the addressData3 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     *     
     */
    public JAXBElement<IFMAddressTypeV2> getAddressData3() {
        return addressData3;
    }

    /**
     * Sets the value of the addressData3 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     *     
     */
    public void setAddressData3(JAXBElement<IFMAddressTypeV2> value) {
        this.addressData3 = value;
    }

    /**
     * Gets the value of the email1 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getEmail1() {
        return email1;
    }

    /**
     * Sets the value of the email1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setEmail1(JAXBElement<String> value) {
        this.email1 = value;
    }

    /**
     * Gets the value of the email2 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getEmail2() {
        return email2;
    }

    /**
     * Sets the value of the email2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setEmail2(JAXBElement<String> value) {
        this.email2 = value;
    }

    /**
     * Gets the value of the email3 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getEmail3() {
        return email3;
    }

    /**
     * Sets the value of the email3 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setEmail3(JAXBElement<String> value) {
        this.email3 = value;
    }

    /**
     * Gets the value of the phone1 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getPhone1() {
        return phone1;
    }

    /**
     * Sets the value of the phone1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setPhone1(JAXBElement<String> value) {
        this.phone1 = value;
    }

    /**
     * Gets the value of the phone2 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getPhone2() {
        return phone2;
    }

    /**
     * Sets the value of the phone2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setPhone2(JAXBElement<String> value) {
        this.phone2 = value;
    }

    /**
     * Gets the value of the phone3 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getPhone3() {
        return phone3;
    }

    /**
     * Sets the value of the phone3 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setPhone3(JAXBElement<String> value) {
        this.phone3 = value;
    }

}
