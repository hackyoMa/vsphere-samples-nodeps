package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HttpNfcLeaseProgressRequestType",
   propOrder = {"_this", "percent"}
)
public class HttpNfcLeaseProgressRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected int percent;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public int getPercent() {
      return this.percent;
   }

   public void setPercent(int var1) {
      this.percent = var1;
   }
}
