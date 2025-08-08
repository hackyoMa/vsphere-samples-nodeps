package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostIpInconsistentEvent",
   propOrder = {"ipAddress", "ipAddress2"}
)
public class HostIpInconsistentEvent extends HostEvent {
   @XmlElement(
      required = true
   )
   protected String ipAddress;
   @XmlElement(
      required = true
   )
   protected String ipAddress2;

   public String getIpAddress() {
      return this.ipAddress;
   }

   public void setIpAddress(String var1) {
      this.ipAddress = var1;
   }

   public String getIpAddress2() {
      return this.ipAddress2;
   }

   public void setIpAddress2(String var1) {
      this.ipAddress2 = var1;
   }
}
