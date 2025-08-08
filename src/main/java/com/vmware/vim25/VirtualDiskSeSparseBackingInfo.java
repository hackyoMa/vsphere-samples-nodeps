package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualDiskSeSparseBackingInfo",
   propOrder = {"diskMode", "writeThrough", "uuid", "contentId", "changeId", "parent", "deltaDiskFormat", "digestEnabled", "grainSize", "keyId"}
)
public class VirtualDiskSeSparseBackingInfo extends VirtualDeviceFileBackingInfo {
   @XmlElement(
      required = true
   )
   protected String diskMode;
   protected Boolean writeThrough;
   protected String uuid;
   protected String contentId;
   protected String changeId;
   protected VirtualDiskSeSparseBackingInfo parent;
   protected String deltaDiskFormat;
   protected Boolean digestEnabled;
   protected Integer grainSize;
   protected CryptoKeyId keyId;

   public String getDiskMode() {
      return this.diskMode;
   }

   public void setDiskMode(String var1) {
      this.diskMode = var1;
   }

   public Boolean isWriteThrough() {
      return this.writeThrough;
   }

   public void setWriteThrough(Boolean var1) {
      this.writeThrough = var1;
   }

   public String getUuid() {
      return this.uuid;
   }

   public void setUuid(String var1) {
      this.uuid = var1;
   }

   public String getContentId() {
      return this.contentId;
   }

   public void setContentId(String var1) {
      this.contentId = var1;
   }

   public String getChangeId() {
      return this.changeId;
   }

   public void setChangeId(String var1) {
      this.changeId = var1;
   }

   public VirtualDiskSeSparseBackingInfo getParent() {
      return this.parent;
   }

   public void setParent(VirtualDiskSeSparseBackingInfo var1) {
      this.parent = var1;
   }

   public String getDeltaDiskFormat() {
      return this.deltaDiskFormat;
   }

   public void setDeltaDiskFormat(String var1) {
      this.deltaDiskFormat = var1;
   }

   public Boolean isDigestEnabled() {
      return this.digestEnabled;
   }

   public void setDigestEnabled(Boolean var1) {
      this.digestEnabled = var1;
   }

   public Integer getGrainSize() {
      return this.grainSize;
   }

   public void setGrainSize(Integer var1) {
      this.grainSize = var1;
   }

   public CryptoKeyId getKeyId() {
      return this.keyId;
   }

   public void setKeyId(CryptoKeyId var1) {
      this.keyId = var1;
   }
}
