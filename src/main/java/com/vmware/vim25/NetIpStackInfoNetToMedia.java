package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NetIpStackInfoNetToMedia",
   propOrder = {"ipAddress", "physicalAddress", "device", "type"}
)
public class NetIpStackInfoNetToMedia extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String ipAddress;
   @XmlElement(
      required = true
   )
   protected String physicalAddress;
   @XmlElement(
      required = true
   )
   protected String device;
   @XmlElement(
      required = true
   )
   protected String type;

   public String getIpAddress() {
      return this.ipAddress;
   }

   public void setIpAddress(String var1) {
      this.ipAddress = var1;
   }

   public String getPhysicalAddress() {
      return this.physicalAddress;
   }

   public void setPhysicalAddress(String var1) {
      this.physicalAddress = var1;
   }

   public String getDevice() {
      return this.device;
   }

   public void setDevice(String var1) {
      this.device = var1;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }
}
