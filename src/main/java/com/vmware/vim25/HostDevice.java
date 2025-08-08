package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostDevice",
   propOrder = {"deviceName", "deviceType"}
)
@XmlSeeAlso({ScsiLun.class})
public class HostDevice extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String deviceName;
   @XmlElement(
      required = true
   )
   protected String deviceType;

   public String getDeviceName() {
      return this.deviceName;
   }

   public void setDeviceName(String var1) {
      this.deviceName = var1;
   }

   public String getDeviceType() {
      return this.deviceType;
   }

   public void setDeviceType(String var1) {
      this.deviceType = var1;
   }
}
