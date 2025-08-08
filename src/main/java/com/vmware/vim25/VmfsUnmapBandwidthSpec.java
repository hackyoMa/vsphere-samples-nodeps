package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmfsUnmapBandwidthSpec",
   propOrder = {"policy", "fixedValue", "dynamicMin", "dynamicMax"}
)
public class VmfsUnmapBandwidthSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String policy;
   protected long fixedValue;
   protected long dynamicMin;
   protected long dynamicMax;

   public String getPolicy() {
      return this.policy;
   }

   public void setPolicy(String var1) {
      this.policy = var1;
   }

   public long getFixedValue() {
      return this.fixedValue;
   }

   public void setFixedValue(long var1) {
      this.fixedValue = var1;
   }

   public long getDynamicMin() {
      return this.dynamicMin;
   }

   public void setDynamicMin(long var1) {
      this.dynamicMin = var1;
   }

   public long getDynamicMax() {
      return this.dynamicMax;
   }

   public void setDynamicMax(long var1) {
      this.dynamicMax = var1;
   }
}
