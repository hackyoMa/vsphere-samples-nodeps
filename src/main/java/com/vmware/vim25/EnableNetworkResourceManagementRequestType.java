package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "EnableNetworkResourceManagementRequestType",
   propOrder = {"_this", "enable"}
)
public class EnableNetworkResourceManagementRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected boolean enable;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public boolean isEnable() {
      return this.enable;
   }

   public void setEnable(boolean var1) {
      this.enable = var1;
   }
}
