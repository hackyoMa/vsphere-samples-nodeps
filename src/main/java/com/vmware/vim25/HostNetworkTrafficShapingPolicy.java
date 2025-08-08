package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostNetworkTrafficShapingPolicy",
   propOrder = {"enabled", "averageBandwidth", "peakBandwidth", "burstSize"}
)
public class HostNetworkTrafficShapingPolicy extends DynamicData {
   protected Boolean enabled;
   protected Long averageBandwidth;
   protected Long peakBandwidth;
   protected Long burstSize;

   public Boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(Boolean var1) {
      this.enabled = var1;
   }

   public Long getAverageBandwidth() {
      return this.averageBandwidth;
   }

   public void setAverageBandwidth(Long var1) {
      this.averageBandwidth = var1;
   }

   public Long getPeakBandwidth() {
      return this.peakBandwidth;
   }

   public void setPeakBandwidth(Long var1) {
      this.peakBandwidth = var1;
   }

   public Long getBurstSize() {
      return this.burstSize;
   }

   public void setBurstSize(Long var1) {
      this.burstSize = var1;
   }
}
