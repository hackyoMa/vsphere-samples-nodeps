package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "LocalLicenseSource",
   propOrder = {"licenseKeys"}
)
public class LocalLicenseSource extends LicenseSource {
   @XmlElement(
      required = true
   )
   protected String licenseKeys;

   public String getLicenseKeys() {
      return this.licenseKeys;
   }

   public void setLicenseKeys(String var1) {
      this.licenseKeys = var1;
   }
}
