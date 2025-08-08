package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CloneVAppRequestType",
   propOrder = {"_this", "name", "target", "spec"}
)
public class CloneVAppRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference target;
   @XmlElement(
      required = true
   )
   protected VAppCloneSpec spec;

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

   public ManagedObjectReference getTarget() {
      return this.target;
   }

   public void setTarget(ManagedObjectReference var1) {
      this.target = var1;
   }

   public VAppCloneSpec getSpec() {
      return this.spec;
   }

   public void setSpec(VAppCloneSpec var1) {
      this.spec = var1;
   }
}
