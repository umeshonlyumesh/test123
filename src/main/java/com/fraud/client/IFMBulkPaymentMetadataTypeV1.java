
package com.fraud.client;

import java.math.BigDecimal;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMBulkPaymentMetadataType_V1 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMBulkPaymentMetadataType_V1">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="creditEntryCount" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         <element name="debitEntryCount" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         <element name="entriesDetailCount" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         <element name="entryAndAddendaCount" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         <element name="hashTotal" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="totalCreditEntryDollarAmount" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="totalDebitEntryDollarAmount" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMBulkPaymentMetadataType_V1", propOrder = {
    "creditEntryCount",
    "debitEntryCount",
    "entriesDetailCount",
    "entryAndAddendaCount",
    "hashTotal",
    "totalCreditEntryDollarAmount",
    "totalDebitEntryDollarAmount"
})
public class IFMBulkPaymentMetadataTypeV1 {

    @XmlElementRef(name = "creditEntryCount", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> creditEntryCount;
    @XmlElementRef(name = "debitEntryCount", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> debitEntryCount;
    @XmlElementRef(name = "entriesDetailCount", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> entriesDetailCount;
    @XmlElementRef(name = "entryAndAddendaCount", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> entryAndAddendaCount;
    @XmlElementRef(name = "hashTotal", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> hashTotal;
    @XmlElementRef(name = "totalCreditEntryDollarAmount", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> totalCreditEntryDollarAmount;
    @XmlElementRef(name = "totalDebitEntryDollarAmount", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> totalDebitEntryDollarAmount;

    /**
     * Gets the value of the creditEntryCount property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getCreditEntryCount() {
        return creditEntryCount;
    }

    /**
     * Sets the value of the creditEntryCount property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setCreditEntryCount(JAXBElement<Integer> value) {
        this.creditEntryCount = value;
    }

    /**
     * Gets the value of the debitEntryCount property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getDebitEntryCount() {
        return debitEntryCount;
    }

    /**
     * Sets the value of the debitEntryCount property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setDebitEntryCount(JAXBElement<Integer> value) {
        this.debitEntryCount = value;
    }

    /**
     * Gets the value of the entriesDetailCount property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getEntriesDetailCount() {
        return entriesDetailCount;
    }

    /**
     * Sets the value of the entriesDetailCount property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setEntriesDetailCount(JAXBElement<Integer> value) {
        this.entriesDetailCount = value;
    }

    /**
     * Gets the value of the entryAndAddendaCount property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getEntryAndAddendaCount() {
        return entryAndAddendaCount;
    }

    /**
     * Sets the value of the entryAndAddendaCount property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setEntryAndAddendaCount(JAXBElement<Integer> value) {
        this.entryAndAddendaCount = value;
    }

    /**
     * Gets the value of the hashTotal property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getHashTotal() {
        return hashTotal;
    }

    /**
     * Sets the value of the hashTotal property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setHashTotal(JAXBElement<BigDecimal> value) {
        this.hashTotal = value;
    }

    /**
     * Gets the value of the totalCreditEntryDollarAmount property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getTotalCreditEntryDollarAmount() {
        return totalCreditEntryDollarAmount;
    }

    /**
     * Sets the value of the totalCreditEntryDollarAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setTotalCreditEntryDollarAmount(JAXBElement<BigDecimal> value) {
        this.totalCreditEntryDollarAmount = value;
    }

    /**
     * Gets the value of the totalDebitEntryDollarAmount property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getTotalDebitEntryDollarAmount() {
        return totalDebitEntryDollarAmount;
    }

    /**
     * Sets the value of the totalDebitEntryDollarAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setTotalDebitEntryDollarAmount(JAXBElement<BigDecimal> value) {
        this.totalDebitEntryDollarAmount = value;
    }

}
