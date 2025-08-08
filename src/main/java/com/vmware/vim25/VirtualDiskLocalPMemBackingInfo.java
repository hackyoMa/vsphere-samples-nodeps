package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualDiskLocalPMemBackingInfo",
   propOrder = {"diskMode", "uuid", "volumeUUID", "contentId"}
)
public class VirtualDiskLocalPMemBackingInfo extends VirtualDeviceFileBackingInfo {
   @XmlElement(
      required = true
   )
   protected String diskMode;
   protected String uuid;
   protected String volumeUUID;
   protected String contentId;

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

   public String getVolumeUUID() {
      return this.volumeUUID;
   }

   public void setVolumeUUID(String var1) {
      this.volumeUUID = var1;
   }

   public String getContentId() {
      return this.contentId;
   }

   public void setContentId(String var1) {
      this.contentId = var1;
   }
}
