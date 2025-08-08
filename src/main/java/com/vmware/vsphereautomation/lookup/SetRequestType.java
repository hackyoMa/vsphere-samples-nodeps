package com.vmware.vsphereautomation.lookup;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "SetRequestType",
   propOrder = {"_this", "serviceId", "serviceSpec"}
)
public class SetRequestType {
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
   protected LookupServiceRegistrationSetSpec serviceSpec;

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

   public LookupServiceRegistrationSetSpec getServiceSpec() {
      return this.serviceSpec;
   }

   public void setServiceSpec(LookupServiceRegistrationSetSpec var1) {
      this.serviceSpec = var1;
   }
}
