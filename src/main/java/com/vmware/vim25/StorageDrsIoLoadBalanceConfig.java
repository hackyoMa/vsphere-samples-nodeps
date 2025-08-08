package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "StorageDrsIoLoadBalanceConfig",
   propOrder = {"reservablePercentThreshold", "reservableIopsThreshold", "reservableThresholdMode", "ioLatencyThreshold", "ioLoadImbalanceThreshold"}
)
public class StorageDrsIoLoadBalanceConfig extends DynamicData {
   protected Integer reservablePercentThreshold;
   protected Integer reservableIopsThreshold;
   protected String reservableThresholdMode;
   protected Integer ioLatencyThreshold;
   protected Integer ioLoadImbalanceThreshold;

   public Integer getReservablePercentThreshold() {
      return this.reservablePercentThreshold;
   }

   public void setReservablePercentThreshold(Integer var1) {
      this.reservablePercentThreshold = var1;
   }

   public Integer getReservableIopsThreshold() {
      return this.reservableIopsThreshold;
   }

   public void setReservableIopsThreshold(Integer var1) {
      this.reservableIopsThreshold = var1;
   }

   public String getReservableThresholdMode() {
      return this.reservableThresholdMode;
   }

   public void setReservableThresholdMode(String var1) {
      this.reservableThresholdMode = var1;
   }

   public Integer getIoLatencyThreshold() {
      return this.ioLatencyThreshold;
   }

   public void setIoLatencyThreshold(Integer var1) {
      this.ioLatencyThreshold = var1;
   }

   public Integer getIoLoadImbalanceThreshold() {
      return this.ioLoadImbalanceThreshold;
   }

   public void setIoLoadImbalanceThreshold(Integer var1) {
      this.ioLoadImbalanceThreshold = var1;
   }
}
