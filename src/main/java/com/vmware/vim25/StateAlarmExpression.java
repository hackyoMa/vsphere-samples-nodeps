package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "StateAlarmExpression",
   propOrder = {"operator", "type", "statePath", "yellow", "red"}
)
public class StateAlarmExpression extends AlarmExpression {
   @XmlElement(
      required = true
   )
   protected StateAlarmOperator operator;
   @XmlElement(
      required = true
   )
   protected String type;
   @XmlElement(
      required = true
   )
   protected String statePath;
   protected String yellow;
   protected String red;

   public StateAlarmOperator getOperator() {
      return this.operator;
   }

   public void setOperator(StateAlarmOperator var1) {
      this.operator = var1;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public String getStatePath() {
      return this.statePath;
   }

   public void setStatePath(String var1) {
      this.statePath = var1;
   }

   public String getYellow() {
      return this.yellow;
   }

   public void setYellow(String var1) {
      this.yellow = var1;
   }

   public String getRed() {
      return this.red;
   }

   public void setRed(String var1) {
      this.red = var1;
   }
}
