package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UpdateAuthorizationRoleRequestType",
   propOrder = {"_this", "roleId", "newName", "privIds"}
)
public class UpdateAuthorizationRoleRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected int roleId;
   @XmlElement(
      required = true
   )
   protected String newName;
   protected List<String> privIds;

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

   public String getNewName() {
      return this.newName;
   }

   public void setNewName(String var1) {
      this.newName = var1;
   }

   public List<String> getPrivIds() {
      if (this.privIds == null) {
         this.privIds = new ArrayList();
      }

      return this.privIds;
   }
}
