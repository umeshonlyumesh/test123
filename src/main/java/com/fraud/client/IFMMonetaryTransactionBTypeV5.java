
package com.fraud.client;

import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMMonetaryTransactionBType_V5 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMMonetaryTransactionBType_V5">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="addendaRecordCount" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         <element name="fundsDirectionCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="instrumentDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         <element name="instrumentNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="instrumentTypeCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="isRedeposit" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="isTruncated" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="isTxnOnUs" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="memo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="oppAccountKey" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="oppPartyKey" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="payeeAccountKey" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="payeeAliasKey" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="payeeDataAccountNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="payeePartyKey" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="transactionId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMMonetaryTransactionBType_V5", propOrder = {
    "addendaRecordCount",
    "fundsDirectionCd",
    "instrumentDate",
    "instrumentNumber",
    "instrumentTypeCd",
    "isRedeposit",
    "isTruncated",
    "isTxnOnUs",
    "memo",
    "oppAccountKey",
    "oppPartyKey",
    "payeeAccountKey",
    "payeeAliasKey",
    "payeeDataAccountNumber",
    "payeePartyKey",
    "transactionId"
})
public class IFMMonetaryTransactionBTypeV5 {

    @XmlElementRef(name = "addendaRecordCount", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> addendaRecordCount;
    @XmlElementRef(name = "fundsDirectionCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> fundsDirectionCd;
    @XmlElementRef(name = "instrumentDate", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<XMLGregorianCalendar> instrumentDate;
    @XmlElementRef(name = "instrumentNumber", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> instrumentNumber;
    @XmlElementRef(name = "instrumentTypeCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> instrumentTypeCd;
    @XmlElementRef(name = "isRedeposit", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> isRedeposit;
    @XmlElementRef(name = "isTruncated", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> isTruncated;
    @XmlElementRef(name = "isTxnOnUs", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> isTxnOnUs;
    @XmlElementRef(name = "memo", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> memo;
    @XmlElementRef(name = "oppAccountKey", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> oppAccountKey;
    @XmlElementRef(name = "oppPartyKey", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> oppPartyKey;
    @XmlElementRef(name = "payeeAccountKey", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> payeeAccountKey;
    @XmlElementRef(name = "payeeAliasKey", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> payeeAliasKey;
    @XmlElementRef(name = "payeeDataAccountNumber", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> payeeDataAccountNumber;
    @XmlElementRef(name = "payeePartyKey", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> payeePartyKey;
    @XmlElementRef(name = "transactionId", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> transactionId;

    /**
     * Gets the value of the addendaRecordCount property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getAddendaRecordCount() {
        return addendaRecordCount;
    }

    /**
     * Sets the value of the addendaRecordCount property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setAddendaRecordCount(JAXBElement<Integer> value) {
        this.addendaRecordCount = value;
    }

    /**
     * Gets the value of the fundsDirectionCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getFundsDirectionCd() {
        return fundsDirectionCd;
    }

    /**
     * Sets the value of the fundsDirectionCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setFundsDirectionCd(JAXBElement<String> value) {
        this.fundsDirectionCd = value;
    }

    /**
     * Gets the value of the instrumentDate property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public JAXBElement<XMLGregorianCalendar> getInstrumentDate() {
        return instrumentDate;
    }

    /**
     * Sets the value of the instrumentDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link XMLGregorianCalendar }{@code >}
     *     
     */
    public void setInstrumentDate(JAXBElement<XMLGregorianCalendar> value) {
        this.instrumentDate = value;
    }

    /**
     * Gets the value of the instrumentNumber property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getInstrumentNumber() {
        return instrumentNumber;
    }

    /**
     * Sets the value of the instrumentNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setInstrumentNumber(JAXBElement<String> value) {
        this.instrumentNumber = value;
    }

    /**
     * Gets the value of the instrumentTypeCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getInstrumentTypeCd() {
        return instrumentTypeCd;
    }

    /**
     * Sets the value of the instrumentTypeCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setInstrumentTypeCd(JAXBElement<String> value) {
        this.instrumentTypeCd = value;
    }

    /**
     * Gets the value of the isRedeposit property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getIsRedeposit() {
        return isRedeposit;
    }

    /**
     * Sets the value of the isRedeposit property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setIsRedeposit(JAXBElement<Boolean> value) {
        this.isRedeposit = value;
    }

    /**
     * Gets the value of the isTruncated property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getIsTruncated() {
        return isTruncated;
    }

    /**
     * Sets the value of the isTruncated property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setIsTruncated(JAXBElement<Boolean> value) {
        this.isTruncated = value;
    }

    /**
     * Gets the value of the isTxnOnUs property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getIsTxnOnUs() {
        return isTxnOnUs;
    }

    /**
     * Sets the value of the isTxnOnUs property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setIsTxnOnUs(JAXBElement<Boolean> value) {
        this.isTxnOnUs = value;
    }

    /**
     * Gets the value of the memo property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getMemo() {
        return memo;
    }

    /**
     * Sets the value of the memo property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMemo(JAXBElement<String> value) {
        this.memo = value;
    }

    /**
     * Gets the value of the oppAccountKey property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getOppAccountKey() {
        return oppAccountKey;
    }

    /**
     * Sets the value of the oppAccountKey property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setOppAccountKey(JAXBElement<String> value) {
        this.oppAccountKey = value;
    }

    /**
     * Gets the value of the oppPartyKey property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getOppPartyKey() {
        return oppPartyKey;
    }

    /**
     * Sets the value of the oppPartyKey property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setOppPartyKey(JAXBElement<String> value) {
        this.oppPartyKey = value;
    }

    /**
     * Gets the value of the payeeAccountKey property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getPayeeAccountKey() {
        return payeeAccountKey;
    }

    /**
     * Sets the value of the payeeAccountKey property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setPayeeAccountKey(JAXBElement<String> value) {
        this.payeeAccountKey = value;
    }

    /**
     * Gets the value of the payeeAliasKey property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getPayeeAliasKey() {
        return payeeAliasKey;
    }

    /**
     * Sets the value of the payeeAliasKey property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setPayeeAliasKey(JAXBElement<String> value) {
        this.payeeAliasKey = value;
    }

    /**
     * Gets the value of the payeeDataAccountNumber property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getPayeeDataAccountNumber() {
        return payeeDataAccountNumber;
    }

    /**
     * Sets the value of the payeeDataAccountNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setPayeeDataAccountNumber(JAXBElement<String> value) {
        this.payeeDataAccountNumber = value;
    }

    /**
     * Gets the value of the payeePartyKey property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getPayeePartyKey() {
        return payeePartyKey;
    }

    /**
     * Sets the value of the payeePartyKey property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setPayeePartyKey(JAXBElement<String> value) {
        this.payeePartyKey = value;
    }

    /**
     * Gets the value of the transactionId property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getTransactionId() {
        return transactionId;
    }

    /**
     * Sets the value of the transactionId property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTransactionId(JAXBElement<String> value) {
        this.transactionId = value;
    }

}
