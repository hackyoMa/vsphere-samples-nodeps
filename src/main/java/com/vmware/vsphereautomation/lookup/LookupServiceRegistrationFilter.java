package com.vmware.vsphereautomation.lookup;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "LookupServiceRegistrationFilter",
   propOrder = {"siteId", "nodeId", "serviceType", "endpointType"}
)
public class LookupServiceRegistrationFilter extends DynamicData {
   protected String siteId;
   protected String nodeId;
   protected LookupServiceRegistrationServiceType serviceType;
   protected LookupServiceRegistrationEndpointType endpointType;

   public String getSiteId() {
      return this.siteId;
   }

   public void setSiteId(String var1) {
      this.siteId = var1;
   }

   public String getNodeId() {
      return this.nodeId;
   }

   public void setNodeId(String var1) {
      this.nodeId = var1;
   }

   public LookupServiceRegistrationServiceType getServiceType() {
      return this.serviceType;
   }

   public void setServiceType(LookupServiceRegistrationServiceType var1) {
      this.serviceType = var1;
   }

   public LookupServiceRegistrationEndpointType getEndpointType() {
      return this.endpointType;
   }

   public void setEndpointType(LookupServiceRegistrationEndpointType var1) {
      this.endpointType = var1;
   }
}
