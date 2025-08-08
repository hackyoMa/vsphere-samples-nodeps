package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualPCIPassthroughDeviceBackingInfo",
   propOrder = {"id", "deviceId", "systemId", "vendorId"}
)
public class VirtualPCIPassthroughDeviceBackingInfo extends VirtualDeviceDeviceBackingInfo {
   @XmlElement(
      required = true
   )
   protected String id;
   @XmlElement(
      required = true
   )
   protected String deviceId;
   @XmlElement(
      required = true
   )
   protected String systemId;
   protected short vendorId;

   public String getId() {
      return this.id;
   }

   public void setId(String var1) {
      this.id = var1;
   }

   public String getDeviceId() {
      return this.deviceId;
   }

   public void setDeviceId(String var1) {
      this.deviceId = var1;
   }

   public String getSystemId() {
      return this.systemId;
   }

   public void setSystemId(String var1) {
      this.systemId = var1;
   }

   public short getVendorId() {
      return this.vendorId;
   }

   public void setVendorId(short var1) {
      this.vendorId = var1;
   }
}
