
package com.fraud.client;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMWebDeviceType_V1 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMWebDeviceType_V1">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="adaptorResponseCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="browserAcceptLanguage" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="cookiesEnabled" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="dataCollectionResponseCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="deviceId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="flashDetected" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="flashEnabled" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="javaScriptEnabled" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="javaScriptFonts" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="javascriptPlugins" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="javascriptOperatingSystem" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMWebDeviceType_V1", propOrder = {
    "adaptorResponseCode",
    "browserAcceptLanguage",
    "cookiesEnabled",
    "dataCollectionResponseCd",
    "deviceId",
    "flashDetected",
    "flashEnabled",
    "javaScriptEnabled",
    "javaScriptFonts",
    "javascriptPlugins",
    "javascriptOperatingSystem"
})
public class IFMWebDeviceTypeV1 {

    @XmlElementRef(name = "adaptorResponseCode", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> adaptorResponseCode;
    @XmlElementRef(name = "browserAcceptLanguage", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> browserAcceptLanguage;
    @XmlElementRef(name = "cookiesEnabled", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> cookiesEnabled;
    @XmlElementRef(name = "dataCollectionResponseCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> dataCollectionResponseCd;
    @XmlElementRef(name = "deviceId", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> deviceId;
    @XmlElementRef(name = "flashDetected", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> flashDetected;
    @XmlElementRef(name = "flashEnabled", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> flashEnabled;
    @XmlElementRef(name = "javaScriptEnabled", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> javaScriptEnabled;
    @XmlElementRef(name = "javaScriptFonts", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> javaScriptFonts;
    @XmlElementRef(name = "javascriptPlugins", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> javascriptPlugins;
    @XmlElementRef(name = "javascriptOperatingSystem", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> javascriptOperatingSystem;

    /**
     * Gets the value of the adaptorResponseCode property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getAdaptorResponseCode() {
        return adaptorResponseCode;
    }

    /**
     * Sets the value of the adaptorResponseCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAdaptorResponseCode(JAXBElement<String> value) {
        this.adaptorResponseCode = value;
    }

    /**
     * Gets the value of the browserAcceptLanguage property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getBrowserAcceptLanguage() {
        return browserAcceptLanguage;
    }

    /**
     * Sets the value of the browserAcceptLanguage property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setBrowserAcceptLanguage(JAXBElement<String> value) {
        this.browserAcceptLanguage = value;
    }

    /**
     * Gets the value of the cookiesEnabled property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getCookiesEnabled() {
        return cookiesEnabled;
    }

    /**
     * Sets the value of the cookiesEnabled property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setCookiesEnabled(JAXBElement<Boolean> value) {
        this.cookiesEnabled = value;
    }

    /**
     * Gets the value of the dataCollectionResponseCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getDataCollectionResponseCd() {
        return dataCollectionResponseCd;
    }

    /**
     * Sets the value of the dataCollectionResponseCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setDataCollectionResponseCd(JAXBElement<String> value) {
        this.dataCollectionResponseCd = value;
    }

    /**
     * Gets the value of the deviceId property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getDeviceId() {
        return deviceId;
    }

    /**
     * Sets the value of the deviceId property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setDeviceId(JAXBElement<String> value) {
        this.deviceId = value;
    }

    /**
     * Gets the value of the flashDetected property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getFlashDetected() {
        return flashDetected;
    }

    /**
     * Sets the value of the flashDetected property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setFlashDetected(JAXBElement<Boolean> value) {
        this.flashDetected = value;
    }

    /**
     * Gets the value of the flashEnabled property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getFlashEnabled() {
        return flashEnabled;
    }

    /**
     * Sets the value of the flashEnabled property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setFlashEnabled(JAXBElement<Boolean> value) {
        this.flashEnabled = value;
    }

    /**
     * Gets the value of the javaScriptEnabled property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getJavaScriptEnabled() {
        return javaScriptEnabled;
    }

    /**
     * Sets the value of the javaScriptEnabled property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setJavaScriptEnabled(JAXBElement<Boolean> value) {
        this.javaScriptEnabled = value;
    }

    /**
     * Gets the value of the javaScriptFonts property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getJavaScriptFonts() {
        return javaScriptFonts;
    }

    /**
     * Sets the value of the javaScriptFonts property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setJavaScriptFonts(JAXBElement<String> value) {
        this.javaScriptFonts = value;
    }

    /**
     * Gets the value of the javascriptPlugins property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getJavascriptPlugins() {
        return javascriptPlugins;
    }

    /**
     * Sets the value of the javascriptPlugins property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setJavascriptPlugins(JAXBElement<String> value) {
        this.javascriptPlugins = value;
    }

    /**
     * Gets the value of the javascriptOperatingSystem property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getJavascriptOperatingSystem() {
        return javascriptOperatingSystem;
    }

    /**
     * Sets the value of the javascriptOperatingSystem property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setJavascriptOperatingSystem(JAXBElement<String> value) {
        this.javascriptOperatingSystem = value;
    }

}
