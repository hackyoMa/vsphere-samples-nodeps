package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ExitMaintenanceModeRequestType",
   propOrder = {"_this", "timeout"}
)
public class ExitMaintenanceModeRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected int timeout;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public int getTimeout() {
      return this.timeout;
   }

   public void setTimeout(int var1) {
      this.timeout = var1;
   }
}
