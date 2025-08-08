package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ResourcePoolMovedEvent",
   propOrder = {"oldParent", "newParent"}
)
public class ResourcePoolMovedEvent extends ResourcePoolEvent {
   @XmlElement(
      required = true
   )
   protected ResourcePoolEventArgument oldParent;
   @XmlElement(
      required = true
   )
   protected ResourcePoolEventArgument newParent;

   public ResourcePoolEventArgument getOldParent() {
      return this.oldParent;
   }

   public void setOldParent(ResourcePoolEventArgument var1) {
      this.oldParent = var1;
   }

   public ResourcePoolEventArgument getNewParent() {
      return this.newParent;
   }

   public void setNewParent(ResourcePoolEventArgument var1) {
      this.newParent = var1;
   }
}
