
package com.fraud.client;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMRemittanceInformationType_V2 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMRemittanceInformationType_V2">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="adviceDeliveryAddress" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="adviceDeliveryMethod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="adviceId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="remittanceInfo1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="remittanceInfo2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="remittanceInfo3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="remittanceInfo4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="remittanceInfo5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMRemittanceInformationType_V2", propOrder = {
    "adviceDeliveryAddress",
    "adviceDeliveryMethod",
    "adviceId",
    "remittanceInfo1",
    "remittanceInfo2",
    "remittanceInfo3",
    "remittanceInfo4",
    "remittanceInfo5"
})
public class IFMRemittanceInformationTypeV2 {

    @XmlElementRef(name = "adviceDeliveryAddress", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> adviceDeliveryAddress;
    @XmlElementRef(name = "adviceDeliveryMethod", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> adviceDeliveryMethod;
    @XmlElementRef(name = "adviceId", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> adviceId;
    @XmlElementRef(name = "remittanceInfo1", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> remittanceInfo1;
    @XmlElementRef(name = "remittanceInfo2", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> remittanceInfo2;
    @XmlElementRef(name = "remittanceInfo3", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> remittanceInfo3;
    @XmlElementRef(name = "remittanceInfo4", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> remittanceInfo4;
    @XmlElementRef(name = "remittanceInfo5", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> remittanceInfo5;

    /**
     * Gets the value of the adviceDeliveryAddress property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getAdviceDeliveryAddress() {
        return adviceDeliveryAddress;
    }

    /**
     * Sets the value of the adviceDeliveryAddress property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAdviceDeliveryAddress(JAXBElement<String> value) {
        this.adviceDeliveryAddress = value;
    }

    /**
     * Gets the value of the adviceDeliveryMethod property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getAdviceDeliveryMethod() {
        return adviceDeliveryMethod;
    }

    /**
     * Sets the value of the adviceDeliveryMethod property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAdviceDeliveryMethod(JAXBElement<String> value) {
        this.adviceDeliveryMethod = value;
    }

    /**
     * Gets the value of the adviceId property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getAdviceId() {
        return adviceId;
    }

    /**
     * Sets the value of the adviceId property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAdviceId(JAXBElement<String> value) {
        this.adviceId = value;
    }

    /**
     * Gets the value of the remittanceInfo1 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getRemittanceInfo1() {
        return remittanceInfo1;
    }

    /**
     * Sets the value of the remittanceInfo1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setRemittanceInfo1(JAXBElement<String> value) {
        this.remittanceInfo1 = value;
    }

    /**
     * Gets the value of the remittanceInfo2 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getRemittanceInfo2() {
        return remittanceInfo2;
    }

    /**
     * Sets the value of the remittanceInfo2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setRemittanceInfo2(JAXBElement<String> value) {
        this.remittanceInfo2 = value;
    }

    /**
     * Gets the value of the remittanceInfo3 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getRemittanceInfo3() {
        return remittanceInfo3;
    }

    /**
     * Sets the value of the remittanceInfo3 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setRemittanceInfo3(JAXBElement<String> value) {
        this.remittanceInfo3 = value;
    }

    /**
     * Gets the value of the remittanceInfo4 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getRemittanceInfo4() {
        return remittanceInfo4;
    }

    /**
     * Sets the value of the remittanceInfo4 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setRemittanceInfo4(JAXBElement<String> value) {
        this.remittanceInfo4 = value;
    }

    /**
     * Gets the value of the remittanceInfo5 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getRemittanceInfo5() {
        return remittanceInfo5;
    }

    /**
     * Sets the value of the remittanceInfo5 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setRemittanceInfo5(JAXBElement<String> value) {
        this.remittanceInfo5 = value;
    }

}
