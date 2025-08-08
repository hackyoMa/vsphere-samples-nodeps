package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CreateVMRequestType",
   propOrder = {"_this", "config", "pool", "host"}
)
public class CreateVMRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected VirtualMachineConfigSpec config;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference pool;
   protected ManagedObjectReference host;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public VirtualMachineConfigSpec getConfig() {
      return this.config;
   }

   public void setConfig(VirtualMachineConfigSpec var1) {
      this.config = var1;
   }

   public ManagedObjectReference getPool() {
      return this.pool;
   }

   public void setPool(ManagedObjectReference var1) {
      this.pool = var1;
   }

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }
}
