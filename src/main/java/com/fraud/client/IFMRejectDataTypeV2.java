
package com.fraud.client;

import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMRejectDataType_V2 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMRejectDataType_V2">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="dataCompletenessLevel" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         <element name="rejectedNarrative" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="rejectedDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="rejectedTransactionInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="rejectedTypeCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMRejectDataType_V2", propOrder = {
    "dataCompletenessLevel",
    "rejectedNarrative",
    "rejectedDate",
    "rejectedTransactionInd",
    "rejectedTypeCd"
})
public class IFMRejectDataTypeV2 {

    @XmlElementRef(name = "dataCompletenessLevel", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> dataCompletenessLevel;
    @XmlElementRef(name = "rejectedNarrative", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> rejectedNarrative;
    @XmlElementRef(name = "rejectedDate", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> rejectedDate;
    @XmlElementRef(name = "rejectedTransactionInd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> rejectedTransactionInd;
    @XmlElementRef(name = "rejectedTypeCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> rejectedTypeCd;

    /**
     * Gets the value of the dataCompletenessLevel property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getDataCompletenessLevel() {
        return dataCompletenessLevel;
    }

    /**
     * Sets the value of the dataCompletenessLevel property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setDataCompletenessLevel(JAXBElement<Integer> value) {
        this.dataCompletenessLevel = value;
    }

    /**
     * Gets the value of the rejectedNarrative property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getRejectedNarrative() {
        return rejectedNarrative;
    }

    /**
     * Sets the value of the rejectedNarrative property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setRejectedNarrative(JAXBElement<String> value) {
        this.rejectedNarrative = value;
    }

    /**
     * Gets the value of the rejectedDate property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getRejectedDate() {
        return rejectedDate;
    }

    /**
     * Sets the value of the rejectedDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setRejectedDate(JAXBElement<XMLGregorianCalendar> value) {
        this.rejectedDate = value;
    }

    /**
     * Gets the value of the rejectedTransactionInd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getRejectedTransactionInd() {
        return rejectedTransactionInd;
    }

    /**
     * Sets the value of the rejectedTransactionInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setRejectedTransactionInd(JAXBElement<Boolean> value) {
        this.rejectedTransactionInd = value;
    }

    /**
     * Gets the value of the rejectedTypeCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getRejectedTypeCd() {
        return rejectedTypeCd;
    }

    /**
     * Sets the value of the rejectedTypeCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setRejectedTypeCd(JAXBElement<String> value) {
        this.rejectedTypeCd = value;
    }

}
