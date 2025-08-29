
package com.fraud.client;

import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMTrxPartyDataType_V3 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMTrxPartyDataType_V3">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="addressData" type="{http://eh.actimize.com}IFMAddressType_V2" minOccurs="0"/>
 *         <element name="birthIncorpCity" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="birthIncorpCountryCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="birthIncorpDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="lastName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="name" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="partyType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="paymentsSchemePartyId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMTrxPartyDataType_V3", propOrder = {
    "addressData",
    "birthIncorpCity",
    "birthIncorpCountryCd",
    "birthIncorpDate",
    "lastName",
    "name",
    "partyType",
    "paymentsSchemePartyId"
})
public class IFMTrxPartyDataTypeV3 {

    @XmlElementRef(name = "addressData", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMAddressTypeV2> addressData;
    @XmlElementRef(name = "birthIncorpCity", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> birthIncorpCity;
    @XmlElementRef(name = "birthIncorpCountryCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> birthIncorpCountryCd;
    @XmlElementRef(name = "birthIncorpDate", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> birthIncorpDate;
    @XmlElementRef(name = "lastName", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> lastName;
    @XmlElementRef(name = "name", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> name;
    @XmlElementRef(name = "partyType", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> partyType;
    @XmlElementRef(name = "paymentsSchemePartyId", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> paymentsSchemePartyId;

    /**
     * Gets the value of the addressData property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     *     
     */
    public JAXBElement<IFMAddressTypeV2> getAddressData() {
        return addressData;
    }

    /**
     * Sets the value of the addressData property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     *     
     */
    public void setAddressData(JAXBElement<IFMAddressTypeV2> value) {
        this.addressData = value;
    }

    /**
     * Gets the value of the birthIncorpCity property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getBirthIncorpCity() {
        return birthIncorpCity;
    }

    /**
     * Sets the value of the birthIncorpCity property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setBirthIncorpCity(JAXBElement<String> value) {
        this.birthIncorpCity = value;
    }

    /**
     * Gets the value of the birthIncorpCountryCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getBirthIncorpCountryCd() {
        return birthIncorpCountryCd;
    }

    /**
     * Sets the value of the birthIncorpCountryCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setBirthIncorpCountryCd(JAXBElement<String> value) {
        this.birthIncorpCountryCd = value;
    }

    /**
     * Gets the value of the birthIncorpDate property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getBirthIncorpDate() {
        return birthIncorpDate;
    }

    /**
     * Sets the value of the birthIncorpDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setBirthIncorpDate(JAXBElement<XMLGregorianCalendar> value) {
        this.birthIncorpDate = value;
    }

    /**
     * Gets the value of the lastName property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getLastName() {
        return lastName;
    }

    /**
     * Sets the value of the lastName property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setLastName(JAXBElement<String> value) {
        this.lastName = value;
    }

    /**
     * Gets the value of the name property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getName() {
        return name;
    }

    /**
     * Sets the value of the name property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setName(JAXBElement<String> value) {
        this.name = value;
    }

    /**
     * Gets the value of the partyType property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getPartyType() {
        return partyType;
    }

    /**
     * Sets the value of the partyType property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setPartyType(JAXBElement<String> value) {
        this.partyType = value;
    }

    /**
     * Gets the value of the paymentsSchemePartyId property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getPaymentsSchemePartyId() {
        return paymentsSchemePartyId;
    }

    /**
     * Sets the value of the paymentsSchemePartyId property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setPaymentsSchemePartyId(JAXBElement<String> value) {
        this.paymentsSchemePartyId = value;
    }

}
