package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "GuestPosixFileAttributes",
   propOrder = {"ownerId", "groupId", "permissions"}
)
public class GuestPosixFileAttributes extends GuestFileAttributes {
   protected Integer ownerId;
   protected Integer groupId;
   protected Long permissions;

   public Integer getOwnerId() {
      return this.ownerId;
   }

   public void setOwnerId(Integer var1) {
      this.ownerId = var1;
   }

   public Integer getGroupId() {
      return this.groupId;
   }

   public void setGroupId(Integer var1) {
      this.groupId = var1;
   }

   public Long getPermissions() {
      return this.permissions;
   }

   public void setPermissions(Long var1) {
      this.permissions = var1;
   }
}
