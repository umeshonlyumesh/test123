
package com.fraud.client;

import java.math.BigDecimal;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IFMExternalSystemScoreData_V3 complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="IFMExternalSystemScoreData_V3">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="externalSystem1ReasonCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="externalSystem1Score" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         <element name="externalSystem2ReasonCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="externalSystem2Score" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         <element name="externalSystem3ReasonCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="externalSystem3Score" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         <element name="externalSystemCheckSignatureVerificationScore" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         <element name="externalSystemCheckVerificationScore" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         <element name="isLowExternalSystem1ScoreMostRisky" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="isLowExternalSystem2ScoreMostRisky" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="isLowExternalSystem3ScoreMostRisky" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="partyOnBoardingScore" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="partyOnBoardingThresholdScore" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IFMExternalSystemScoreData_V3", propOrder = {
    "externalSystem1ReasonCode",
    "externalSystem1Score",
    "externalSystem2ReasonCode",
    "externalSystem2Score",
    "externalSystem3ReasonCode",
    "externalSystem3Score",
    "externalSystemCheckSignatureVerificationScore",
    "externalSystemCheckVerificationScore",
    "isLowExternalSystem1ScoreMostRisky",
    "isLowExternalSystem2ScoreMostRisky",
    "isLowExternalSystem3ScoreMostRisky",
    "partyOnBoardingScore",
    "partyOnBoardingThresholdScore"
})
public class IFMExternalSystemScoreDataV3 {

    @XmlElementRef(name = "externalSystem1ReasonCode", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> externalSystem1ReasonCode;
    @XmlElementRef(name = "externalSystem1Score", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> externalSystem1Score;
    @XmlElementRef(name = "externalSystem2ReasonCode", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> externalSystem2ReasonCode;
    @XmlElementRef(name = "externalSystem2Score", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> externalSystem2Score;
    @XmlElementRef(name = "externalSystem3ReasonCode", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> externalSystem3ReasonCode;
    @XmlElementRef(name = "externalSystem3Score", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> externalSystem3Score;
    @XmlElementRef(name = "externalSystemCheckSignatureVerificationScore", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> externalSystemCheckSignatureVerificationScore;
    @XmlElementRef(name = "externalSystemCheckVerificationScore", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> externalSystemCheckVerificationScore;
    @XmlElementRef(name = "isLowExternalSystem1ScoreMostRisky", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> isLowExternalSystem1ScoreMostRisky;
    @XmlElementRef(name = "isLowExternalSystem2ScoreMostRisky", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> isLowExternalSystem2ScoreMostRisky;
    @XmlElementRef(name = "isLowExternalSystem3ScoreMostRisky", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> isLowExternalSystem3ScoreMostRisky;
    @XmlElementRef(name = "partyOnBoardingScore", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> partyOnBoardingScore;
    @XmlElementRef(name = "partyOnBoardingThresholdScore", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> partyOnBoardingThresholdScore;

    /**
     * Gets the value of the externalSystem1ReasonCode property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getExternalSystem1ReasonCode() {
        return externalSystem1ReasonCode;
    }

    /**
     * Sets the value of the externalSystem1ReasonCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setExternalSystem1ReasonCode(JAXBElement<String> value) {
        this.externalSystem1ReasonCode = value;
    }

    /**
     * Gets the value of the externalSystem1Score property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getExternalSystem1Score() {
        return externalSystem1Score;
    }

    /**
     * Sets the value of the externalSystem1Score property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setExternalSystem1Score(JAXBElement<Integer> value) {
        this.externalSystem1Score = value;
    }

    /**
     * Gets the value of the externalSystem2ReasonCode property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getExternalSystem2ReasonCode() {
        return externalSystem2ReasonCode;
    }

    /**
     * Sets the value of the externalSystem2ReasonCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setExternalSystem2ReasonCode(JAXBElement<String> value) {
        this.externalSystem2ReasonCode = value;
    }

    /**
     * Gets the value of the externalSystem2Score property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getExternalSystem2Score() {
        return externalSystem2Score;
    }

    /**
     * Sets the value of the externalSystem2Score property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setExternalSystem2Score(JAXBElement<Integer> value) {
        this.externalSystem2Score = value;
    }

    /**
     * Gets the value of the externalSystem3ReasonCode property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getExternalSystem3ReasonCode() {
        return externalSystem3ReasonCode;
    }

    /**
     * Sets the value of the externalSystem3ReasonCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setExternalSystem3ReasonCode(JAXBElement<String> value) {
        this.externalSystem3ReasonCode = value;
    }

    /**
     * Gets the value of the externalSystem3Score property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getExternalSystem3Score() {
        return externalSystem3Score;
    }

    /**
     * Sets the value of the externalSystem3Score property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setExternalSystem3Score(JAXBElement<Integer> value) {
        this.externalSystem3Score = value;
    }

    /**
     * Gets the value of the externalSystemCheckSignatureVerificationScore property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getExternalSystemCheckSignatureVerificationScore() {
        return externalSystemCheckSignatureVerificationScore;
    }

    /**
     * Sets the value of the externalSystemCheckSignatureVerificationScore property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setExternalSystemCheckSignatureVerificationScore(JAXBElement<Integer> value) {
        this.externalSystemCheckSignatureVerificationScore = value;
    }

    /**
     * Gets the value of the externalSystemCheckVerificationScore property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getExternalSystemCheckVerificationScore() {
        return externalSystemCheckVerificationScore;
    }

    /**
     * Sets the value of the externalSystemCheckVerificationScore property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setExternalSystemCheckVerificationScore(JAXBElement<Integer> value) {
        this.externalSystemCheckVerificationScore = value;
    }

    /**
     * Gets the value of the isLowExternalSystem1ScoreMostRisky property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getIsLowExternalSystem1ScoreMostRisky() {
        return isLowExternalSystem1ScoreMostRisky;
    }

    /**
     * Sets the value of the isLowExternalSystem1ScoreMostRisky property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setIsLowExternalSystem1ScoreMostRisky(JAXBElement<Boolean> value) {
        this.isLowExternalSystem1ScoreMostRisky = value;
    }

    /**
     * Gets the value of the isLowExternalSystem2ScoreMostRisky property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getIsLowExternalSystem2ScoreMostRisky() {
        return isLowExternalSystem2ScoreMostRisky;
    }

    /**
     * Sets the value of the isLowExternalSystem2ScoreMostRisky property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setIsLowExternalSystem2ScoreMostRisky(JAXBElement<Boolean> value) {
        this.isLowExternalSystem2ScoreMostRisky = value;
    }

    /**
     * Gets the value of the isLowExternalSystem3ScoreMostRisky property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getIsLowExternalSystem3ScoreMostRisky() {
        return isLowExternalSystem3ScoreMostRisky;
    }

    /**
     * Sets the value of the isLowExternalSystem3ScoreMostRisky property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setIsLowExternalSystem3ScoreMostRisky(JAXBElement<Boolean> value) {
        this.isLowExternalSystem3ScoreMostRisky = value;
    }

    /**
     * Gets the value of the partyOnBoardingScore property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getPartyOnBoardingScore() {
        return partyOnBoardingScore;
    }

    /**
     * Sets the value of the partyOnBoardingScore property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setPartyOnBoardingScore(JAXBElement<BigDecimal> value) {
        this.partyOnBoardingScore = value;
    }

    /**
     * Gets the value of the partyOnBoardingThresholdScore property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getPartyOnBoardingThresholdScore() {
        return partyOnBoardingThresholdScore;
    }

    /**
     * Sets the value of the partyOnBoardingThresholdScore property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setPartyOnBoardingThresholdScore(JAXBElement<BigDecimal> value) {
        this.partyOnBoardingThresholdScore = value;
    }

}
