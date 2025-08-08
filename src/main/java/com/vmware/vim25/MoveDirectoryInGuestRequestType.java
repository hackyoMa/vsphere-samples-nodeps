package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "MoveDirectoryInGuestRequestType",
   propOrder = {"_this", "vm", "auth", "srcDirectoryPath", "dstDirectoryPath"}
)
public class MoveDirectoryInGuestRequestType {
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
   protected String srcDirectoryPath;
   @XmlElement(
      required = true
   )
   protected String dstDirectoryPath;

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

   public String getSrcDirectoryPath() {
      return this.srcDirectoryPath;
   }

   public void setSrcDirectoryPath(String var1) {
      this.srcDirectoryPath = var1;
   }

   public String getDstDirectoryPath() {
      return this.dstDirectoryPath;
   }

   public void setDstDirectoryPath(String var1) {
      this.dstDirectoryPath = var1;
   }
}
