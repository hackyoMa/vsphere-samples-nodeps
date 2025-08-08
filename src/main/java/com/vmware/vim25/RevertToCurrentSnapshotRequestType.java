package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RevertToCurrentSnapshotRequestType",
   propOrder = {"_this", "host", "suppressPowerOn"}
)
public class RevertToCurrentSnapshotRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected ManagedObjectReference host;
   protected Boolean suppressPowerOn;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public Boolean isSuppressPowerOn() {
      return this.suppressPowerOn;
   }

   public void setSuppressPowerOn(Boolean var1) {
      this.suppressPowerOn = var1;
   }
}
