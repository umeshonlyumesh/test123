
package com.fraud.client;

import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMRequestAndResponseDataType_V1 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMRequestAndResponseDataType_V1">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="RFPRejectReasonCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="correctedEndToEndIdentification" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="endToEndIdentification" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="monetaryTransactionId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="payByDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="paymentNetworkMessageType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="paymentRequestId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="refundRequested" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="refundedMonetaryTransactionDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="refundedMonetaryTransactionId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="relatedMessageCreationDateTime" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="relatedMessageId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="requestForInformationId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="requestForInformationReasonCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="responseInformationNotAvailableInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="responseToRequestCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMRequestAndResponseDataType_V1", propOrder = {
    "rfpRejectReasonCd",
    "correctedEndToEndIdentification",
    "endToEndIdentification",
    "monetaryTransactionId",
    "payByDate",
    "paymentNetworkMessageType",
    "paymentRequestId",
    "refundRequested",
    "refundedMonetaryTransactionDate",
    "refundedMonetaryTransactionId",
    "relatedMessageCreationDateTime",
    "relatedMessageId",
    "requestForInformationId",
    "requestForInformationReasonCd",
    "responseInformationNotAvailableInd",
    "responseToRequestCd"
})
public class IFMRequestAndResponseDataTypeV1 {

    @XmlElementRef(name = "RFPRejectReasonCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> rfpRejectReasonCd;
    @XmlElementRef(name = "correctedEndToEndIdentification", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> correctedEndToEndIdentification;
    @XmlElementRef(name = "endToEndIdentification", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> endToEndIdentification;
    @XmlElementRef(name = "monetaryTransactionId", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> monetaryTransactionId;
    @XmlElementRef(name = "payByDate", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> payByDate;
    @XmlElementRef(name = "paymentNetworkMessageType", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> paymentNetworkMessageType;
    @XmlElementRef(name = "paymentRequestId", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> paymentRequestId;
    @XmlElementRef(name = "refundRequested", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> refundRequested;
    @XmlElementRef(name = "refundedMonetaryTransactionDate", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> refundedMonetaryTransactionDate;
    @XmlElementRef(name = "refundedMonetaryTransactionId", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> refundedMonetaryTransactionId;
    @XmlElementRef(name = "relatedMessageCreationDateTime", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> relatedMessageCreationDateTime;
    @XmlElementRef(name = "relatedMessageId", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> relatedMessageId;
    @XmlElementRef(name = "requestForInformationId", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> requestForInformationId;
    @XmlElementRef(name = "requestForInformationReasonCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> requestForInformationReasonCd;
    @XmlElementRef(name = "responseInformationNotAvailableInd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> responseInformationNotAvailableInd;
    @XmlElementRef(name = "responseToRequestCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> responseToRequestCd;

    /**
     * Gets the value of the rfpRejectReasonCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getRFPRejectReasonCd() {
        return rfpRejectReasonCd;
    }

    /**
     * Sets the value of the rfpRejectReasonCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setRFPRejectReasonCd(JAXBElement<String> value) {
        this.rfpRejectReasonCd = value;
    }

    /**
     * Gets the value of the correctedEndToEndIdentification property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getCorrectedEndToEndIdentification() {
        return correctedEndToEndIdentification;
    }

    /**
     * Sets the value of the correctedEndToEndIdentification property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCorrectedEndToEndIdentification(JAXBElement<String> value) {
        this.correctedEndToEndIdentification = value;
    }

    /**
     * Gets the value of the endToEndIdentification property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getEndToEndIdentification() {
        return endToEndIdentification;
    }

    /**
     * Sets the value of the endToEndIdentification property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setEndToEndIdentification(JAXBElement<String> value) {
        this.endToEndIdentification = value;
    }

    /**
     * Gets the value of the monetaryTransactionId property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getMonetaryTransactionId() {
        return monetaryTransactionId;
    }

    /**
     * Sets the value of the monetaryTransactionId property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMonetaryTransactionId(JAXBElement<String> value) {
        this.monetaryTransactionId = value;
    }

    /**
     * Gets the value of the payByDate property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getPayByDate() {
        return payByDate;
    }

    /**
     * Sets the value of the payByDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setPayByDate(JAXBElement<XMLGregorianCalendar> value) {
        this.payByDate = value;
    }

    /**
     * Gets the value of the paymentNetworkMessageType property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getPaymentNetworkMessageType() {
        return paymentNetworkMessageType;
    }

    /**
     * Sets the value of the paymentNetworkMessageType property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setPaymentNetworkMessageType(JAXBElement<String> value) {
        this.paymentNetworkMessageType = value;
    }

    /**
     * Gets the value of the paymentRequestId property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getPaymentRequestId() {
        return paymentRequestId;
    }

    /**
     * Sets the value of the paymentRequestId property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setPaymentRequestId(JAXBElement<String> value) {
        this.paymentRequestId = value;
    }

    /**
     * Gets the value of the refundRequested property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getRefundRequested() {
        return refundRequested;
    }

    /**
     * Sets the value of the refundRequested property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setRefundRequested(JAXBElement<String> value) {
        this.refundRequested = value;
    }

    /**
     * Gets the value of the refundedMonetaryTransactionDate property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getRefundedMonetaryTransactionDate() {
        return refundedMonetaryTransactionDate;
    }

    /**
     * Sets the value of the refundedMonetaryTransactionDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setRefundedMonetaryTransactionDate(JAXBElement<XMLGregorianCalendar> value) {
        this.refundedMonetaryTransactionDate = value;
    }

    /**
     * Gets the value of the refundedMonetaryTransactionId property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getRefundedMonetaryTransactionId() {
        return refundedMonetaryTransactionId;
    }

    /**
     * Sets the value of the refundedMonetaryTransactionId property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setRefundedMonetaryTransactionId(JAXBElement<String> value) {
        this.refundedMonetaryTransactionId = value;
    }

    /**
     * Gets the value of the relatedMessageCreationDateTime property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getRelatedMessageCreationDateTime() {
        return relatedMessageCreationDateTime;
    }

    /**
     * Sets the value of the relatedMessageCreationDateTime property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setRelatedMessageCreationDateTime(JAXBElement<XMLGregorianCalendar> value) {
        this.relatedMessageCreationDateTime = value;
    }

    /**
     * Gets the value of the relatedMessageId property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getRelatedMessageId() {
        return relatedMessageId;
    }

    /**
     * Sets the value of the relatedMessageId property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setRelatedMessageId(JAXBElement<String> value) {
        this.relatedMessageId = value;
    }

    /**
     * Gets the value of the requestForInformationId property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getRequestForInformationId() {
        return requestForInformationId;
    }

    /**
     * Sets the value of the requestForInformationId property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setRequestForInformationId(JAXBElement<String> value) {
        this.requestForInformationId = value;
    }

    /**
     * Gets the value of the requestForInformationReasonCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getRequestForInformationReasonCd() {
        return requestForInformationReasonCd;
    }

    /**
     * Sets the value of the requestForInformationReasonCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setRequestForInformationReasonCd(JAXBElement<String> value) {
        this.requestForInformationReasonCd = value;
    }

    /**
     * Gets the value of the responseInformationNotAvailableInd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getResponseInformationNotAvailableInd() {
        return responseInformationNotAvailableInd;
    }

    /**
     * Sets the value of the responseInformationNotAvailableInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setResponseInformationNotAvailableInd(JAXBElement<Boolean> value) {
        this.responseInformationNotAvailableInd = value;
    }

    /**
     * Gets the value of the responseToRequestCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getResponseToRequestCd() {
        return responseToRequestCd;
    }

    /**
     * Sets the value of the responseToRequestCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setResponseToRequestCd(JAXBElement<String> value) {
        this.responseToRequestCd = value;
    }

}
