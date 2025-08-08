package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "MigrateVMRequestType",
   propOrder = {"_this", "pool", "host", "priority", "state"}
)
public class MigrateVMRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected ManagedObjectReference pool;
   protected ManagedObjectReference host;
   @XmlElement(
      required = true
   )
   protected VirtualMachineMovePriority priority;
   protected VirtualMachinePowerState state;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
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

   public VirtualMachineMovePriority getPriority() {
      return this.priority;
   }

   public void setPriority(VirtualMachineMovePriority var1) {
      this.priority = var1;
   }

   public VirtualMachinePowerState getState() {
      return this.state;
   }

   public void setState(VirtualMachinePowerState var1) {
      this.state = var1;
   }
}
