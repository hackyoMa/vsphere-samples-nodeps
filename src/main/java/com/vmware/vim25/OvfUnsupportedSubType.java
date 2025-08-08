package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OvfUnsupportedSubType",
   propOrder = {"elementName", "instanceId", "deviceType", "deviceSubType"}
)
public class OvfUnsupportedSubType extends OvfUnsupportedPackage {
   @XmlElement(
      required = true
   )
   protected String elementName;
   @XmlElement(
      required = true
   )
   protected String instanceId;
   protected int deviceType;
   @XmlElement(
      required = true
   )
   protected String deviceSubType;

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

   public int getDeviceType() {
      return this.deviceType;
   }

   public void setDeviceType(int var1) {
      this.deviceType = var1;
   }

   public String getDeviceSubType() {
      return this.deviceSubType;
   }

   public void setDeviceSubType(String var1) {
      this.deviceSubType = var1;
   }
}
