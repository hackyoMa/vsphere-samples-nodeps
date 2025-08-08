package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ComputeResourceEventArgument",
   propOrder = {"computeResource"}
)
public class ComputeResourceEventArgument extends EntityEventArgument {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference computeResource;

   public ManagedObjectReference getComputeResource() {
      return this.computeResource;
   }

   public void setComputeResource(ManagedObjectReference var1) {
      this.computeResource = var1;
   }
}
