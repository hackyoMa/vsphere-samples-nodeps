package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ResourcePoolEvent",
   propOrder = {"resourcePool"}
)
@XmlSeeAlso({ResourcePoolReconfiguredEvent.class, ResourceViolatedEvent.class, ResourcePoolDestroyedEvent.class, ResourcePoolCreatedEvent.class, ResourcePoolMovedEvent.class})
public class ResourcePoolEvent extends Event {
   @XmlElement(
      required = true
   )
   protected ResourcePoolEventArgument resourcePool;

   public ResourcePoolEventArgument getResourcePool() {
      return this.resourcePool;
   }

   public void setResourcePool(ResourcePoolEventArgument var1) {
      this.resourcePool = var1;
   }
}
