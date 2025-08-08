package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PerformanceManagerCounterLevelMapping",
   propOrder = {"counterId", "aggregateLevel", "perDeviceLevel"}
)
public class PerformanceManagerCounterLevelMapping extends DynamicData {
   protected int counterId;
   protected Integer aggregateLevel;
   protected Integer perDeviceLevel;

   public int getCounterId() {
      return this.counterId;
   }

   public void setCounterId(int var1) {
      this.counterId = var1;
   }

   public Integer getAggregateLevel() {
      return this.aggregateLevel;
   }

   public void setAggregateLevel(Integer var1) {
      this.aggregateLevel = var1;
   }

   public Integer getPerDeviceLevel() {
      return this.perDeviceLevel;
   }

   public void setPerDeviceLevel(Integer var1) {
      this.perDeviceLevel = var1;
   }
}
