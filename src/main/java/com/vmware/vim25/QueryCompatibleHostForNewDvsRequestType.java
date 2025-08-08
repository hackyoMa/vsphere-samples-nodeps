package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "QueryCompatibleHostForNewDvsRequestType",
   propOrder = {"_this", "container", "recursive", "switchProductSpec"}
)
public class QueryCompatibleHostForNewDvsRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference container;
   protected boolean recursive;
   protected DistributedVirtualSwitchProductSpec switchProductSpec;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ManagedObjectReference getContainer() {
      return this.container;
   }

   public void setContainer(ManagedObjectReference var1) {
      this.container = var1;
   }

   public boolean isRecursive() {
      return this.recursive;
   }

   public void setRecursive(boolean var1) {
      this.recursive = var1;
   }

   public DistributedVirtualSwitchProductSpec getSwitchProductSpec() {
      return this.switchProductSpec;
   }

   public void setSwitchProductSpec(DistributedVirtualSwitchProductSpec var1) {
      this.switchProductSpec = var1;
   }
}
