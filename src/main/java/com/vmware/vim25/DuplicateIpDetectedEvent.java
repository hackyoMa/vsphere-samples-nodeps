package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DuplicateIpDetectedEvent",
   propOrder = {"duplicateIP", "macAddress"}
)
public class DuplicateIpDetectedEvent extends HostEvent {
   @XmlElement(
      required = true
   )
   protected String duplicateIP;
   @XmlElement(
      required = true
   )
   protected String macAddress;

   public String getDuplicateIP() {
      return this.duplicateIP;
   }

   public void setDuplicateIP(String var1) {
      this.duplicateIP = var1;
   }

   public String getMacAddress() {
      return this.macAddress;
   }

   public void setMacAddress(String var1) {
      this.macAddress = var1;
   }
}
