
package com.fraud.client;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMRequestForInformationType_V1 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMRequestForInformationType_V1">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="incorrectInformationCode1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="incorrectInformationCode10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="incorrectInformationCode2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="incorrectInformationCode3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="incorrectInformationCode4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="incorrectInformationCode5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="incorrectInformationCode6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="incorrectInformationCode7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="incorrectInformationCode8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="incorrectInformationCode9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="incorrectInformationNarrative1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="incorrectInformationNarrative10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="incorrectInformationNarrative2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="incorrectInformationNarrative3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="incorrectInformationNarrative4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="incorrectInformationNarrative5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="incorrectInformationNarrative6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="incorrectInformationNarrative7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="incorrectInformationNarrative8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="incorrectInformationNarrative9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="missingInformationCode1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="missingInformationCode2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="missingInformationCode3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="missingInformationCode4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="missingInformationCode5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="missingInformationCode6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="missingInformationNarrative1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="missingInformationNarrative2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMRequestForInformationType_V1", propOrder = {
    "incorrectInformationCode1",
    "incorrectInformationCode10",
    "incorrectInformationCode2",
    "incorrectInformationCode3",
    "incorrectInformationCode4",
    "incorrectInformationCode5",
    "incorrectInformationCode6",
    "incorrectInformationCode7",
    "incorrectInformationCode8",
    "incorrectInformationCode9",
    "incorrectInformationNarrative1",
    "incorrectInformationNarrative10",
    "incorrectInformationNarrative2",
    "incorrectInformationNarrative3",
    "incorrectInformationNarrative4",
    "incorrectInformationNarrative5",
    "incorrectInformationNarrative6",
    "incorrectInformationNarrative7",
    "incorrectInformationNarrative8",
    "incorrectInformationNarrative9",
    "missingInformationCode1",
    "missingInformationCode2",
    "missingInformationCode3",
    "missingInformationCode4",
    "missingInformationCode5",
    "missingInformationCode6",
    "missingInformationNarrative1",
    "missingInformationNarrative2"
})
public class IFMRequestForInformationTypeV1 {

    @XmlElementRef(name = "incorrectInformationCode1", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> incorrectInformationCode1;
    @XmlElementRef(name = "incorrectInformationCode10", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> incorrectInformationCode10;
    @XmlElementRef(name = "incorrectInformationCode2", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> incorrectInformationCode2;
    @XmlElementRef(name = "incorrectInformationCode3", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> incorrectInformationCode3;
    @XmlElementRef(name = "incorrectInformationCode4", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> incorrectInformationCode4;
    @XmlElementRef(name = "incorrectInformationCode5", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> incorrectInformationCode5;
    @XmlElementRef(name = "incorrectInformationCode6", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> incorrectInformationCode6;
    @XmlElementRef(name = "incorrectInformationCode7", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> incorrectInformationCode7;
    @XmlElementRef(name = "incorrectInformationCode8", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> incorrectInformationCode8;
    @XmlElementRef(name = "incorrectInformationCode9", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> incorrectInformationCode9;
    @XmlElementRef(name = "incorrectInformationNarrative1", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> incorrectInformationNarrative1;
    @XmlElementRef(name = "incorrectInformationNarrative10", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> incorrectInformationNarrative10;
    @XmlElementRef(name = "incorrectInformationNarrative2", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> incorrectInformationNarrative2;
    @XmlElementRef(name = "incorrectInformationNarrative3", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> incorrectInformationNarrative3;
    @XmlElementRef(name = "incorrectInformationNarrative4", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> incorrectInformationNarrative4;
    @XmlElementRef(name = "incorrectInformationNarrative5", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> incorrectInformationNarrative5;
    @XmlElementRef(name = "incorrectInformationNarrative6", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> incorrectInformationNarrative6;
    @XmlElementRef(name = "incorrectInformationNarrative7", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> incorrectInformationNarrative7;
    @XmlElementRef(name = "incorrectInformationNarrative8", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> incorrectInformationNarrative8;
    @XmlElementRef(name = "incorrectInformationNarrative9", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> incorrectInformationNarrative9;
    @XmlElementRef(name = "missingInformationCode1", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> missingInformationCode1;
    @XmlElementRef(name = "missingInformationCode2", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> missingInformationCode2;
    @XmlElementRef(name = "missingInformationCode3", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> missingInformationCode3;
    @XmlElementRef(name = "missingInformationCode4", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> missingInformationCode4;
    @XmlElementRef(name = "missingInformationCode5", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> missingInformationCode5;
    @XmlElementRef(name = "missingInformationCode6", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> missingInformationCode6;
    @XmlElementRef(name = "missingInformationNarrative1", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> missingInformationNarrative1;
    @XmlElementRef(name = "missingInformationNarrative2", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> missingInformationNarrative2;

    /**
     * Gets the value of the incorrectInformationCode1 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIncorrectInformationCode1() {
        return incorrectInformationCode1;
    }

    /**
     * Sets the value of the incorrectInformationCode1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIncorrectInformationCode1(JAXBElement<String> value) {
        this.incorrectInformationCode1 = value;
    }

    /**
     * Gets the value of the incorrectInformationCode10 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIncorrectInformationCode10() {
        return incorrectInformationCode10;
    }

    /**
     * Sets the value of the incorrectInformationCode10 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIncorrectInformationCode10(JAXBElement<String> value) {
        this.incorrectInformationCode10 = value;
    }

    /**
     * Gets the value of the incorrectInformationCode2 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIncorrectInformationCode2() {
        return incorrectInformationCode2;
    }

    /**
     * Sets the value of the incorrectInformationCode2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIncorrectInformationCode2(JAXBElement<String> value) {
        this.incorrectInformationCode2 = value;
    }

    /**
     * Gets the value of the incorrectInformationCode3 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIncorrectInformationCode3() {
        return incorrectInformationCode3;
    }

    /**
     * Sets the value of the incorrectInformationCode3 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIncorrectInformationCode3(JAXBElement<String> value) {
        this.incorrectInformationCode3 = value;
    }

    /**
     * Gets the value of the incorrectInformationCode4 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIncorrectInformationCode4() {
        return incorrectInformationCode4;
    }

    /**
     * Sets the value of the incorrectInformationCode4 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIncorrectInformationCode4(JAXBElement<String> value) {
        this.incorrectInformationCode4 = value;
    }

    /**
     * Gets the value of the incorrectInformationCode5 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIncorrectInformationCode5() {
        return incorrectInformationCode5;
    }

    /**
     * Sets the value of the incorrectInformationCode5 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIncorrectInformationCode5(JAXBElement<String> value) {
        this.incorrectInformationCode5 = value;
    }

    /**
     * Gets the value of the incorrectInformationCode6 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIncorrectInformationCode6() {
        return incorrectInformationCode6;
    }

    /**
     * Sets the value of the incorrectInformationCode6 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIncorrectInformationCode6(JAXBElement<String> value) {
        this.incorrectInformationCode6 = value;
    }

    /**
     * Gets the value of the incorrectInformationCode7 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIncorrectInformationCode7() {
        return incorrectInformationCode7;
    }

    /**
     * Sets the value of the incorrectInformationCode7 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIncorrectInformationCode7(JAXBElement<String> value) {
        this.incorrectInformationCode7 = value;
    }

    /**
     * Gets the value of the incorrectInformationCode8 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIncorrectInformationCode8() {
        return incorrectInformationCode8;
    }

    /**
     * Sets the value of the incorrectInformationCode8 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIncorrectInformationCode8(JAXBElement<String> value) {
        this.incorrectInformationCode8 = value;
    }

    /**
     * Gets the value of the incorrectInformationCode9 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIncorrectInformationCode9() {
        return incorrectInformationCode9;
    }

    /**
     * Sets the value of the incorrectInformationCode9 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIncorrectInformationCode9(JAXBElement<String> value) {
        this.incorrectInformationCode9 = value;
    }

    /**
     * Gets the value of the incorrectInformationNarrative1 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIncorrectInformationNarrative1() {
        return incorrectInformationNarrative1;
    }

    /**
     * Sets the value of the incorrectInformationNarrative1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIncorrectInformationNarrative1(JAXBElement<String> value) {
        this.incorrectInformationNarrative1 = value;
    }

    /**
     * Gets the value of the incorrectInformationNarrative10 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIncorrectInformationNarrative10() {
        return incorrectInformationNarrative10;
    }

    /**
     * Sets the value of the incorrectInformationNarrative10 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIncorrectInformationNarrative10(JAXBElement<String> value) {
        this.incorrectInformationNarrative10 = value;
    }

    /**
     * Gets the value of the incorrectInformationNarrative2 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIncorrectInformationNarrative2() {
        return incorrectInformationNarrative2;
    }

    /**
     * Sets the value of the incorrectInformationNarrative2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIncorrectInformationNarrative2(JAXBElement<String> value) {
        this.incorrectInformationNarrative2 = value;
    }

    /**
     * Gets the value of the incorrectInformationNarrative3 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIncorrectInformationNarrative3() {
        return incorrectInformationNarrative3;
    }

    /**
     * Sets the value of the incorrectInformationNarrative3 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIncorrectInformationNarrative3(JAXBElement<String> value) {
        this.incorrectInformationNarrative3 = value;
    }

    /**
     * Gets the value of the incorrectInformationNarrative4 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIncorrectInformationNarrative4() {
        return incorrectInformationNarrative4;
    }

    /**
     * Sets the value of the incorrectInformationNarrative4 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIncorrectInformationNarrative4(JAXBElement<String> value) {
        this.incorrectInformationNarrative4 = value;
    }

    /**
     * Gets the value of the incorrectInformationNarrative5 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIncorrectInformationNarrative5() {
        return incorrectInformationNarrative5;
    }

    /**
     * Sets the value of the incorrectInformationNarrative5 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIncorrectInformationNarrative5(JAXBElement<String> value) {
        this.incorrectInformationNarrative5 = value;
    }

    /**
     * Gets the value of the incorrectInformationNarrative6 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIncorrectInformationNarrative6() {
        return incorrectInformationNarrative6;
    }

    /**
     * Sets the value of the incorrectInformationNarrative6 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIncorrectInformationNarrative6(JAXBElement<String> value) {
        this.incorrectInformationNarrative6 = value;
    }

    /**
     * Gets the value of the incorrectInformationNarrative7 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIncorrectInformationNarrative7() {
        return incorrectInformationNarrative7;
    }

    /**
     * Sets the value of the incorrectInformationNarrative7 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIncorrectInformationNarrative7(JAXBElement<String> value) {
        this.incorrectInformationNarrative7 = value;
    }

    /**
     * Gets the value of the incorrectInformationNarrative8 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIncorrectInformationNarrative8() {
        return incorrectInformationNarrative8;
    }

    /**
     * Sets the value of the incorrectInformationNarrative8 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIncorrectInformationNarrative8(JAXBElement<String> value) {
        this.incorrectInformationNarrative8 = value;
    }

    /**
     * Gets the value of the incorrectInformationNarrative9 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIncorrectInformationNarrative9() {
        return incorrectInformationNarrative9;
    }

    /**
     * Sets the value of the incorrectInformationNarrative9 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIncorrectInformationNarrative9(JAXBElement<String> value) {
        this.incorrectInformationNarrative9 = value;
    }

    /**
     * Gets the value of the missingInformationCode1 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getMissingInformationCode1() {
        return missingInformationCode1;
    }

    /**
     * Sets the value of the missingInformationCode1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMissingInformationCode1(JAXBElement<String> value) {
        this.missingInformationCode1 = value;
    }

    /**
     * Gets the value of the missingInformationCode2 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getMissingInformationCode2() {
        return missingInformationCode2;
    }

    /**
     * Sets the value of the missingInformationCode2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMissingInformationCode2(JAXBElement<String> value) {
        this.missingInformationCode2 = value;
    }

    /**
     * Gets the value of the missingInformationCode3 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getMissingInformationCode3() {
        return missingInformationCode3;
    }

    /**
     * Sets the value of the missingInformationCode3 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMissingInformationCode3(JAXBElement<String> value) {
        this.missingInformationCode3 = value;
    }

    /**
     * Gets the value of the missingInformationCode4 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getMissingInformationCode4() {
        return missingInformationCode4;
    }

    /**
     * Sets the value of the missingInformationCode4 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMissingInformationCode4(JAXBElement<String> value) {
        this.missingInformationCode4 = value;
    }

    /**
     * Gets the value of the missingInformationCode5 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getMissingInformationCode5() {
        return missingInformationCode5;
    }

    /**
     * Sets the value of the missingInformationCode5 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMissingInformationCode5(JAXBElement<String> value) {
        this.missingInformationCode5 = value;
    }

    /**
     * Gets the value of the missingInformationCode6 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getMissingInformationCode6() {
        return missingInformationCode6;
    }

    /**
     * Sets the value of the missingInformationCode6 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMissingInformationCode6(JAXBElement<String> value) {
        this.missingInformationCode6 = value;
    }

    /**
     * Gets the value of the missingInformationNarrative1 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getMissingInformationNarrative1() {
        return missingInformationNarrative1;
    }

    /**
     * Sets the value of the missingInformationNarrative1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMissingInformationNarrative1(JAXBElement<String> value) {
        this.missingInformationNarrative1 = value;
    }

    /**
     * Gets the value of the missingInformationNarrative2 property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getMissingInformationNarrative2() {
        return missingInformationNarrative2;
    }

    /**
     * Sets the value of the missingInformationNarrative2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMissingInformationNarrative2(JAXBElement<String> value) {
        this.missingInformationNarrative2 = value;
    }

}
