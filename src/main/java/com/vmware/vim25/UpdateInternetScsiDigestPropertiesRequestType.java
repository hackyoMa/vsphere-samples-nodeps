package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UpdateInternetScsiDigestPropertiesRequestType",
   propOrder = {"_this", "iScsiHbaDevice", "targetSet", "digestProperties"}
)
public class UpdateInternetScsiDigestPropertiesRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String iScsiHbaDevice;
   protected HostInternetScsiHbaTargetSet targetSet;
   @XmlElement(
      required = true
   )
   protected HostInternetScsiHbaDigestProperties digestProperties;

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

   public HostInternetScsiHbaTargetSet getTargetSet() {
      return this.targetSet;
   }

   public void setTargetSet(HostInternetScsiHbaTargetSet var1) {
      this.targetSet = var1;
   }

   public HostInternetScsiHbaDigestProperties getDigestProperties() {
      return this.digestProperties;
   }

   public void setDigestProperties(HostInternetScsiHbaDigestProperties var1) {
      this.digestProperties = var1;
   }
}
