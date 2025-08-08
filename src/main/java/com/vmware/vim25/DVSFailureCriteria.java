package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DVSFailureCriteria",
   propOrder = {"checkSpeed", "speed", "checkDuplex", "fullDuplex", "checkErrorPercent", "percentage", "checkBeacon"}
)
public class DVSFailureCriteria extends InheritablePolicy {
   protected StringPolicy checkSpeed;
   protected IntPolicy speed;
   protected BoolPolicy checkDuplex;
   protected BoolPolicy fullDuplex;
   protected BoolPolicy checkErrorPercent;
   protected IntPolicy percentage;
   protected BoolPolicy checkBeacon;

   public StringPolicy getCheckSpeed() {
      return this.checkSpeed;
   }

   public void setCheckSpeed(StringPolicy var1) {
      this.checkSpeed = var1;
   }

   public IntPolicy getSpeed() {
      return this.speed;
   }

   public void setSpeed(IntPolicy var1) {
      this.speed = var1;
   }

   public BoolPolicy getCheckDuplex() {
      return this.checkDuplex;
   }

   public void setCheckDuplex(BoolPolicy var1) {
      this.checkDuplex = var1;
   }

   public BoolPolicy getFullDuplex() {
      return this.fullDuplex;
   }

   public void setFullDuplex(BoolPolicy var1) {
      this.fullDuplex = var1;
   }

   public BoolPolicy getCheckErrorPercent() {
      return this.checkErrorPercent;
   }

   public void setCheckErrorPercent(BoolPolicy var1) {
      this.checkErrorPercent = var1;
   }

   public IntPolicy getPercentage() {
      return this.percentage;
   }

   public void setPercentage(IntPolicy var1) {
      this.percentage = var1;
   }

   public BoolPolicy getCheckBeacon() {
      return this.checkBeacon;
   }

   public void setCheckBeacon(BoolPolicy var1) {
      this.checkBeacon = var1;
   }
}
