package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DVPortgroupRollbackRequestType",
   propOrder = {"_this", "entityBackup"}
)
public class DVPortgroupRollbackRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected EntityBackupConfig entityBackup;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public EntityBackupConfig getEntityBackup() {
      return this.entityBackup;
   }

   public void setEntityBackup(EntityBackupConfig var1) {
      this.entityBackup = var1;
   }
}
