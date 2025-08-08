package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "QueryPnicStatusRequestType",
   propOrder = {"_this", "pnicDevice"}
)
public class QueryPnicStatusRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String pnicDevice;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getPnicDevice() {
      return this.pnicDevice;
   }

   public void setPnicDevice(String var1) {
      this.pnicDevice = var1;
   }
}
