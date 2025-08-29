
package com.fraud.client;

import java.math.BigDecimal;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for FF_WS_evaluateGeneric_V22_CustomOut_TupleType complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="FF_WS_evaluateGeneric_V22_CustomOut_TupleType">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="actimizeAnalyticsScore" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="actimizeTransactionScore" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="actionResultsSet" type="{http://eh.actimize.com}FF_WS_evaluateGeneric_V22_ActionResultsSet_SetType" minOccurs="0"/>
 *         <element name="customFieldsSet" type="{http://eh.actimize.com}FF_WS_evaluateGeneric_V22_CustomFieldsSet_SetType" minOccurs="0"/>
 *         <element name="isAlertGenerated" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/>
 *         <element name="modelScoreCd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="operationKey" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="transactionKey" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="userAnalyticsScore" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "FF_WS_evaluateGeneric_V22_CustomOut_TupleType", propOrder = {
    "actimizeAnalyticsScore",
    "actimizeTransactionScore",
    "actionResultsSet",
    "customFieldsSet",
    "isAlertGenerated",
    "modelScoreCd",
    "operationKey",
    "transactionKey",
    "userAnalyticsScore"
})
public class FFWSEvaluateGenericV22CustomOutTupleType {

    @XmlElementRef(name = "actimizeAnalyticsScore", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> actimizeAnalyticsScore;
    @XmlElementRef(name = "actimizeTransactionScore", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> actimizeTransactionScore;
    @XmlElementRef(name = "actionResultsSet", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<FFWSEvaluateGenericV22ActionResultsSetSetType> actionResultsSet;
    @XmlElementRef(name = "customFieldsSet", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<FFWSEvaluateGenericV22CustomFieldsSetSetType> customFieldsSet;
    @XmlElementRef(name = "isAlertGenerated", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<Boolean> isAlertGenerated;
    @XmlElementRef(name = "modelScoreCd", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> modelScoreCd;
    @XmlElementRef(name = "operationKey", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> operationKey;
    @XmlElementRef(name = "transactionKey", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<String> transactionKey;
    @XmlElementRef(name = "userAnalyticsScore", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> userAnalyticsScore;

    /**
     * Gets the value of the actimizeAnalyticsScore property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getActimizeAnalyticsScore() {
        return actimizeAnalyticsScore;
    }

    /**
     * Sets the value of the actimizeAnalyticsScore property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setActimizeAnalyticsScore(JAXBElement<BigDecimal> value) {
        this.actimizeAnalyticsScore = value;
    }

    /**
     * Gets the value of the actimizeTransactionScore property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getActimizeTransactionScore() {
        return actimizeTransactionScore;
    }

    /**
     * Sets the value of the actimizeTransactionScore property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setActimizeTransactionScore(JAXBElement<BigDecimal> value) {
        this.actimizeTransactionScore = value;
    }

    /**
     * Gets the value of the actionResultsSet property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link FFWSEvaluateGenericV22ActionResultsSetSetType }{@code >}
     *     
     */
    public JAXBElement<FFWSEvaluateGenericV22ActionResultsSetSetType> getActionResultsSet() {
        return actionResultsSet;
    }

    /**
     * Sets the value of the actionResultsSet property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link FFWSEvaluateGenericV22ActionResultsSetSetType }{@code >}
     *     
     */
    public void setActionResultsSet(JAXBElement<FFWSEvaluateGenericV22ActionResultsSetSetType> value) {
        this.actionResultsSet = value;
    }

    /**
     * Gets the value of the customFieldsSet property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link FFWSEvaluateGenericV22CustomFieldsSetSetType }{@code >}
     *     
     */
    public JAXBElement<FFWSEvaluateGenericV22CustomFieldsSetSetType> getCustomFieldsSet() {
        return customFieldsSet;
    }

    /**
     * Sets the value of the customFieldsSet property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link FFWSEvaluateGenericV22CustomFieldsSetSetType }{@code >}
     *     
     */
    public void setCustomFieldsSet(JAXBElement<FFWSEvaluateGenericV22CustomFieldsSetSetType> value) {
        this.customFieldsSet = value;
    }

    /**
     * Gets the value of the isAlertGenerated property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public JAXBElement<Boolean> getIsAlertGenerated() {
        return isAlertGenerated;
    }

    /**
     * Sets the value of the isAlertGenerated property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Boolean }{@code >}
     *     
     */
    public void setIsAlertGenerated(JAXBElement<Boolean> value) {
        this.isAlertGenerated = value;
    }

    /**
     * Gets the value of the modelScoreCd property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getModelScoreCd() {
        return modelScoreCd;
    }

    /**
     * Sets the value of the modelScoreCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setModelScoreCd(JAXBElement<String> value) {
        this.modelScoreCd = value;
    }

    /**
     * Gets the value of the operationKey property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getOperationKey() {
        return operationKey;
    }

    /**
     * Sets the value of the operationKey property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setOperationKey(JAXBElement<String> value) {
        this.operationKey = value;
    }

    /**
     * Gets the value of the transactionKey property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getTransactionKey() {
        return transactionKey;
    }

    /**
     * Sets the value of the transactionKey property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTransactionKey(JAXBElement<String> value) {
        this.transactionKey = value;
    }

    /**
     * Gets the value of the userAnalyticsScore property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getUserAnalyticsScore() {
        return userAnalyticsScore;
    }

    /**
     * Sets the value of the userAnalyticsScore property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setUserAnalyticsScore(JAXBElement<BigDecimal> value) {
        this.userAnalyticsScore = value;
    }

}
