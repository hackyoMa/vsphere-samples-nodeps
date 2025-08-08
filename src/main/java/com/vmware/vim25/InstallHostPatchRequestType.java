package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "InstallHostPatchRequestType",
   propOrder = {"_this", "repository", "updateID", "force"}
)
public class InstallHostPatchRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected HostPatchManagerLocator repository;
   @XmlElement(
      required = true
   )
   protected String updateID;
   protected Boolean force;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public HostPatchManagerLocator getRepository() {
      return this.repository;
   }

   public void setRepository(HostPatchManagerLocator var1) {
      this.repository = var1;
   }

   public String getUpdateID() {
      return this.updateID;
   }

   public void setUpdateID(String var1) {
      this.updateID = var1;
   }

   public Boolean isForce() {
      return this.force;
   }

   public void setForce(Boolean var1) {
      this.force = var1;
   }
}
