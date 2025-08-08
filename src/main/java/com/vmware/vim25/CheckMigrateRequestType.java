package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CheckMigrateRequestType",
   propOrder = {"_this", "vm", "host", "pool", "state", "testType"}
)
public class CheckMigrateRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference vm;
   protected ManagedObjectReference host;
   protected ManagedObjectReference pool;
   protected VirtualMachinePowerState state;
   protected List<String> testType;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ManagedObjectReference getVm() {
      return this.vm;
   }

   public void setVm(ManagedObjectReference var1) {
      this.vm = var1;
   }

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public ManagedObjectReference getPool() {
      return this.pool;
   }

   public void setPool(ManagedObjectReference var1) {
      this.pool = var1;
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
}
