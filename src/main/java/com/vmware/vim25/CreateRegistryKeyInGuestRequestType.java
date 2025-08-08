package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CreateRegistryKeyInGuestRequestType",
   propOrder = {"_this", "vm", "auth", "keyName", "isVolatile", "classType"}
)
public class CreateRegistryKeyInGuestRequestType {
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
   protected GuestRegKeyNameSpec keyName;
   protected boolean isVolatile;
   protected String classType;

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

   public GuestRegKeyNameSpec getKeyName() {
      return this.keyName;
   }

   public void setKeyName(GuestRegKeyNameSpec var1) {
      this.keyName = var1;
   }

   public boolean isIsVolatile() {
      return this.isVolatile;
   }

   public void setIsVolatile(boolean var1) {
      this.isVolatile = var1;
   }

   public String getClassType() {
      return this.classType;
   }

   public void setClassType(String var1) {
      this.classType = var1;
   }
}
