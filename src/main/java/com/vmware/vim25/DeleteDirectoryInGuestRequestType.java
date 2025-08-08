package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DeleteDirectoryInGuestRequestType",
   propOrder = {"_this", "vm", "auth", "directoryPath", "recursive"}
)
public class DeleteDirectoryInGuestRequestType {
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
   protected boolean recursive;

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

   public boolean isRecursive() {
      return this.recursive;
   }

   public void setRecursive(boolean var1) {
      this.recursive = var1;
   }
}
