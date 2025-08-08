package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ValidateMigrationRequestType",
   propOrder = {"_this", "vm", "state", "testType", "pool", "host"}
)
public class ValidateMigrationRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected List<ManagedObjectReference> vm;
   protected VirtualMachinePowerState state;
   protected List<String> testType;
   protected ManagedObjectReference pool;
   protected ManagedObjectReference host;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public List<ManagedObjectReference> getVm() {
      if (this.vm == null) {
         this.vm = new ArrayList();
      }

      return this.vm;
   }

   public VirtualMachinePowerState getState() {
      return this.state;
   }

   public void setState(VirtualMachinePowerState var1) {
      this.state = var1;
   }

   public List<String> getTestType() {
      if (this.testType == null) {
         this.testType = new ArrayList();
      }

      return this.testType;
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
