package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UpdateInternetScsiAuthenticationPropertiesRequestType",
   propOrder = {"_this", "iScsiHbaDevice", "authenticationProperties", "targetSet"}
)
public class UpdateInternetScsiAuthenticationPropertiesRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String iScsiHbaDevice;
   @XmlElement(
      required = true
   )
   protected HostInternetScsiHbaAuthenticationProperties authenticationProperties;
   protected HostInternetScsiHbaTargetSet targetSet;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getIScsiHbaDevice() {
      return this.iScsiHbaDevice;
   }

   public void setIScsiHbaDevice(String var1) {
      this.iScsiHbaDevice = var1;
   }

   public HostInternetScsiHbaAuthenticationProperties getAuthenticationProperties() {
      return this.authenticationProperties;
   }

   public void setAuthenticationProperties(HostInternetScsiHbaAuthenticationProperties var1) {
      this.authenticationProperties = var1;
   }

   public HostInternetScsiHbaTargetSet getTargetSet() {
      return this.targetSet;
   }

   public void setTargetSet(HostInternetScsiHbaTargetSet var1) {
      this.targetSet = var1;
   }
}
