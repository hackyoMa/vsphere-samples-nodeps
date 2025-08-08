package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostIpChangedEvent",
   propOrder = {"oldIP", "newIP"}
)
public class HostIpChangedEvent extends HostEvent {
   @XmlElement(
      required = true
   )
   protected String oldIP;
   @XmlElement(
      required = true
   )
   protected String newIP;

   public String getOldIP() {
      return this.oldIP;
   }

   public void setOldIP(String var1) {
      this.oldIP = var1;
   }

   public String getNewIP() {
      return this.newIP;
   }

   public void setNewIP(String var1) {
      this.newIP = var1;
   }
}
