package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AddGuestAliasRequestType",
   propOrder = {"_this", "vm", "auth", "username", "mapCert", "base64Cert", "aliasInfo"}
)
public class AddGuestAliasRequestType {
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
   protected String username;
   protected boolean mapCert;
   @XmlElement(
      required = true
   )
   protected String base64Cert;
   @XmlElement(
      required = true
   )
   protected GuestAuthAliasInfo aliasInfo;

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

   public String getUsername() {
      return this.username;
   }

   public void setUsername(String var1) {
      this.username = var1;
   }

   public boolean isMapCert() {
      return this.mapCert;
   }

   public void setMapCert(boolean var1) {
      this.mapCert = var1;
   }

   public String getBase64Cert() {
      return this.base64Cert;
   }

   public void setBase64Cert(String var1) {
      this.base64Cert = var1;
   }

   public GuestAuthAliasInfo getAliasInfo() {
      return this.aliasInfo;
   }

   public void setAliasInfo(GuestAuthAliasInfo var1) {
      this.aliasInfo = var1;
   }
}
