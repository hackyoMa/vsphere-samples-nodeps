package com.vmware.vsphereautomation.lookup;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "LookupServiceRegistrationCommonServiceInfo",
   propOrder = {"ownerId", "serviceType", "nodeId"}
)
@XmlSeeAlso({LookupServiceRegistrationInfo.class, LookupServiceRegistrationCreateSpec.class})
public class LookupServiceRegistrationCommonServiceInfo extends LookupServiceRegistrationMutableServiceInfo {
   @XmlElement(
      required = true
   )
   protected String ownerId;
   @XmlElement(
      required = true
   )
   protected LookupServiceRegistrationServiceType serviceType;
   protected String nodeId;

   public String getOwnerId() {
      return this.ownerId;
   }

   public void setOwnerId(String var1) {
      this.ownerId = var1;
   }

   public LookupServiceRegistrationServiceType getServiceType() {
      return this.serviceType;
   }

   public void setServiceType(LookupServiceRegistrationServiceType var1) {
      this.serviceType = var1;
   }

   public String getNodeId() {
      return this.nodeId;
   }

   public void setNodeId(String var1) {
      this.nodeId = var1;
   }
}
