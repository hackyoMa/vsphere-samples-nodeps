package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UpdateConsoleIpRouteConfigRequestType",
   propOrder = {"_this", "config"}
)
public class UpdateConsoleIpRouteConfigRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected HostIpRouteConfig config;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public HostIpRouteConfig getConfig() {
      return this.config;
   }

   public void setConfig(HostIpRouteConfig var1) {
      this.config = var1;
   }
}
