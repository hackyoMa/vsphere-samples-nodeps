package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmfsConfigOption",
   propOrder = {"blockSizeOption", "unmapGranularityOption", "unmapBandwidthFixedValue", "unmapBandwidthDynamicMin", "unmapBandwidthDynamicMax", "unmapBandwidthIncrement"}
)
public class VmfsConfigOption extends DynamicData {
   protected int blockSizeOption;
   @XmlElement(
      type = Integer.class
   )
   protected List<Integer> unmapGranularityOption;
   protected LongOption unmapBandwidthFixedValue;
   protected LongOption unmapBandwidthDynamicMin;
   protected LongOption unmapBandwidthDynamicMax;
   protected Long unmapBandwidthIncrement;

   public int getBlockSizeOption() {
      return this.blockSizeOption;
   }

   public void setBlockSizeOption(int var1) {
      this.blockSizeOption = var1;
   }

   public List<Integer> getUnmapGranularityOption() {
      if (this.unmapGranularityOption == null) {
         this.unmapGranularityOption = new ArrayList();
      }

      return this.unmapGranularityOption;
   }

   public LongOption getUnmapBandwidthFixedValue() {
      return this.unmapBandwidthFixedValue;
   }

   public void setUnmapBandwidthFixedValue(LongOption var1) {
      this.unmapBandwidthFixedValue = var1;
   }

   public LongOption getUnmapBandwidthDynamicMin() {
      return this.unmapBandwidthDynamicMin;
   }

   public void setUnmapBandwidthDynamicMin(LongOption var1) {
      this.unmapBandwidthDynamicMin = var1;
   }

   public LongOption getUnmapBandwidthDynamicMax() {
      return this.unmapBandwidthDynamicMax;
   }

   public void setUnmapBandwidthDynamicMax(LongOption var1) {
      this.unmapBandwidthDynamicMax = var1;
   }

   public Long getUnmapBandwidthIncrement() {
      return this.unmapBandwidthIncrement;
   }

   public void setUnmapBandwidthIncrement(Long var1) {
      this.unmapBandwidthIncrement = var1;
   }
}
