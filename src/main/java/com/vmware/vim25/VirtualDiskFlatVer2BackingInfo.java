package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualDiskFlatVer2BackingInfo",
   propOrder = {"diskMode", "split", "writeThrough", "thinProvisioned", "eagerlyScrub", "uuid", "contentId", "changeId", "parent", "deltaDiskFormat", "digestEnabled", "deltaGrainSize", "deltaDiskFormatVariant", "sharing", "keyId"}
)
public class VirtualDiskFlatVer2BackingInfo extends VirtualDeviceFileBackingInfo {
   @XmlElement(
      required = true
   )
   protected String diskMode;
   protected Boolean split;
   protected Boolean writeThrough;
   protected Boolean thinProvisioned;
   protected Boolean eagerlyScrub;
   protected String uuid;
   protected String contentId;
   protected String changeId;
   protected VirtualDiskFlatVer2BackingInfo parent;
   protected String deltaDiskFormat;
   protected Boolean digestEnabled;
   protected Integer deltaGrainSize;
   protected String deltaDiskFormatVariant;
   protected String sharing;
   protected CryptoKeyId keyId;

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

   public Boolean isThinProvisioned() {
      return this.thinProvisioned;
   }

   public void setThinProvisioned(Boolean var1) {
      this.thinProvisioned = var1;
   }

   public Boolean isEagerlyScrub() {
      return this.eagerlyScrub;
   }

   public void setEagerlyScrub(Boolean var1) {
      this.eagerlyScrub = var1;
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

   public VirtualDiskFlatVer2BackingInfo getParent() {
      return this.parent;
   }

   public void setParent(VirtualDiskFlatVer2BackingInfo var1) {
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

   public Integer getDeltaGrainSize() {
      return this.deltaGrainSize;
   }

   public void setDeltaGrainSize(Integer var1) {
      this.deltaGrainSize = var1;
   }

   public String getDeltaDiskFormatVariant() {
      return this.deltaDiskFormatVariant;
   }

   public void setDeltaDiskFormatVariant(String var1) {
      this.deltaDiskFormatVariant = var1;
   }

   public String getSharing() {
      return this.sharing;
   }

   public void setSharing(String var1) {
      this.sharing = var1;
   }

   public CryptoKeyId getKeyId() {
      return this.keyId;
   }

   public void setKeyId(CryptoKeyId var1) {
      this.keyId = var1;
   }
}
