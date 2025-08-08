package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "InitiateFileTransferToGuestRequestType",
   propOrder = {"_this", "vm", "auth", "guestFilePath", "fileAttributes", "fileSize", "overwrite"}
)
public class InitiateFileTransferToGuestRequestType {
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
   protected long fileSize;
   protected boolean overwrite;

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

   public long getFileSize() {
      return this.fileSize;
   }

   public void setFileSize(long var1) {
      this.fileSize = var1;
   }

   public boolean isOverwrite() {
      return this.overwrite;
   }

   public void setOverwrite(boolean var1) {
      this.overwrite = var1;
   }
}
