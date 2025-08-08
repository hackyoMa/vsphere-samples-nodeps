package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "QueryUnmonitoredHostsRequestType",
   propOrder = {"_this", "providerId", "cluster"}
)
public class QueryUnmonitoredHostsRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String providerId;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference cluster;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getProviderId() {
      return this.providerId;
   }

   public void setProviderId(String var1) {
      this.providerId = var1;
   }

   public ManagedObjectReference getCluster() {
      return this.cluster;
   }

   public void setCluster(ManagedObjectReference var1) {
      this.cluster = var1;
   }
}
