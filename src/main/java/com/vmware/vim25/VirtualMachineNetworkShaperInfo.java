package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineNetworkShaperInfo",
   propOrder = {"enabled", "peakBps", "averageBps", "burstSize"}
)
public class VirtualMachineNetworkShaperInfo extends DynamicData {
   protected Boolean enabled;
   protected Long peakBps;
   protected Long averageBps;
   protected Long burstSize;

   public Boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(Boolean var1) {
      this.enabled = var1;
   }

   public Long getPeakBps() {
      return this.peakBps;
   }

   public void setPeakBps(Long var1) {
      this.peakBps = var1;
   }

   public Long getAverageBps() {
      return this.averageBps;
   }

   public void setAverageBps(Long var1) {
      this.averageBps = var1;
   }

   public Long getBurstSize() {
      return this.burstSize;
   }

   public void setBurstSize(Long var1) {
      this.burstSize = var1;
   }
}
