package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostNicFailureCriteria",
   propOrder = {"checkSpeed", "speed", "checkDuplex", "fullDuplex", "checkErrorPercent", "percentage", "checkBeacon"}
)
public class HostNicFailureCriteria extends DynamicData {
   protected String checkSpeed;
   protected Integer speed;
   protected Boolean checkDuplex;
   protected Boolean fullDuplex;
   protected Boolean checkErrorPercent;
   protected Integer percentage;
   protected Boolean checkBeacon;

   public String getCheckSpeed() {
      return this.checkSpeed;
   }

   public void setCheckSpeed(String var1) {
      this.checkSpeed = var1;
   }

   public Integer getSpeed() {
      return this.speed;
   }

   public void setSpeed(Integer var1) {
      this.speed = var1;
   }

   public Boolean isCheckDuplex() {
      return this.checkDuplex;
   }

   public void setCheckDuplex(Boolean var1) {
      this.checkDuplex = var1;
   }

   public Boolean isFullDuplex() {
      return this.fullDuplex;
   }

   public void setFullDuplex(Boolean var1) {
      this.fullDuplex = var1;
   }

   public Boolean isCheckErrorPercent() {
      return this.checkErrorPercent;
   }

   public void setCheckErrorPercent(Boolean var1) {
      this.checkErrorPercent = var1;
   }

   public Integer getPercentage() {
      return this.percentage;
   }

   public void setPercentage(Integer var1) {
      this.percentage = var1;
   }

   public Boolean isCheckBeacon() {
      return this.checkBeacon;
   }

   public void setCheckBeacon(Boolean var1) {
      this.checkBeacon = var1;
   }
}
