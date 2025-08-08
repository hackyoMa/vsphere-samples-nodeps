package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UpdateInternetScsiAliasRequestType",
   propOrder = {"_this", "iScsiHbaDevice", "iScsiAlias"}
)
public class UpdateInternetScsiAliasRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String iScsiHbaDevice;
   @XmlElement(
      required = true
   )
   protected String iScsiAlias;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getIScsiHbaDevice() {
      return this.iScsiHbaDevice;
   }

   public void setIScsiHbaDevice(String var1) {
      this.iScsiHbaDevice = var1;
   }

   public String getIScsiAlias() {
      return this.iScsiAlias;
   }

   public void setIScsiAlias(String var1) {
      this.iScsiAlias = var1;
   }
}
