package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UpdateSystemSwapConfigurationRequestType",
   propOrder = {"_this", "sysSwapConfig"}
)
public class UpdateSystemSwapConfigurationRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected HostSystemSwapConfiguration sysSwapConfig;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public HostSystemSwapConfiguration getSysSwapConfig() {
      return this.sysSwapConfig;
   }

   public void setSysSwapConfig(HostSystemSwapConfiguration var1) {
      this.sysSwapConfig = var1;
   }
}
