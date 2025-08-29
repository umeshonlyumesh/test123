
package com.fraud.client;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ArrayOfFF_WS_evaluateGeneric_V22_ActionResultsSet_InnerSet_TupleType complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="ArrayOfFF_WS_evaluateGeneric_V22_ActionResultsSet_InnerSet_TupleType">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="FF_WS_evaluateGeneric_V22_ActionResultsSet_InnerSet_TupleType" type="{http://eh.actimize.com}FF_WS_evaluateGeneric_V22_ActionResultsSet_InnerSet_TupleType" maxOccurs="unbounded" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfFF_WS_evaluateGeneric_V22_ActionResultsSet_InnerSet_TupleType", propOrder = {
    "ffwsEvaluateGenericV22ActionResultsSetInnerSetTupleType"
})
public class ArrayOfFFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType {

    @XmlElement(name = "FF_WS_evaluateGeneric_V22_ActionResultsSet_InnerSet_TupleType", nillable = true)
    protected List<FFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType> ffwsEvaluateGenericV22ActionResultsSetInnerSetTupleType;

    /**
     * Gets the value of the ffwsEvaluateGenericV22ActionResultsSetInnerSetTupleType property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the ffwsEvaluateGenericV22ActionResultsSetInnerSetTupleType property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getFFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link FFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType }
     * 
     * 
     * @return
     *     The value of the ffwsEvaluateGenericV22ActionResultsSetInnerSetTupleType property.
     */
    public List<FFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType> getFFWSEvaluateGenericV22ActionResultsSetInnerSetTupleType() {
        if (ffwsEvaluateGenericV22ActionResultsSetInnerSetTupleType == null) {
            ffwsEvaluateGenericV22ActionResultsSetInnerSetTupleType = new ArrayList<>();
        }
        return this.ffwsEvaluateGenericV22ActionResultsSetInnerSetTupleType;
    }

}
