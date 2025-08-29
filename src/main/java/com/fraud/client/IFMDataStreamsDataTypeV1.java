
package com.fraud.client;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMDataStreamsDataType_V1 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMDataStreamsDataType_V1">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="stream1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="stream2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="stream3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="stream4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="stream5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="stream6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="stream7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="stream8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="stream9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMDataStreamsDataType_V1", propOrder = {
    "stream1",
    "stream2",
    "stream3",
    "stream4",
    "stream5",
    "stream6",
    "stream7",
    "stream8",
    "stream9"
})
public class IFMDataStreamsDataTypeV1 {

    @XmlElementRef(name = "stream1", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> stream1;
    @XmlElementRef(name = "stream2", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> stream2;
    @XmlElementRef(name = "stream3", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> stream3;
    @XmlElementRef(name = "stream4", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> stream4;
    @XmlElementRef(name = "stream5", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> stream5;
    @XmlElementRef(name = "stream6", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> stream6;
    @XmlElementRef(name = "stream7", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> stream7;
    @XmlElementRef(name = "stream8", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> stream8;
    @XmlElementRef(name = "stream9", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> stream9;

    /**
     * Gets the value of the stream1 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getStream1() {
        return stream1;
    }

    /**
     * Sets the value of the stream1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setStream1(JAXBElement<String> value) {
        this.stream1 = value;
    }

    /**
     * Gets the value of the stream2 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getStream2() {
        return stream2;
    }

    /**
     * Sets the value of the stream2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setStream2(JAXBElement<String> value) {
        this.stream2 = value;
    }

    /**
     * Gets the value of the stream3 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getStream3() {
        return stream3;
    }

    /**
     * Sets the value of the stream3 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setStream3(JAXBElement<String> value) {
        this.stream3 = value;
    }

    /**
     * Gets the value of the stream4 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getStream4() {
        return stream4;
    }

    /**
     * Sets the value of the stream4 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setStream4(JAXBElement<String> value) {
        this.stream4 = value;
    }

    /**
     * Gets the value of the stream5 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getStream5() {
        return stream5;
    }

    /**
     * Sets the value of the stream5 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setStream5(JAXBElement<String> value) {
        this.stream5 = value;
    }

    /**
     * Gets the value of the stream6 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getStream6() {
        return stream6;
    }

    /**
     * Sets the value of the stream6 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setStream6(JAXBElement<String> value) {
        this.stream6 = value;
    }

    /**
     * Gets the value of the stream7 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getStream7() {
        return stream7;
    }

    /**
     * Sets the value of the stream7 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setStream7(JAXBElement<String> value) {
        this.stream7 = value;
    }

    /**
     * Gets the value of the stream8 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getStream8() {
        return stream8;
    }

    /**
     * Sets the value of the stream8 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setStream8(JAXBElement<String> value) {
        this.stream8 = value;
    }

    /**
     * Gets the value of the stream9 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getStream9() {
        return stream9;
    }

    /**
     * Sets the value of the stream9 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setStream9(JAXBElement<String> value) {
        this.stream9 = value;
    }

}
