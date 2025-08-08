package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DistributedVirtualSwitchManagerHostContainer",
   propOrder = {"container", "recursive"}
)
public class DistributedVirtualSwitchManagerHostContainer extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference container;
   protected boolean recursive;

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
}
