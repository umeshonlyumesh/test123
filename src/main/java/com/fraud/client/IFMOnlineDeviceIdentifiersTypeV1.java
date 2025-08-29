
package com.fraud.client;

import java.math.BigDecimal;
import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMOnlineDeviceIdentifiersType_V1 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMOnlineDeviceIdentifiersType_V1">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="firstSeen" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="idConfidence" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="lastEvent" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="lookupCount" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         <element name="onlineDeviceId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="reportCount" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMOnlineDeviceIdentifiersType_V1", propOrder = {
    "firstSeen",
    "idConfidence",
    "lastEvent",
    "lookupCount",
    "onlineDeviceId",
    "reportCount"
})
public class IFMOnlineDeviceIdentifiersTypeV1 {

    @XmlElementRef(name = "firstSeen", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> firstSeen;
    @XmlElementRef(name = "idConfidence", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> idConfidence;
    @XmlElementRef(name = "lastEvent", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> lastEvent;
    @XmlElementRef(name = "lookupCount", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> lookupCount;
    @XmlElementRef(name = "onlineDeviceId", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> onlineDeviceId;
    @XmlElementRef(name = "reportCount", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> reportCount;

    /**
     * Gets the value of the firstSeen property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getFirstSeen() {
        return firstSeen;
    }

    /**
     * Sets the value of the firstSeen property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setFirstSeen(JAXBElement<XMLGregorianCalendar> value) {
        this.firstSeen = value;
    }

    /**
     * Gets the value of the idConfidence property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getIdConfidence() {
        return idConfidence;
    }

    /**
     * Sets the value of the idConfidence property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setIdConfidence(JAXBElement<BigDecimal> value) {
        this.idConfidence = value;
    }

    /**
     * Gets the value of the lastEvent property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getLastEvent() {
        return lastEvent;
    }

    /**
     * Sets the value of the lastEvent property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setLastEvent(JAXBElement<XMLGregorianCalendar> value) {
        this.lastEvent = value;
    }

    /**
     * Gets the value of the lookupCount property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getLookupCount() {
        return lookupCount;
    }

    /**
     * Sets the value of the lookupCount property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setLookupCount(JAXBElement<Integer> value) {
        this.lookupCount = value;
    }

    /**
     * Gets the value of the onlineDeviceId property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getOnlineDeviceId() {
        return onlineDeviceId;
    }

    /**
     * Sets the value of the onlineDeviceId property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setOnlineDeviceId(JAXBElement<String> value) {
        this.onlineDeviceId = value;
    }

    /**
     * Gets the value of the reportCount property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getReportCount() {
        return reportCount;
    }

    /**
     * Sets the value of the reportCount property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setReportCount(JAXBElement<Integer> value) {
        this.reportCount = value;
    }

}
