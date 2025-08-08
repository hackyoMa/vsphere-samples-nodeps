package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UpdateNetworkConfigRequestType",
   propOrder = {"_this", "config", "changeMode"}
)
public class UpdateNetworkConfigRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected HostNetworkConfig config;
   @XmlElement(
      required = true
   )
   protected String changeMode;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public HostNetworkConfig getConfig() {
      return this.config;
   }

   public void setConfig(HostNetworkConfig var1) {
      this.config = var1;
   }

   public String getChangeMode() {
      return this.changeMode;
   }

   public void setChangeMode(String var1) {
      this.changeMode = var1;
   }
}
