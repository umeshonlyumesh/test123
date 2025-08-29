
package com.fraud.client;

import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMMonetaryTransactionAType_V3 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMMonetaryTransactionAType_V3">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="batchId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="isOriginated" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="logicalFileSequenceId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="logicalInputFileCreationDateTime" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="logicalInputFileCreationNormalizedDateTime" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMMonetaryTransactionAType_V3", propOrder = {
    "batchId",
    "isOriginated",
    "logicalFileSequenceId",
    "logicalInputFileCreationDateTime",
    "logicalInputFileCreationNormalizedDateTime"
})
public class IFMMonetaryTransactionATypeV3 {

    @XmlElementRef(name = "batchId", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> batchId;
    @XmlElementRef(name = "isOriginated", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> isOriginated;
    @XmlElementRef(name = "logicalFileSequenceId", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> logicalFileSequenceId;
    @XmlElementRef(name = "logicalInputFileCreationDateTime", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> logicalInputFileCreationDateTime;
    @XmlElementRef(name = "logicalInputFileCreationNormalizedDateTime", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> logicalInputFileCreationNormalizedDateTime;

    /**
     * Gets the value of the batchId property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getBatchId() {
        return batchId;
    }

    /**
     * Sets the value of the batchId property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setBatchId(JAXBElement<String> value) {
        this.batchId = value;
    }

    /**
     * Gets the value of the isOriginated property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getIsOriginated() {
        return isOriginated;
    }

    /**
     * Sets the value of the isOriginated property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setIsOriginated(JAXBElement<Boolean> value) {
        this.isOriginated = value;
    }

    /**
     * Gets the value of the logicalFileSequenceId property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getLogicalFileSequenceId() {
        return logicalFileSequenceId;
    }

    /**
     * Sets the value of the logicalFileSequenceId property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setLogicalFileSequenceId(JAXBElement<String> value) {
        this.logicalFileSequenceId = value;
    }

    /**
     * Gets the value of the logicalInputFileCreationDateTime property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getLogicalInputFileCreationDateTime() {
        return logicalInputFileCreationDateTime;
    }

    /**
     * Sets the value of the logicalInputFileCreationDateTime property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setLogicalInputFileCreationDateTime(JAXBElement<XMLGregorianCalendar> value) {
        this.logicalInputFileCreationDateTime = value;
    }

    /**
     * Gets the value of the logicalInputFileCreationNormalizedDateTime property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getLogicalInputFileCreationNormalizedDateTime() {
        return logicalInputFileCreationNormalizedDateTime;
    }

    /**
     * Sets the value of the logicalInputFileCreationNormalizedDateTime property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setLogicalInputFileCreationNormalizedDateTime(JAXBElement<XMLGregorianCalendar> value) {
        this.logicalInputFileCreationNormalizedDateTime = value;
    }

}
