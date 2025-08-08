package com.vmware.vsphereautomation.lookup;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "LookupFaultUnsupportedSiteFault",
   propOrder = {"operatingSite", "requestedSite"}
)
public class LookupFaultUnsupportedSiteFault extends LookupFaultServiceFault {
   @XmlElement(
      required = true
   )
   protected String operatingSite;
   @XmlElement(
      required = true
   )
   protected String requestedSite;

   public String getOperatingSite() {
      return this.operatingSite;
   }

   public void setOperatingSite(String var1) {
      this.operatingSite = var1;
   }

   public String getRequestedSite() {
      return this.requestedSite;
   }

   public void setRequestedSite(String var1) {
      this.requestedSite = var1;
   }
}
