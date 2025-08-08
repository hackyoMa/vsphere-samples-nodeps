package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RemoveGuestAliasRequestType",
   propOrder = {"_this", "vm", "auth", "username", "base64Cert", "subject"}
)
public class RemoveGuestAliasRequestType {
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
   @XmlElement(
      required = true
   )
   protected String base64Cert;
   @XmlElement(
      required = true
   )
   protected GuestAuthSubject subject;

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

   public String getBase64Cert() {
      return this.base64Cert;
   }

   public void setBase64Cert(String var1) {
      this.base64Cert = var1;
   }

   public GuestAuthSubject getSubject() {
      return this.subject;
   }

   public void setSubject(GuestAuthSubject var1) {
      this.subject = var1;
   }
}
