package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ReconfigureDVPortgroupRequestType",
   propOrder = {"_this", "spec"}
)
public class ReconfigureDVPortgroupRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected DVPortgroupConfigSpec spec;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public DVPortgroupConfigSpec getSpec() {
      return this.spec;
   }

   public void setSpec(DVPortgroupConfigSpec var1) {
      this.spec = var1;
   }
}
