package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RetrieveEntityPermissionsRequestType",
   propOrder = {"_this", "entity", "inherited"}
)
public class RetrieveEntityPermissionsRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference entity;
   protected boolean inherited;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ManagedObjectReference getEntity() {
      return this.entity;
   }

   public void setEntity(ManagedObjectReference var1) {
      this.entity = var1;
   }

   public boolean isInherited() {
      return this.inherited;
   }

   public void setInherited(boolean var1) {
      this.inherited = var1;
   }
}
