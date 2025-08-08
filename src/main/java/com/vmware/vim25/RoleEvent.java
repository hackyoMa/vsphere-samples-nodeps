package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RoleEvent",
   propOrder = {"role"}
)
@XmlSeeAlso({RoleAddedEvent.class, RoleRemovedEvent.class, RoleUpdatedEvent.class})
public class RoleEvent extends AuthorizationEvent {
   @XmlElement(
      required = true
   )
   protected RoleEventArgument role;

   public RoleEventArgument getRole() {
      return this.role;
   }

   public void setRole(RoleEventArgument var1) {
      this.role = var1;
   }
}
