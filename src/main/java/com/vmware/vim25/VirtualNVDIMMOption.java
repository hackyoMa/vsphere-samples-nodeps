package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualNVDIMMOption",
   propOrder = {"capacityInMB", "growable", "hotGrowable", "granularityInMB"}
)
public class VirtualNVDIMMOption extends VirtualDeviceOption {
   @XmlElement(
      required = true
   )
   protected LongOption capacityInMB;
   protected boolean growable;
   protected boolean hotGrowable;
   protected long granularityInMB;

   public LongOption getCapacityInMB() {
      return this.capacityInMB;
   }

   public void setCapacityInMB(LongOption var1) {
      this.capacityInMB = var1;
   }

   public boolean isGrowable() {
      return this.growable;
   }

   public void setGrowable(boolean var1) {
      this.growable = var1;
   }

   public boolean isHotGrowable() {
      return this.hotGrowable;
   }

   public void setHotGrowable(boolean var1) {
      this.hotGrowable = var1;
   }

   public long getGranularityInMB() {
      return this.granularityInMB;
   }

   public void setGranularityInMB(long var1) {
      this.granularityInMB = var1;
   }
}
