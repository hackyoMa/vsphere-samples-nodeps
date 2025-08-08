package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RoleEventArgument",
   propOrder = {"roleId", "name"}
)
public class RoleEventArgument extends EventArgument {
   protected int roleId;
   @XmlElement(
      required = true
   )
   protected String name;

   public int getRoleId() {
      return this.roleId;
   }

   public void setRoleId(int var1) {
      this.roleId = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }
}
