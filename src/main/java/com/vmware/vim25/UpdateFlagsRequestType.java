package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UpdateFlagsRequestType",
   propOrder = {"_this", "flagInfo"}
)
public class UpdateFlagsRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected HostFlagInfo flagInfo;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public HostFlagInfo getFlagInfo() {
      return this.flagInfo;
   }

   public void setFlagInfo(HostFlagInfo var1) {
      this.flagInfo = var1;
   }
}
