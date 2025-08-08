package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OvfUnsupportedType",
   propOrder = {"name", "instanceId", "deviceType"}
)
public class OvfUnsupportedType extends OvfUnsupportedPackage {
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected String instanceId;
   protected int deviceType;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getInstanceId() {
      return this.instanceId;
   }

   public void setInstanceId(String var1) {
      this.instanceId = var1;
   }

   public int getDeviceType() {
      return this.deviceType;
   }

   public void setDeviceType(int var1) {
      this.deviceType = var1;
   }
}
