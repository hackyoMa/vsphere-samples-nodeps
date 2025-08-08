package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CloneVMRequestType",
   propOrder = {"_this", "folder", "name", "spec"}
)
public class CloneVMRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference folder;
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected VirtualMachineCloneSpec spec;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ManagedObjectReference getFolder() {
      return this.folder;
   }

   public void setFolder(ManagedObjectReference var1) {
      this.folder = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public VirtualMachineCloneSpec getSpec() {
      return this.spec;
   }

   public void setSpec(VirtualMachineCloneSpec var1) {
      this.spec = var1;
   }
}
