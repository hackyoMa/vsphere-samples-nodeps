package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OvfUnsupportedDeviceBackingInfo",
   propOrder = {"elementName", "instanceId", "deviceName", "backingName"}
)
public class OvfUnsupportedDeviceBackingInfo extends OvfSystemFault {
   protected String elementName;
   protected String instanceId;
   @XmlElement(
      required = true
   )
   protected String deviceName;
   protected String backingName;

   public String getElementName() {
      return this.elementName;
   }

   public void setElementName(String var1) {
      this.elementName = var1;
   }

   public String getInstanceId() {
      return this.instanceId;
   }

   public void setInstanceId(String var1) {
      this.instanceId = var1;
   }

   public String getDeviceName() {
      return this.deviceName;
   }

   public void setDeviceName(String var1) {
      this.deviceName = var1;
   }

   public String getBackingName() {
      return this.backingName;
   }

   public void setBackingName(String var1) {
      this.backingName = var1;
   }
}
