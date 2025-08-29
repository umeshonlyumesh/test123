
package com.fraud.client;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for FF_WS_evaluateGeneric_V22_CustomFieldsSet_SetType complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="FF_WS_evaluateGeneric_V22_CustomFieldsSet_SetType">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="customFieldsSet_InnerSet" type="{http://eh.actimize.com}ArrayOfFF_WS_evaluateGeneric_V22_CustomFieldsSet_InnerSet_TupleType" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "FF_WS_evaluateGeneric_V22_CustomFieldsSet_SetType", propOrder = {
    "customFieldsSetInnerSet"
})
public class FFWSEvaluateGenericV22CustomFieldsSetSetType {

    @XmlElementRef(name = "customFieldsSet_InnerSet", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<ArrayOfFFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleType> customFieldsSetInnerSet;

    /**
     * Gets the value of the customFieldsSetInnerSet property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link ArrayOfFFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleType }{@code >}
     *     
     */
    public JAXBElement<ArrayOfFFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleType> getCustomFieldsSetInnerSet() {
        return customFieldsSetInnerSet;
    }

    /**
     * Sets the value of the customFieldsSetInnerSet property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link ArrayOfFFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleType }{@code >}
     *     
     */
    public void setCustomFieldsSetInnerSet(JAXBElement<ArrayOfFFWSEvaluateGenericV22CustomFieldsSetInnerSetTupleType> value) {
        this.customFieldsSetInnerSet = value;
    }

}
