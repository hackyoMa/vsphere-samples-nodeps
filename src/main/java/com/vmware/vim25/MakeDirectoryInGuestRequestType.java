package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "MakeDirectoryInGuestRequestType",
   propOrder = {"_this", "vm", "auth", "directoryPath", "createParentDirectories"}
)
public class MakeDirectoryInGuestRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference vm;
   @XmlElement(
      required = true
   )
   protected GuestAuthentication auth;
   @XmlElement(
      required = true
   )
   protected String directoryPath;
   protected boolean createParentDirectories;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ManagedObjectReference getVm() {
      return this.vm;
   }

   public void setVm(ManagedObjectReference var1) {
      this.vm = var1;
   }

   public GuestAuthentication getAuth() {
      return this.auth;
   }

   public void setAuth(GuestAuthentication var1) {
      this.auth = var1;
   }

   public String getDirectoryPath() {
      return this.directoryPath;
   }

   public void setDirectoryPath(String var1) {
      this.directoryPath = var1;
   }

   public boolean isCreateParentDirectories() {
      return this.createParentDirectories;
   }

   public void setCreateParentDirectories(boolean var1) {
      this.createParentDirectories = var1;
   }
}
