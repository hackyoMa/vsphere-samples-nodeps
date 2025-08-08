package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "InstallIoFilterRequestType",
   propOrder = {"_this", "vibUrl", "compRes"}
)
public class InstallIoFilterRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String vibUrl;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference compRes;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getVibUrl() {
      return this.vibUrl;
   }

   public void setVibUrl(String var1) {
      this.vibUrl = var1;
   }

   public ManagedObjectReference getCompRes() {
      return this.compRes;
   }

   public void setCompRes(ManagedObjectReference var1) {
      this.compRes = var1;
   }
}
