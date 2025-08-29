
package com.fraud.client;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for FF_WS_evaluateGeneric_V22_Generic_TupleType complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="FF_WS_evaluateGeneric_V22_Generic_TupleType">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="generic" type="{http://eh.actimize.com}TF_WS_evaluateGeneric_V2_Generic_Type" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "FF_WS_evaluateGeneric_V22_Generic_TupleType", propOrder = {
    "generic"
})
public class FFWSEvaluateGenericV22GenericTupleType {

    @XmlElementRef(name = "generic", namespace = "http://eh.actimize.com", type = JAXBElement.class, required = false)
    protected JAXBElement<TFWSEvaluateGenericV2GenericType> generic;

    /**
     * Gets the value of the generic property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link TFWSEvaluateGenericV2GenericType }{@code >}
     *     
     */
    public JAXBElement<TFWSEvaluateGenericV2GenericType> getGeneric() {
        return generic;
    }

    /**
     * Sets the value of the generic property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link TFWSEvaluateGenericV2GenericType }{@code >}
     *     
     */
    public void setGeneric(JAXBElement<TFWSEvaluateGenericV2GenericType> value) {
        this.generic = value;
    }

}
