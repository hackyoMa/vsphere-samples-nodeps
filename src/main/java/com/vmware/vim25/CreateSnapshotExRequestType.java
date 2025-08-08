package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CreateSnapshotExRequestType",
   propOrder = {"_this", "name", "description", "memory", "quiesceSpec"}
)
public class CreateSnapshotExRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String name;
   protected String description;
   protected boolean memory;
   protected VirtualMachineGuestQuiesceSpec quiesceSpec;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String var1) {
      this.description = var1;
   }

   public boolean isMemory() {
      return this.memory;
   }

   public void setMemory(boolean var1) {
      this.memory = var1;
   }

   public VirtualMachineGuestQuiesceSpec getQuiesceSpec() {
      return this.quiesceSpec;
   }

   public void setQuiesceSpec(VirtualMachineGuestQuiesceSpec var1) {
      this.quiesceSpec = var1;
   }
}
