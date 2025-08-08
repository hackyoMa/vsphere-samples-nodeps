package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ComputeResourceHostSPBMLicenseInfo",
   propOrder = {"host", "licenseState"}
)
public class ComputeResourceHostSPBMLicenseInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference host;
   @XmlElement(
      required = true
   )
   protected ComputeResourceHostSPBMLicenseInfoHostSPBMLicenseState licenseState;

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public ComputeResourceHostSPBMLicenseInfoHostSPBMLicenseState getLicenseState() {
      return this.licenseState;
   }

   public void setLicenseState(ComputeResourceHostSPBMLicenseInfoHostSPBMLicenseState var1) {
      this.licenseState = var1;
   }
}
