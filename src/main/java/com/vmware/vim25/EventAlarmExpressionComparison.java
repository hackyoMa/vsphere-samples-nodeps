package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "EventAlarmExpressionComparison",
   propOrder = {"attributeName", "operator", "value"}
)
public class EventAlarmExpressionComparison extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String attributeName;
   @XmlElement(
      required = true
   )
   protected String operator;
   @XmlElement(
      required = true
   )
   protected String value;

   public String getAttributeName() {
      return this.attributeName;
   }

   public void setAttributeName(String var1) {
      this.attributeName = var1;
   }

   public String getOperator() {
      return this.operator;
   }

   public void setOperator(String var1) {
      this.operator = var1;
   }

   public String getValue() {
      return this.value;
   }

   public void setValue(String var1) {
      this.value = var1;
   }
}
