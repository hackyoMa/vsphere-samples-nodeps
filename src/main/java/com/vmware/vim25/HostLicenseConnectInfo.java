package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostLicenseConnectInfo",
   propOrder = {"license", "evaluation", "resource"}
)
public class HostLicenseConnectInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected LicenseManagerLicenseInfo license;
   @XmlElement(
      required = true
   )
   protected LicenseManagerEvaluationInfo evaluation;
   protected HostLicensableResourceInfo resource;

   public LicenseManagerLicenseInfo getLicense() {
      return this.license;
   }

   public void setLicense(LicenseManagerLicenseInfo var1) {
      this.license = var1;
   }

   public LicenseManagerEvaluationInfo getEvaluation() {
      return this.evaluation;
   }

   public void setEvaluation(LicenseManagerEvaluationInfo var1) {
      this.evaluation = var1;
   }

   public HostLicensableResourceInfo getResource() {
      return this.resource;
   }

   public void setResource(HostLicensableResourceInfo var1) {
      this.resource = var1;
   }
}
