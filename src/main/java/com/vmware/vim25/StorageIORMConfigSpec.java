package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "StorageIORMConfigSpec",
   propOrder = {"enabled", "congestionThresholdMode", "congestionThreshold", "percentOfPeakThroughput", "statsCollectionEnabled", "reservationEnabled", "statsAggregationDisabled", "reservableIopsThreshold"}
)
public class StorageIORMConfigSpec extends DynamicData {
   protected Boolean enabled;
   protected String congestionThresholdMode;
   protected Integer congestionThreshold;
   protected Integer percentOfPeakThroughput;
   protected Boolean statsCollectionEnabled;
   protected Boolean reservationEnabled;
   protected Boolean statsAggregationDisabled;
   protected Integer reservableIopsThreshold;

   public Boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(Boolean var1) {
      this.enabled = var1;
   }

   public String getCongestionThresholdMode() {
      return this.congestionThresholdMode;
   }

   public void setCongestionThresholdMode(String var1) {
      this.congestionThresholdMode = var1;
   }

   public Integer getCongestionThreshold() {
      return this.congestionThreshold;
   }

   public void setCongestionThreshold(Integer var1) {
      this.congestionThreshold = var1;
   }

   public Integer getPercentOfPeakThroughput() {
      return this.percentOfPeakThroughput;
   }

   public void setPercentOfPeakThroughput(Integer var1) {
      this.percentOfPeakThroughput = var1;
   }

   public Boolean isStatsCollectionEnabled() {
      return this.statsCollectionEnabled;
   }

   public void setStatsCollectionEnabled(Boolean var1) {
      this.statsCollectionEnabled = var1;
   }

   public Boolean isReservationEnabled() {
      return this.reservationEnabled;
   }

   public void setReservationEnabled(Boolean var1) {
      this.reservationEnabled = var1;
   }

   public Boolean isStatsAggregationDisabled() {
      return this.statsAggregationDisabled;
   }

   public void setStatsAggregationDisabled(Boolean var1) {
      this.statsAggregationDisabled = var1;
   }

   public Integer getReservableIopsThreshold() {
      return this.reservableIopsThreshold;
   }

   public void setReservableIopsThreshold(Integer var1) {
      this.reservableIopsThreshold = var1;
   }
}
