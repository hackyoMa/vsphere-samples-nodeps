package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PermissionAddedEvent",
   propOrder = {"role", "propagate"}
)
public class PermissionAddedEvent extends PermissionEvent {
   @XmlElement(
      required = true
   )
   protected RoleEventArgument role;
   protected boolean propagate;

   public RoleEventArgument getRole() {
      return this.role;
   }

   public void setRole(RoleEventArgument var1) {
      this.role = var1;
   }

   public boolean isPropagate() {
      return this.propagate;
   }

   public void setPropagate(boolean var1) {
      this.propagate = var1;
   }
}
