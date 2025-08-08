package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualDiskSparseVer1BackingOption",
   propOrder = {"diskModes", "split", "writeThrough", "growable"}
)
public class VirtualDiskSparseVer1BackingOption extends VirtualDeviceFileBackingOption {
   @XmlElement(
      required = true
   )
   protected ChoiceOption diskModes;
   @XmlElement(
      required = true
   )
   protected BoolOption split;
   @XmlElement(
      required = true
   )
   protected BoolOption writeThrough;
   protected boolean growable;

   public ChoiceOption getDiskModes() {
      return this.diskModes;
   }

   public void setDiskModes(ChoiceOption var1) {
      this.diskModes = var1;
   }

   public BoolOption getSplit() {
      return this.split;
   }

   public void setSplit(BoolOption var1) {
      this.split = var1;
   }

   public BoolOption getWriteThrough() {
      return this.writeThrough;
   }

   public void setWriteThrough(BoolOption var1) {
      this.writeThrough = var1;
   }

   public boolean isGrowable() {
      return this.growable;
   }

   public void setGrowable(boolean var1) {
      this.growable = var1;
   }
}
