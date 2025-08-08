package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostLocalFileSystemVolumeSpec",
   propOrder = {"device", "localPath"}
)
public class HostLocalFileSystemVolumeSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String device;
   @XmlElement(
      required = true
   )
   protected String localPath;

   public String getDevice() {
      return this.device;
   }

   public void setDevice(String var1) {
      this.device = var1;
   }

   public String getLocalPath() {
      return this.localPath;
   }

   public void setLocalPath(String var1) {
      this.localPath = var1;
   }
}
