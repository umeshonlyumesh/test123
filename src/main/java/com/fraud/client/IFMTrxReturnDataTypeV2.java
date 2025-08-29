
package com.fraud.client;

import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMTrxReturnDataType_V2 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMTrxReturnDataType_V2">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="endorsementDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="isReturnDepositEligible" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="originalTrxId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="returnCount" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         <element name="returnReasonStandardCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="returnReasonCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="returnReasonRemarks" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMTrxReturnDataType_V2", propOrder = {
    "endorsementDate",
    "isReturnDepositEligible",
    "originalTrxId",
    "returnCount",
    "returnReasonStandardCd",
    "returnReasonCode",
    "returnReasonRemarks"
})
public class IFMTrxReturnDataTypeV2 {

    @XmlElementRef(name = "endorsementDate", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> endorsementDate;
    @XmlElementRef(name = "isReturnDepositEligible", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> isReturnDepositEligible;
    @XmlElementRef(name = "originalTrxId", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> originalTrxId;
    @XmlElementRef(name = "returnCount", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> returnCount;
    @XmlElementRef(name = "returnReasonStandardCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> returnReasonStandardCd;
    @XmlElementRef(name = "returnReasonCode", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> returnReasonCode;
    @XmlElementRef(name = "returnReasonRemarks", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> returnReasonRemarks;

    /**
     * Gets the value of the endorsementDate property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getEndorsementDate() {
        return endorsementDate;
    }

    /**
     * Sets the value of the endorsementDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setEndorsementDate(JAXBElement<XMLGregorianCalendar> value) {
        this.endorsementDate = value;
    }

    /**
     * Gets the value of the isReturnDepositEligible property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getIsReturnDepositEligible() {
        return isReturnDepositEligible;
    }

    /**
     * Sets the value of the isReturnDepositEligible property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setIsReturnDepositEligible(JAXBElement<Boolean> value) {
        this.isReturnDepositEligible = value;
    }

    /**
     * Gets the value of the originalTrxId property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getOriginalTrxId() {
        return originalTrxId;
    }

    /**
     * Sets the value of the originalTrxId property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setOriginalTrxId(JAXBElement<String> value) {
        this.originalTrxId = value;
    }

    /**
     * Gets the value of the returnCount property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getReturnCount() {
        return returnCount;
    }

    /**
     * Sets the value of the returnCount property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setReturnCount(JAXBElement<Integer> value) {
        this.returnCount = value;
    }

    /**
     * Gets the value of the returnReasonStandardCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getReturnReasonStandardCd() {
        return returnReasonStandardCd;
    }

    /**
     * Sets the value of the returnReasonStandardCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setReturnReasonStandardCd(JAXBElement<String> value) {
        this.returnReasonStandardCd = value;
    }

    /**
     * Gets the value of the returnReasonCode property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getReturnReasonCode() {
        return returnReasonCode;
    }

    /**
     * Sets the value of the returnReasonCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setReturnReasonCode(JAXBElement<String> value) {
        this.returnReasonCode = value;
    }

    /**
     * Gets the value of the returnReasonRemarks property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getReturnReasonRemarks() {
        return returnReasonRemarks;
    }

    /**
     * Sets the value of the returnReasonRemarks property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setReturnReasonRemarks(JAXBElement<String> value) {
        this.returnReasonRemarks = value;
    }

}
