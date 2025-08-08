package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualDiskSparseVer2BackingOption",
   propOrder = {"diskMode", "split", "writeThrough", "growable", "hotGrowable", "uuid"}
)
public class VirtualDiskSparseVer2BackingOption extends VirtualDeviceFileBackingOption {
   @XmlElement(
      required = true
   )
   protected ChoiceOption diskMode;
   @XmlElement(
      required = true
   )
   protected BoolOption split;
   @XmlElement(
      required = true
   )
   protected BoolOption writeThrough;
   protected boolean growable;
   protected boolean hotGrowable;
   protected boolean uuid;

   public ChoiceOption getDiskMode() {
      return this.diskMode;
   }

   public void setDiskMode(ChoiceOption var1) {
      this.diskMode = var1;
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

   public boolean isHotGrowable() {
      return this.hotGrowable;
   }

   public void setHotGrowable(boolean var1) {
      this.hotGrowable = var1;
   }

   public boolean isUuid() {
      return this.uuid;
   }

   public void setUuid(boolean var1) {
      this.uuid = var1;
   }
}
