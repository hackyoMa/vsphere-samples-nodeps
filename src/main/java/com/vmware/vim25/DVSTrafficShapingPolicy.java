package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DVSTrafficShapingPolicy",
   propOrder = {"enabled", "averageBandwidth", "peakBandwidth", "burstSize"}
)
public class DVSTrafficShapingPolicy extends InheritablePolicy {
   protected BoolPolicy enabled;
   protected LongPolicy averageBandwidth;
   protected LongPolicy peakBandwidth;
   protected LongPolicy burstSize;

   public BoolPolicy getEnabled() {
      return this.enabled;
   }

   public void setEnabled(BoolPolicy var1) {
      this.enabled = var1;
   }

   public LongPolicy getAverageBandwidth() {
      return this.averageBandwidth;
   }

   public void setAverageBandwidth(LongPolicy var1) {
      this.averageBandwidth = var1;
   }

   public LongPolicy getPeakBandwidth() {
      return this.peakBandwidth;
   }

   public void setPeakBandwidth(LongPolicy var1) {
      this.peakBandwidth = var1;
   }

   public LongPolicy getBurstSize() {
      return this.burstSize;
   }

   public void setBurstSize(LongPolicy var1) {
      this.burstSize = var1;
   }
}
