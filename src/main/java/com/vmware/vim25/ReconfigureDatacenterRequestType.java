package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ReconfigureDatacenterRequestType",
   propOrder = {"_this", "spec", "modify"}
)
public class ReconfigureDatacenterRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected DatacenterConfigSpec spec;
   protected boolean modify;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public DatacenterConfigSpec getSpec() {
      return this.spec;
   }

   public void setSpec(DatacenterConfigSpec var1) {
      this.spec = var1;
   }

   public boolean isModify() {
      return this.modify;
   }

   public void setModify(boolean var1) {
      this.modify = var1;
   }
}
