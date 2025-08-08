package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ResourcePoolEventArgument",
   propOrder = {"resourcePool"}
)
public class ResourcePoolEventArgument extends EntityEventArgument {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference resourcePool;

   public ManagedObjectReference getResourcePool() {
      return this.resourcePool;
   }

   public void setResourcePool(ManagedObjectReference var1) {
      this.resourcePool = var1;
   }
}
