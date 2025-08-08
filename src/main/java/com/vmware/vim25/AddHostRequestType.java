package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AddHostRequestType",
   propOrder = {"_this", "spec", "asConnected", "resourcePool", "license"}
)
public class AddHostRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected HostConnectSpec spec;
   protected boolean asConnected;
   protected ManagedObjectReference resourcePool;
   protected String license;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public HostConnectSpec getSpec() {
      return this.spec;
   }

   public void setSpec(HostConnectSpec var1) {
      this.spec = var1;
   }

   public boolean isAsConnected() {
      return this.asConnected;
   }

   public void setAsConnected(boolean var1) {
      this.asConnected = var1;
   }

   public ManagedObjectReference getResourcePool() {
      return this.resourcePool;
   }

   public void setResourcePool(ManagedObjectReference var1) {
      this.resourcePool = var1;
   }

   public String getLicense() {
      return this.license;
   }

   public void setLicense(String var1) {
      this.license = var1;
   }
}
