package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ReconfigureClusterRequestType",
   propOrder = {"_this", "spec", "modify"}
)
public class ReconfigureClusterRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected ClusterConfigSpec spec;
   protected boolean modify;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ClusterConfigSpec getSpec() {
      return this.spec;
   }

   public void setSpec(ClusterConfigSpec var1) {
      this.spec = var1;
   }

   public boolean isModify() {
      return this.modify;
   }

   public void setModify(boolean var1) {
      this.modify = var1;
   }
}
