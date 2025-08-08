package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostNatServicePortForwardSpec",
   propOrder = {"type", "name", "hostPort", "guestPort", "guestIpAddress"}
)
public class HostNatServicePortForwardSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String type;
   @XmlElement(
      required = true
   )
   protected String name;
   protected int hostPort;
   protected int guestPort;
   @XmlElement(
      required = true
   )
   protected String guestIpAddress;

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public int getHostPort() {
      return this.hostPort;
   }

   public void setHostPort(int var1) {
      this.hostPort = var1;
   }

   public int getGuestPort() {
      return this.guestPort;
   }

   public void setGuestPort(int var1) {
      this.guestPort = var1;
   }

   public String getGuestIpAddress() {
      return this.guestIpAddress;
   }

   public void setGuestIpAddress(String var1) {
      this.guestIpAddress = var1;
   }
}
