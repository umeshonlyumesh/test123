
package com.fraud.client;

import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMTransferTransactionType_V4 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMTransferTransactionType_V4">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="clearingSystemReference" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="createdFromTemplateInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="emailNotificationInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="executionDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="isAddEditPayee" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="isAddEditPayor" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="isEbill" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="isLastTransactionInBatch" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="isStandingOrder" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="numberOfApprovalsRequired" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         <element name="originatorIdentifierForPayee" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="originatorIdentifierForPayor" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="payeeCreateUpdateDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="paymentSpeedCd" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMTransferTransactionType_V4", propOrder = {
    "clearingSystemReference",
    "createdFromTemplateInd",
    "emailNotificationInd",
    "executionDate",
    "isAddEditPayee",
    "isAddEditPayor",
    "isEbill",
    "isLastTransactionInBatch",
    "isStandingOrder",
    "numberOfApprovalsRequired",
    "originatorIdentifierForPayee",
    "originatorIdentifierForPayor",
    "payeeCreateUpdateDate",
    "paymentSpeedCd"
})
public class IFMTransferTransactionTypeV4 {

    @XmlElementRef(name = "clearingSystemReference", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> clearingSystemReference;
    @XmlElementRef(name = "createdFromTemplateInd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> createdFromTemplateInd;
    @XmlElementRef(name = "emailNotificationInd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> emailNotificationInd;
    @XmlElementRef(name = "executionDate", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> executionDate;
    @XmlElementRef(name = "isAddEditPayee", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> isAddEditPayee;
    @XmlElementRef(name = "isAddEditPayor", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> isAddEditPayor;
    @XmlElementRef(name = "isEbill", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> isEbill;
    @XmlElementRef(name = "isLastTransactionInBatch", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> isLastTransactionInBatch;
    @XmlElementRef(name = "isStandingOrder", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> isStandingOrder;
    @XmlElementRef(name = "numberOfApprovalsRequired", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> numberOfApprovalsRequired;
    @XmlElementRef(name = "originatorIdentifierForPayee", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> originatorIdentifierForPayee;
    @XmlElementRef(name = "originatorIdentifierForPayor", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> originatorIdentifierForPayor;
    @XmlElementRef(name = "payeeCreateUpdateDate", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> payeeCreateUpdateDate;
    @XmlElementRef(name = "paymentSpeedCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> paymentSpeedCd;

    /**
     * Gets the value of the clearingSystemReference property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getClearingSystemReference() {
        return clearingSystemReference;
    }

    /**
     * Sets the value of the clearingSystemReference property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setClearingSystemReference(JAXBElement<String> value) {
        this.clearingSystemReference = value;
    }

    /**
     * Gets the value of the createdFromTemplateInd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getCreatedFromTemplateInd() {
        return createdFromTemplateInd;
    }

    /**
     * Sets the value of the createdFromTemplateInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setCreatedFromTemplateInd(JAXBElement<Boolean> value) {
        this.createdFromTemplateInd = value;
    }

    /**
     * Gets the value of the emailNotificationInd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getEmailNotificationInd() {
        return emailNotificationInd;
    }

    /**
     * Sets the value of the emailNotificationInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setEmailNotificationInd(JAXBElement<Boolean> value) {
        this.emailNotificationInd = value;
    }

    /**
     * Gets the value of the executionDate property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getExecutionDate() {
        return executionDate;
    }

    /**
     * Sets the value of the executionDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setExecutionDate(JAXBElement<XMLGregorianCalendar> value) {
        this.executionDate = value;
    }

    /**
     * Gets the value of the isAddEditPayee property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getIsAddEditPayee() {
        return isAddEditPayee;
    }

    /**
     * Sets the value of the isAddEditPayee property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setIsAddEditPayee(JAXBElement<Boolean> value) {
        this.isAddEditPayee = value;
    }

    /**
     * Gets the value of the isAddEditPayor property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getIsAddEditPayor() {
        return isAddEditPayor;
    }

    /**
     * Sets the value of the isAddEditPayor property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setIsAddEditPayor(JAXBElement<Boolean> value) {
        this.isAddEditPayor = value;
    }

    /**
     * Gets the value of the isEbill property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getIsEbill() {
        return isEbill;
    }

    /**
     * Sets the value of the isEbill property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setIsEbill(JAXBElement<Boolean> value) {
        this.isEbill = value;
    }

    /**
     * Gets the value of the isLastTransactionInBatch property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getIsLastTransactionInBatch() {
        return isLastTransactionInBatch;
    }

    /**
     * Sets the value of the isLastTransactionInBatch property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setIsLastTransactionInBatch(JAXBElement<Boolean> value) {
        this.isLastTransactionInBatch = value;
    }

    /**
     * Gets the value of the isStandingOrder property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getIsStandingOrder() {
        return isStandingOrder;
    }

    /**
     * Sets the value of the isStandingOrder property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setIsStandingOrder(JAXBElement<Boolean> value) {
        this.isStandingOrder = value;
    }

    /**
     * Gets the value of the numberOfApprovalsRequired property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getNumberOfApprovalsRequired() {
        return numberOfApprovalsRequired;
    }

    /**
     * Sets the value of the numberOfApprovalsRequired property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setNumberOfApprovalsRequired(JAXBElement<Integer> value) {
        this.numberOfApprovalsRequired = value;
    }

    /**
     * Gets the value of the originatorIdentifierForPayee property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getOriginatorIdentifierForPayee() {
        return originatorIdentifierForPayee;
    }

    /**
     * Sets the value of the originatorIdentifierForPayee property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setOriginatorIdentifierForPayee(JAXBElement<String> value) {
        this.originatorIdentifierForPayee = value;
    }

    /**
     * Gets the value of the originatorIdentifierForPayor property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getOriginatorIdentifierForPayor() {
        return originatorIdentifierForPayor;
    }

    /**
     * Sets the value of the originatorIdentifierForPayor property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setOriginatorIdentifierForPayor(JAXBElement<String> value) {
        this.originatorIdentifierForPayor = value;
    }

    /**
     * Gets the value of the payeeCreateUpdateDate property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getPayeeCreateUpdateDate() {
        return payeeCreateUpdateDate;
    }

    /**
     * Sets the value of the payeeCreateUpdateDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setPayeeCreateUpdateDate(JAXBElement<XMLGregorianCalendar> value) {
        this.payeeCreateUpdateDate = value;
    }

    /**
     * Gets the value of the paymentSpeedCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getPaymentSpeedCd() {
        return paymentSpeedCd;
    }

    /**
     * Sets the value of the paymentSpeedCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setPaymentSpeedCd(JAXBElement<Integer> value) {
        this.paymentSpeedCd = value;
    }

}
