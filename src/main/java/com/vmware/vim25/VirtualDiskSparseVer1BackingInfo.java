package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualDiskSparseVer1BackingInfo",
   propOrder = {"diskMode", "split", "writeThrough", "spaceUsedInKB", "contentId", "parent"}
)
public class VirtualDiskSparseVer1BackingInfo extends VirtualDeviceFileBackingInfo {
   @XmlElement(
      required = true
   )
   protected String diskMode;
   protected Boolean split;
   protected Boolean writeThrough;
   protected Long spaceUsedInKB;
   protected String contentId;
   protected VirtualDiskSparseVer1BackingInfo parent;

   public String getDiskMode() {
      return this.diskMode;
   }

   public void setDiskMode(String var1) {
      this.diskMode = var1;
   }

   public Boolean isSplit() {
      return this.split;
   }

   public void setSplit(Boolean var1) {
      this.split = var1;
   }

   public Boolean isWriteThrough() {
      return this.writeThrough;
   }

   public void setWriteThrough(Boolean var1) {
      this.writeThrough = var1;
   }

   public Long getSpaceUsedInKB() {
      return this.spaceUsedInKB;
   }

   public void setSpaceUsedInKB(Long var1) {
      this.spaceUsedInKB = var1;
   }

   public String getContentId() {
      return this.contentId;
   }

   public void setContentId(String var1) {
      this.contentId = var1;
   }

   public VirtualDiskSparseVer1BackingInfo getParent() {
      return this.parent;
   }

   public void setParent(VirtualDiskSparseVer1BackingInfo var1) {
      this.parent = var1;
   }
}
