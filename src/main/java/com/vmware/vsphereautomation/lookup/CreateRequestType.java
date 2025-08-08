package com.vmware.vsphereautomation.lookup;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CreateRequestType",
   propOrder = {"_this", "serviceId", "createSpec"}
)
public class CreateRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String serviceId;
   @XmlElement(
      required = true
   )
   protected LookupServiceRegistrationCreateSpec createSpec;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getServiceId() {
      return this.serviceId;
   }

   public void setServiceId(String var1) {
      this.serviceId = var1;
   }

   public LookupServiceRegistrationCreateSpec getCreateSpec() {
      return this.createSpec;
   }

   public void setCreateSpec(LookupServiceRegistrationCreateSpec var1) {
      this.createSpec = var1;
   }
}
