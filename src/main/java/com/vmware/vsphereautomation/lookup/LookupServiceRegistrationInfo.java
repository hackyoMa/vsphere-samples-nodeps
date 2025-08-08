package com.vmware.vsphereautomation.lookup;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "LookupServiceRegistrationInfo",
   propOrder = {"serviceId", "siteId"}
)
public class LookupServiceRegistrationInfo extends LookupServiceRegistrationCommonServiceInfo {
   @XmlElement(
      required = true
   )
   protected String serviceId;
   @XmlElement(
      required = true
   )
   protected String siteId;

   public String getServiceId() {
      return this.serviceId;
   }

   public void setServiceId(String var1) {
      this.serviceId = var1;
   }

   public String getSiteId() {
      return this.siteId;
   }

   public void setSiteId(String var1) {
      this.siteId = var1;
   }
}
