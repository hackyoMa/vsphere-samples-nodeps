package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UpdatePhysicalNicLinkSpeedRequestType",
   propOrder = {"_this", "device", "linkSpeed"}
)
public class UpdatePhysicalNicLinkSpeedRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String device;
   protected PhysicalNicLinkInfo linkSpeed;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getDevice() {
      return this.device;
   }

   public void setDevice(String var1) {
      this.device = var1;
   }

   public PhysicalNicLinkInfo getLinkSpeed() {
      return this.linkSpeed;
   }

   public void setLinkSpeed(PhysicalNicLinkInfo var1) {
      this.linkSpeed = var1;
   }
}
