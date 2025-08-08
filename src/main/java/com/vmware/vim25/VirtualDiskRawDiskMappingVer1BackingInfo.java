package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualDiskRawDiskMappingVer1BackingInfo",
   propOrder = {"lunUuid", "deviceName", "compatibilityMode", "diskMode", "uuid", "contentId", "changeId", "parent", "deltaDiskFormat", "deltaGrainSize", "sharing"}
)
public class VirtualDiskRawDiskMappingVer1BackingInfo extends VirtualDeviceFileBackingInfo {
   protected String lunUuid;
   protected String deviceName;
   protected String compatibilityMode;
   protected String diskMode;
   protected String uuid;
   protected String contentId;
   protected String changeId;
   protected VirtualDiskRawDiskMappingVer1BackingInfo parent;
   protected String deltaDiskFormat;
   protected Integer deltaGrainSize;
   protected String sharing;

   public String getLunUuid() {
      return this.lunUuid;
   }

   public void setLunUuid(String var1) {
      this.lunUuid = var1;
   }

   public String getDeviceName() {
      return this.deviceName;
   }

   public void setDeviceName(String var1) {
      this.deviceName = var1;
   }

   public String getCompatibilityMode() {
      return this.compatibilityMode;
   }

   public void setCompatibilityMode(String var1) {
      this.compatibilityMode = var1;
   }

   public String getDiskMode() {
      return this.diskMode;
   }

   public void setDiskMode(String var1) {
      this.diskMode = var1;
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

   public VirtualDiskRawDiskMappingVer1BackingInfo getParent() {
      return this.parent;
   }

   public void setParent(VirtualDiskRawDiskMappingVer1BackingInfo var1) {
      this.parent = var1;
   }

   public String getDeltaDiskFormat() {
      return this.deltaDiskFormat;
   }

   public void setDeltaDiskFormat(String var1) {
      this.deltaDiskFormat = var1;
   }

   public Integer getDeltaGrainSize() {
      return this.deltaGrainSize;
   }

   public void setDeltaGrainSize(Integer var1) {
      this.deltaGrainSize = var1;
   }

   public String getSharing() {
      return this.sharing;
   }

   public void setSharing(String var1) {
      this.sharing = var1;
   }
}
