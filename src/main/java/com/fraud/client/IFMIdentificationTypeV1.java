
package com.fraud.client;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMIdentificationType_V1 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMIdentificationType_V1">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="method1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="method1Detail" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMIdentificationType_V1", propOrder = {
    "method1",
    "method1Detail"
})
public class IFMIdentificationTypeV1 {

    @XmlElementRef(name = "method1", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> method1;
    @XmlElementRef(name = "method1Detail", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> method1Detail;

    /**
     * Gets the value of the method1 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getMethod1() {
        return method1;
    }

    /**
     * Sets the value of the method1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMethod1(JAXBElement<String> value) {
        this.method1 = value;
    }

    /**
     * Gets the value of the method1Detail property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getMethod1Detail() {
        return method1Detail;
    }

    /**
     * Sets the value of the method1Detail property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMethod1Detail(JAXBElement<String> value) {
        this.method1Detail = value;
    }

}
