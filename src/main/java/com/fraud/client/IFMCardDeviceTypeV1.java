
package com.fraud.client;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMCardDeviceType_V1 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMCardDeviceType_V1">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="acquiringInstitutionId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="addressData" type="{http://eh.actimize.com}IFMAddressType_V2" minOccurs="0"/>
 *         <element name="branch" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="cardAcceptorId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="isTerminalCardCaptureCapable" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="merchantCategoryCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="nameLocation" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="networkId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="onUsInd" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="ownerName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="panEntryCapability" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="panEntryModeCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="posTerminalAttendanceCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="posTerminalIndicatorCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="terminalCapabilities" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="terminalId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="terminalTypeCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="transactionCategoryCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMCardDeviceType_V1", propOrder = {
    "acquiringInstitutionId",
    "addressData",
    "branch",
    "cardAcceptorId",
    "isTerminalCardCaptureCapable",
    "merchantCategoryCd",
    "nameLocation",
    "networkId",
    "onUsInd",
    "ownerName",
    "panEntryCapability",
    "panEntryModeCd",
    "posTerminalAttendanceCd",
    "posTerminalIndicatorCd",
    "terminalCapabilities",
    "terminalId",
    "terminalTypeCd",
    "transactionCategoryCd"
})
public class IFMCardDeviceTypeV1 {

    @XmlElementRef(name = "acquiringInstitutionId", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> acquiringInstitutionId;
    @XmlElementRef(name = "addressData", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IFMAddressTypeV2> addressData;
    @XmlElementRef(name = "branch", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> branch;
    @XmlElementRef(name = "cardAcceptorId", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> cardAcceptorId;
    @XmlElementRef(name = "isTerminalCardCaptureCapable", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> isTerminalCardCaptureCapable;
    @XmlElementRef(name = "merchantCategoryCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> merchantCategoryCd;
    @XmlElementRef(name = "nameLocation", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> nameLocation;
    @XmlElementRef(name = "networkId", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> networkId;
    @XmlElementRef(name = "onUsInd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> onUsInd;
    @XmlElementRef(name = "ownerName", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> ownerName;
    @XmlElementRef(name = "panEntryCapability", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> panEntryCapability;
    @XmlElementRef(name = "panEntryModeCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> panEntryModeCd;
    @XmlElementRef(name = "posTerminalAttendanceCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> posTerminalAttendanceCd;
    @XmlElementRef(name = "posTerminalIndicatorCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> posTerminalIndicatorCd;
    @XmlElementRef(name = "terminalCapabilities", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> terminalCapabilities;
    @XmlElementRef(name = "terminalId", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> terminalId;
    @XmlElementRef(name = "terminalTypeCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> terminalTypeCd;
    @XmlElementRef(name = "transactionCategoryCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> transactionCategoryCd;

    /**
     * Gets the value of the acquiringInstitutionId property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getAcquiringInstitutionId() {
        return acquiringInstitutionId;
    }

    /**
     * Sets the value of the acquiringInstitutionId property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAcquiringInstitutionId(JAXBElement<String> value) {
        this.acquiringInstitutionId = value;
    }

    /**
     * Gets the value of the addressData property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     *     
     */
    public JAXBElement<IFMAddressTypeV2> getAddressData() {
        return addressData;
    }

    /**
     * Sets the value of the addressData property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IFMAddressTypeV2 }{@code >}
     *     
     */
    public void setAddressData(JAXBElement<IFMAddressTypeV2> value) {
        this.addressData = value;
    }

    /**
     * Gets the value of the branch property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getBranch() {
        return branch;
    }

    /**
     * Sets the value of the branch property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setBranch(JAXBElement<String> value) {
        this.branch = value;
    }

    /**
     * Gets the value of the cardAcceptorId property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getCardAcceptorId() {
        return cardAcceptorId;
    }

    /**
     * Sets the value of the cardAcceptorId property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCardAcceptorId(JAXBElement<String> value) {
        this.cardAcceptorId = value;
    }

    /**
     * Gets the value of the isTerminalCardCaptureCapable property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getIsTerminalCardCaptureCapable() {
        return isTerminalCardCaptureCapable;
    }

    /**
     * Sets the value of the isTerminalCardCaptureCapable property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setIsTerminalCardCaptureCapable(JAXBElement<Boolean> value) {
        this.isTerminalCardCaptureCapable = value;
    }

    /**
     * Gets the value of the merchantCategoryCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getMerchantCategoryCd() {
        return merchantCategoryCd;
    }

    /**
     * Sets the value of the merchantCategoryCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMerchantCategoryCd(JAXBElement<String> value) {
        this.merchantCategoryCd = value;
    }

    /**
     * Gets the value of the nameLocation property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getNameLocation() {
        return nameLocation;
    }

    /**
     * Sets the value of the nameLocation property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setNameLocation(JAXBElement<String> value) {
        this.nameLocation = value;
    }

    /**
     * Gets the value of the networkId property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getNetworkId() {
        return networkId;
    }

    /**
     * Sets the value of the networkId property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setNetworkId(JAXBElement<String> value) {
        this.networkId = value;
    }

    /**
     * Gets the value of the onUsInd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getOnUsInd() {
        return onUsInd;
    }

    /**
     * Sets the value of the onUsInd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setOnUsInd(JAXBElement<Boolean> value) {
        this.onUsInd = value;
    }

    /**
     * Gets the value of the ownerName property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getOwnerName() {
        return ownerName;
    }

    /**
     * Sets the value of the ownerName property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setOwnerName(JAXBElement<String> value) {
        this.ownerName = value;
    }

    /**
     * Gets the value of the panEntryCapability property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getPanEntryCapability() {
        return panEntryCapability;
    }

    /**
     * Sets the value of the panEntryCapability property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setPanEntryCapability(JAXBElement<String> value) {
        this.panEntryCapability = value;
    }

    /**
     * Gets the value of the panEntryModeCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getPanEntryModeCd() {
        return panEntryModeCd;
    }

    /**
     * Sets the value of the panEntryModeCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setPanEntryModeCd(JAXBElement<String> value) {
        this.panEntryModeCd = value;
    }

    /**
     * Gets the value of the posTerminalAttendanceCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getPosTerminalAttendanceCd() {
        return posTerminalAttendanceCd;
    }

    /**
     * Sets the value of the posTerminalAttendanceCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setPosTerminalAttendanceCd(JAXBElement<String> value) {
        this.posTerminalAttendanceCd = value;
    }

    /**
     * Gets the value of the posTerminalIndicatorCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getPosTerminalIndicatorCd() {
        return posTerminalIndicatorCd;
    }

    /**
     * Sets the value of the posTerminalIndicatorCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setPosTerminalIndicatorCd(JAXBElement<String> value) {
        this.posTerminalIndicatorCd = value;
    }

    /**
     * Gets the value of the terminalCapabilities property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getTerminalCapabilities() {
        return terminalCapabilities;
    }

    /**
     * Sets the value of the terminalCapabilities property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTerminalCapabilities(JAXBElement<String> value) {
        this.terminalCapabilities = value;
    }

    /**
     * Gets the value of the terminalId property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getTerminalId() {
        return terminalId;
    }

    /**
     * Sets the value of the terminalId property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTerminalId(JAXBElement<String> value) {
        this.terminalId = value;
    }

    /**
     * Gets the value of the terminalTypeCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getTerminalTypeCd() {
        return terminalTypeCd;
    }

    /**
     * Sets the value of the terminalTypeCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTerminalTypeCd(JAXBElement<String> value) {
        this.terminalTypeCd = value;
    }

    /**
     * Gets the value of the transactionCategoryCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getTransactionCategoryCd() {
        return transactionCategoryCd;
    }

    /**
     * Sets the value of the transactionCategoryCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTransactionCategoryCd(JAXBElement<String> value) {
        this.transactionCategoryCd = value;
    }

}
