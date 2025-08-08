package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RemoveAuthorizationRoleRequestType",
   propOrder = {"_this", "roleId", "failIfUsed"}
)
public class RemoveAuthorizationRoleRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected int roleId;
   protected boolean failIfUsed;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public int getRoleId() {
      return this.roleId;
   }

   public void setRoleId(int var1) {
      this.roleId = var1;
   }

   public boolean isFailIfUsed() {
      return this.failIfUsed;
   }

   public void setFailIfUsed(boolean var1) {
      this.failIfUsed = var1;
   }
}
