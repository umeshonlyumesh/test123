
package com.fraud.client;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMServicesTransactionType_V1 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMServicesTransactionType_V1">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="entityTypeCd" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         <element name="isRelationTypePrimary" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="reasonCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="relationTypeCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="transactionTypeCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMServicesTransactionType_V1", propOrder = {
    "entityTypeCd",
    "isRelationTypePrimary",
    "reasonCd",
    "relationTypeCd",
    "transactionTypeCd"
})
public class IFMServicesTransactionTypeV1 {

    @XmlElementRef(name = "entityTypeCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> entityTypeCd;
    @XmlElementRef(name = "isRelationTypePrimary", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> isRelationTypePrimary;
    @XmlElementRef(name = "reasonCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> reasonCd;
    @XmlElementRef(name = "relationTypeCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> relationTypeCd;
    @XmlElementRef(name = "transactionTypeCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> transactionTypeCd;

    /**
     * Gets the value of the entityTypeCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getEntityTypeCd() {
        return entityTypeCd;
    }

    /**
     * Sets the value of the entityTypeCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setEntityTypeCd(JAXBElement<Integer> value) {
        this.entityTypeCd = value;
    }

    /**
     * Gets the value of the isRelationTypePrimary property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getIsRelationTypePrimary() {
        return isRelationTypePrimary;
    }

    /**
     * Sets the value of the isRelationTypePrimary property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setIsRelationTypePrimary(JAXBElement<Boolean> value) {
        this.isRelationTypePrimary = value;
    }

    /**
     * Gets the value of the reasonCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getReasonCd() {
        return reasonCd;
    }

    /**
     * Sets the value of the reasonCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setReasonCd(JAXBElement<String> value) {
        this.reasonCd = value;
    }

    /**
     * Gets the value of the relationTypeCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getRelationTypeCd() {
        return relationTypeCd;
    }

    /**
     * Sets the value of the relationTypeCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setRelationTypeCd(JAXBElement<String> value) {
        this.relationTypeCd = value;
    }

    /**
     * Gets the value of the transactionTypeCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getTransactionTypeCd() {
        return transactionTypeCd;
    }

    /**
     * Sets the value of the transactionTypeCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTransactionTypeCd(JAXBElement<String> value) {
        this.transactionTypeCd = value;
    }

}
