package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ReconfigureComputeResourceRequestType",
   propOrder = {"_this", "spec", "modify"}
)
public class ReconfigureComputeResourceRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected ComputeResourceConfigSpec spec;
   protected boolean modify;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ComputeResourceConfigSpec getSpec() {
      return this.spec;
   }

   public void setSpec(ComputeResourceConfigSpec var1) {
      this.spec = var1;
   }

   public boolean isModify() {
      return this.modify;
   }

   public void setModify(boolean var1) {
      this.modify = var1;
   }
}
