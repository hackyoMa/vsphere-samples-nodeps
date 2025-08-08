package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "Permission",
   propOrder = {"entity", "principal", "group", "roleId", "propagate"}
)
public class Permission extends DynamicData {
   protected ManagedObjectReference entity;
   @XmlElement(
      required = true
   )
   protected String principal;
   protected boolean group;
   protected int roleId;
   protected boolean propagate;

   public ManagedObjectReference getEntity() {
      return this.entity;
   }

   public void setEntity(ManagedObjectReference var1) {
      this.entity = var1;
   }

   public String getPrincipal() {
      return this.principal;
   }

   public void setPrincipal(String var1) {
      this.principal = var1;
   }

   public boolean isGroup() {
      return this.group;
   }

   public void setGroup(boolean var1) {
      this.group = var1;
   }

   public int getRoleId() {
      return this.roleId;
   }

   public void setRoleId(int var1) {
      this.roleId = var1;
   }

   public boolean isPropagate() {
      return this.propagate;
   }

   public void setPropagate(boolean var1) {
      this.propagate = var1;
   }
}
