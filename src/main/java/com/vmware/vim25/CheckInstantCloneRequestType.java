package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CheckInstantCloneRequestType",
   propOrder = {"_this", "vm", "spec", "testType"}
)
public class CheckInstantCloneRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference vm;
   @XmlElement(
      required = true
   )
   protected VirtualMachineInstantCloneSpec spec;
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

   public VirtualMachineInstantCloneSpec getSpec() {
      return this.spec;
   }

   public void setSpec(VirtualMachineInstantCloneSpec var1) {
      this.spec = var1;
   }

   public List<String> getTestType() {
      if (this.testType == null) {
         this.testType = new ArrayList();
      }

      return this.testType;
   }
}
