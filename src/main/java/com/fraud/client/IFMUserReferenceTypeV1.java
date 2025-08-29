
package com.fraud.client;

import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMUserReferenceType_V1 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMUserReferenceType_V1">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="addressData" type="{http://eh.actimize.com}IFMAddressType_V2" minOccurs="0"/>
 *         <element name="birthDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="contactReference" type="{http://eh.actimize.com}IFMContactReferenceType_V1" minOccurs="0"/>
 *         <element name="name" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="onlineServiceJoinDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="referenceUpdateDates" type="{http://eh.actimize.com}IFMReferenceUpdateDatesType_V1" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMUserReferenceType_V1", propOrder = {
    "addressData",
    "birthDate",
    "contactReference",
    "name",
    "onlineServiceJoinDate",
    "referenceUpdateDates"
})
public class IFMUserReferenceTypeV1 {

    @XmlElementRef(name = "addressData", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMAddressTypeV2> addressData;
    @XmlElementRef(name = "birthDate", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> birthDate;
    @XmlElementRef(name = "contactReference", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMContactReferenceTypeV1> contactReference;
    @XmlElementRef(name = "name", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> name;
    @XmlElementRef(name = "onlineServiceJoinDate", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> onlineServiceJoinDate;
    @XmlElementRef(name = "referenceUpdateDates", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMReferenceUpdateDatesTypeV1> referenceUpdateDates;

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
     * Gets the value of the birthDate property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getBirthDate() {
        return birthDate;
    }

    /**
     * Sets the value of the birthDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setBirthDate(JAXBElement<XMLGregorianCalendar> value) {
        this.birthDate = value;
    }

    /**
     * Gets the value of the contactReference property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMContactReferenceTypeV1 }{@code >}
     *     
     */
    public JAXBElement<IFMContactReferenceTypeV1> getContactReference() {
        return contactReference;
    }

    /**
     * Sets the value of the contactReference property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMContactReferenceTypeV1 }{@code >}
     *     
     */
    public void setContactReference(JAXBElement<IFMContactReferenceTypeV1> value) {
        this.contactReference = value;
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
     * Gets the value of the onlineServiceJoinDate property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getOnlineServiceJoinDate() {
        return onlineServiceJoinDate;
    }

    /**
     * Sets the value of the onlineServiceJoinDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setOnlineServiceJoinDate(JAXBElement<XMLGregorianCalendar> value) {
        this.onlineServiceJoinDate = value;
    }

    /**
     * Gets the value of the referenceUpdateDates property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMReferenceUpdateDatesTypeV1 }{@code >}
     *     
     */
    public JAXBElement<IFMReferenceUpdateDatesTypeV1> getReferenceUpdateDates() {
        return referenceUpdateDates;
    }

    /**
     * Sets the value of the referenceUpdateDates property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMReferenceUpdateDatesTypeV1 }{@code >}
     *     
     */
    public void setReferenceUpdateDates(JAXBElement<IFMReferenceUpdateDatesTypeV1> value) {
        this.referenceUpdateDates = value;
    }

}
