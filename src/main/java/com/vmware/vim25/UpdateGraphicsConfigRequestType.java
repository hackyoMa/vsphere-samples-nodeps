package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UpdateGraphicsConfigRequestType",
   propOrder = {"_this", "config"}
)
public class UpdateGraphicsConfigRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected HostGraphicsConfig config;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public HostGraphicsConfig getConfig() {
      return this.config;
   }

   public void setConfig(HostGraphicsConfig var1) {
      this.config = var1;
   }
}
