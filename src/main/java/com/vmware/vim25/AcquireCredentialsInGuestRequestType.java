package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AcquireCredentialsInGuestRequestType",
   propOrder = {"_this", "vm", "requestedAuth", "sessionID"}
)
public class AcquireCredentialsInGuestRequestType {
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
   protected GuestAuthentication requestedAuth;
   protected Long sessionID;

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

   public GuestAuthentication getRequestedAuth() {
      return this.requestedAuth;
   }

   public void setRequestedAuth(GuestAuthentication var1) {
      this.requestedAuth = var1;
   }

   public Long getSessionID() {
      return this.sessionID;
   }

   public void setSessionID(Long var1) {
      this.sessionID = var1;
   }
}
