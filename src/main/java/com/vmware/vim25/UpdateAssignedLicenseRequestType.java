package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UpdateAssignedLicenseRequestType",
   propOrder = {"_this", "entity", "licenseKey", "entityDisplayName"}
)
public class UpdateAssignedLicenseRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String entity;
   @XmlElement(
      required = true
   )
   protected String licenseKey;
   protected String entityDisplayName;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getEntity() {
      return this.entity;
   }

   public void setEntity(String var1) {
      this.entity = var1;
   }

   public String getLicenseKey() {
      return this.licenseKey;
   }

   public void setLicenseKey(String var1) {
      this.licenseKey = var1;
   }

   public String getEntityDisplayName() {
      return this.entityDisplayName;
   }

   public void setEntityDisplayName(String var1) {
      this.entityDisplayName = var1;
   }
}
