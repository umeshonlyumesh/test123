
package com.fraud.client;

import java.math.BigDecimal;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMDepositMetadata_V2 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMDepositMetadata_V2">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="creditItemCount" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         <element name="netNormalizedAmount" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="totalCreditsCashNormalizedAmount" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="totalCreditItemNormalizedAmount" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="totalDebitCashNormalizedAmount" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMDepositMetadata_V2", propOrder = {
    "creditItemCount",
    "netNormalizedAmount",
    "totalCreditsCashNormalizedAmount",
    "totalCreditItemNormalizedAmount",
    "totalDebitCashNormalizedAmount"
})
public class IFMDepositMetadataV2 {

    @XmlElementRef(name = "creditItemCount", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> creditItemCount;
    @XmlElementRef(name = "netNormalizedAmount", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> netNormalizedAmount;
    @XmlElementRef(name = "totalCreditsCashNormalizedAmount", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> totalCreditsCashNormalizedAmount;
    @XmlElementRef(name = "totalCreditItemNormalizedAmount", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> totalCreditItemNormalizedAmount;
    @XmlElementRef(name = "totalDebitCashNormalizedAmount", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> totalDebitCashNormalizedAmount;

    /**
     * Gets the value of the creditItemCount property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getCreditItemCount() {
        return creditItemCount;
    }

    /**
     * Sets the value of the creditItemCount property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setCreditItemCount(JAXBElement<Integer> value) {
        this.creditItemCount = value;
    }

    /**
     * Gets the value of the netNormalizedAmount property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getNetNormalizedAmount() {
        return netNormalizedAmount;
    }

    /**
     * Sets the value of the netNormalizedAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setNetNormalizedAmount(JAXBElement<BigDecimal> value) {
        this.netNormalizedAmount = value;
    }

    /**
     * Gets the value of the totalCreditsCashNormalizedAmount property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getTotalCreditsCashNormalizedAmount() {
        return totalCreditsCashNormalizedAmount;
    }

    /**
     * Sets the value of the totalCreditsCashNormalizedAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setTotalCreditsCashNormalizedAmount(JAXBElement<BigDecimal> value) {
        this.totalCreditsCashNormalizedAmount = value;
    }

    /**
     * Gets the value of the totalCreditItemNormalizedAmount property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getTotalCreditItemNormalizedAmount() {
        return totalCreditItemNormalizedAmount;
    }

    /**
     * Sets the value of the totalCreditItemNormalizedAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setTotalCreditItemNormalizedAmount(JAXBElement<BigDecimal> value) {
        this.totalCreditItemNormalizedAmount = value;
    }

    /**
     * Gets the value of the totalDebitCashNormalizedAmount property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getTotalDebitCashNormalizedAmount() {
        return totalDebitCashNormalizedAmount;
    }

    /**
     * Sets the value of the totalDebitCashNormalizedAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setTotalDebitCashNormalizedAmount(JAXBElement<BigDecimal> value) {
        this.totalDebitCashNormalizedAmount = value;
    }

}
