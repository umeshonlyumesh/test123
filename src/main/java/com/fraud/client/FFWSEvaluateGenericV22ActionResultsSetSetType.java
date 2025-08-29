
package com.fraud.client;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for FF_WS_evaluateGeneric_V22_ActionResultsSet_SetType complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="FF_WS_evaluateGeneric_V22_ActionResultsSet_SetType">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="actionResultsSet_InnerSet" type="{http://eh.actimize.com}ArrayOfFF_WS_evaluateGeneric_V22_ActionResultsSet_InnerSet_TupleType" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "FF_WS_evaluateGeneric_V22_ActionResultsSet_SetType", propOrder = {
    "actionResultsSetInnerSet"
})
public class FFWSEvaluateGenericV22ActionResultsSetSetType {

    @XmlElementRef(name = "actionResultsSet_InnerSet", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<ArrayOfFFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType> actionResultsSetInnerSet;

    /**
     * Gets the value of the actionResultsSetInnerSet property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link ArrayOfFFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType }{@code >}
     *     
     */
    public JAXBElement<ArrayOfFFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType> getActionResultsSetInnerSet() {
        return actionResultsSetInnerSet;
    }

    /**
     * Sets the value of the actionResultsSetInnerSet property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link ArrayOfFFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType }{@code >}
     *     
     */
    public void setActionResultsSetInnerSet(JAXBElement<ArrayOfFFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType> value) {
        this.actionResultsSetInnerSet = value;
    }

}
