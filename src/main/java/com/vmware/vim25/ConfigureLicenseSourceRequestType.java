package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ConfigureLicenseSourceRequestType",
   propOrder = {"_this", "host", "licenseSource"}
)
public class ConfigureLicenseSourceRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected ManagedObjectReference host;
   @XmlElement(
      required = true
   )
   protected LicenseSource licenseSource;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public LicenseSource getLicenseSource() {
      return this.licenseSource;
   }

   public void setLicenseSource(LicenseSource var1) {
      this.licenseSource = var1;
   }
}
