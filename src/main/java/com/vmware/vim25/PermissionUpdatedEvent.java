package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PermissionUpdatedEvent",
   propOrder = {"role", "propagate", "prevRole", "prevPropagate"}
)
public class PermissionUpdatedEvent extends PermissionEvent {
   @XmlElement(
      required = true
   )
   protected RoleEventArgument role;
   protected boolean propagate;
   protected RoleEventArgument prevRole;
   protected Boolean prevPropagate;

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

   public RoleEventArgument getPrevRole() {
      return this.prevRole;
   }

   public void setPrevRole(RoleEventArgument var1) {
      this.prevRole = var1;
   }

   public Boolean isPrevPropagate() {
      return this.prevPropagate;
   }

   public void setPrevPropagate(Boolean var1) {
      this.prevPropagate = var1;
   }
}
