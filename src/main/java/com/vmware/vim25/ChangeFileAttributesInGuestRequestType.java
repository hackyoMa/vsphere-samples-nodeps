package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ChangeFileAttributesInGuestRequestType",
   propOrder = {"_this", "vm", "auth", "guestFilePath", "fileAttributes"}
)
public class ChangeFileAttributesInGuestRequestType {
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
   protected String guestFilePath;
   @XmlElement(
      required = true
   )
   protected GuestFileAttributes fileAttributes;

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

   public String getGuestFilePath() {
      return this.guestFilePath;
   }

   public void setGuestFilePath(String var1) {
      this.guestFilePath = var1;
   }

   public GuestFileAttributes getFileAttributes() {
      return this.fileAttributes;
   }

   public void setFileAttributes(GuestFileAttributes var1) {
      this.fileAttributes = var1;
   }
}
