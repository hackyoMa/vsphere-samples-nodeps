package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UpgradeIoFilterRequestType",
   propOrder = {"_this", "filterId", "compRes", "vibUrl"}
)
public class UpgradeIoFilterRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String filterId;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference compRes;
   @XmlElement(
      required = true
   )
   protected String vibUrl;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getFilterId() {
      return this.filterId;
   }

   public void setFilterId(String var1) {
      this.filterId = var1;
   }

   public ManagedObjectReference getCompRes() {
      return this.compRes;
   }

   public void setCompRes(ManagedObjectReference var1) {
      this.compRes = var1;
   }

   public String getVibUrl() {
      return this.vibUrl;
   }

   public void setVibUrl(String var1) {
      this.vibUrl = var1;
   }
}
