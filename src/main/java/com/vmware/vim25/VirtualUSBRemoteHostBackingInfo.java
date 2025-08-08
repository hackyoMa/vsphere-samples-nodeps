package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualUSBRemoteHostBackingInfo",
   propOrder = {"hostname"}
)
public class VirtualUSBRemoteHostBackingInfo extends VirtualDeviceDeviceBackingInfo {
   @XmlElement(
      required = true
   )
   protected String hostname;

   public String getHostname() {
      return this.hostname;
   }

   public void setHostname(String var1) {
      this.hostname = var1;
   }
}
