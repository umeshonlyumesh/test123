
package com.fraud.client;

import java.math.BigDecimal;
import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMPhoneSessionType_V2 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMPhoneSessionType_V2">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="authenticationChannel" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="authenticationMethod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="callSegmentCnt" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         <element name="callSegmentId" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         <element name="callSegmentStartTime" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="callSegmentEndTime" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="deviceSourceNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="duration" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="isInitiatedByCustomer" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="sessionDateTime" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMPhoneSessionType_V2", propOrder = {
    "authenticationChannel",
    "authenticationMethod",
    "callSegmentCnt",
    "callSegmentId",
    "callSegmentStartTime",
    "callSegmentEndTime",
    "deviceSourceNumber",
    "duration",
    "isInitiatedByCustomer",
    "sessionDateTime"
})
public class IFMPhoneSessionTypeV2 {

    @XmlElementRef(name = "authenticationChannel", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> authenticationChannel;
    @XmlElementRef(name = "authenticationMethod", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> authenticationMethod;
    @XmlElementRef(name = "callSegmentCnt", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> callSegmentCnt;
    @XmlElementRef(name = "callSegmentId", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> callSegmentId;
    @XmlElementRef(name = "callSegmentStartTime", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> callSegmentStartTime;
    @XmlElementRef(name = "callSegmentEndTime", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> callSegmentEndTime;
    @XmlElementRef(name = "deviceSourceNumber", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> deviceSourceNumber;
    @XmlElementRef(name = "duration", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> duration;
    @XmlElementRef(name = "isInitiatedByCustomer", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> isInitiatedByCustomer;
    @XmlElementRef(name = "sessionDateTime", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> sessionDateTime;

    /**
     * Gets the value of the authenticationChannel property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getAuthenticationChannel() {
        return authenticationChannel;
    }

    /**
     * Sets the value of the authenticationChannel property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAuthenticationChannel(JAXBElement<String> value) {
        this.authenticationChannel = value;
    }

    /**
     * Gets the value of the authenticationMethod property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getAuthenticationMethod() {
        return authenticationMethod;
    }

    /**
     * Sets the value of the authenticationMethod property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAuthenticationMethod(JAXBElement<String> value) {
        this.authenticationMethod = value;
    }

    /**
     * Gets the value of the callSegmentCnt property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getCallSegmentCnt() {
        return callSegmentCnt;
    }

    /**
     * Sets the value of the callSegmentCnt property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setCallSegmentCnt(JAXBElement<Integer> value) {
        this.callSegmentCnt = value;
    }

    /**
     * Gets the value of the callSegmentId property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getCallSegmentId() {
        return callSegmentId;
    }

    /**
     * Sets the value of the callSegmentId property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setCallSegmentId(JAXBElement<Integer> value) {
        this.callSegmentId = value;
    }

    /**
     * Gets the value of the callSegmentStartTime property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getCallSegmentStartTime() {
        return callSegmentStartTime;
    }

    /**
     * Sets the value of the callSegmentStartTime property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setCallSegmentStartTime(JAXBElement<XMLGregorianCalendar> value) {
        this.callSegmentStartTime = value;
    }

    /**
     * Gets the value of the callSegmentEndTime property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getCallSegmentEndTime() {
        return callSegmentEndTime;
    }

    /**
     * Sets the value of the callSegmentEndTime property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setCallSegmentEndTime(JAXBElement<XMLGregorianCalendar> value) {
        this.callSegmentEndTime = value;
    }

    /**
     * Gets the value of the deviceSourceNumber property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getDeviceSourceNumber() {
        return deviceSourceNumber;
    }

    /**
     * Sets the value of the deviceSourceNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setDeviceSourceNumber(JAXBElement<String> value) {
        this.deviceSourceNumber = value;
    }

    /**
     * Gets the value of the duration property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getDuration() {
        return duration;
    }

    /**
     * Sets the value of the duration property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setDuration(JAXBElement<BigDecimal> value) {
        this.duration = value;
    }

    /**
     * Gets the value of the isInitiatedByCustomer property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getIsInitiatedByCustomer() {
        return isInitiatedByCustomer;
    }

    /**
     * Sets the value of the isInitiatedByCustomer property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setIsInitiatedByCustomer(JAXBElement<Boolean> value) {
        this.isInitiatedByCustomer = value;
    }

    /**
     * Gets the value of the sessionDateTime property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getSessionDateTime() {
        return sessionDateTime;
    }

    /**
     * Sets the value of the sessionDateTime property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setSessionDateTime(JAXBElement<XMLGregorianCalendar> value) {
        this.sessionDateTime = value;
    }

}
