package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "LicenseServerUnavailableEvent",
   propOrder = {"licenseServer"}
)
public class LicenseServerUnavailableEvent extends LicenseEvent {
   @XmlElement(
      required = true
   )
   protected String licenseServer;

   public String getLicenseServer() {
      return this.licenseServer;
   }

   public void setLicenseServer(String var1) {
      this.licenseServer = var1;
   }
}
