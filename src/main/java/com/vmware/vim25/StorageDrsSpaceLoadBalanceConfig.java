package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "StorageDrsSpaceLoadBalanceConfig",
   propOrder = {"spaceThresholdMode", "spaceUtilizationThreshold", "freeSpaceThresholdGB", "minSpaceUtilizationDifference"}
)
public class StorageDrsSpaceLoadBalanceConfig extends DynamicData {
   protected String spaceThresholdMode;
   protected Integer spaceUtilizationThreshold;
   protected Integer freeSpaceThresholdGB;
   protected Integer minSpaceUtilizationDifference;

   public String getSpaceThresholdMode() {
      return this.spaceThresholdMode;
   }

   public void setSpaceThresholdMode(String var1) {
      this.spaceThresholdMode = var1;
   }

   public Integer getSpaceUtilizationThreshold() {
      return this.spaceUtilizationThreshold;
   }

   public void setSpaceUtilizationThreshold(Integer var1) {
      this.spaceUtilizationThreshold = var1;
   }

   public Integer getFreeSpaceThresholdGB() {
      return this.freeSpaceThresholdGB;
   }

   public void setFreeSpaceThresholdGB(Integer var1) {
      this.freeSpaceThresholdGB = var1;
   }

   public Integer getMinSpaceUtilizationDifference() {
      return this.minSpaceUtilizationDifference;
   }

   public void setMinSpaceUtilizationDifference(Integer var1) {
      this.minSpaceUtilizationDifference = var1;
   }
}
