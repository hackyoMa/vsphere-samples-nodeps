package com.vmware.vsphereautomation.lookup;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ListRequestType",
   propOrder = {"_this", "filterCriteria"}
)
public class ListRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected LookupServiceRegistrationFilter filterCriteria;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public LookupServiceRegistrationFilter getFilterCriteria() {
      return this.filterCriteria;
   }

   public void setFilterCriteria(LookupServiceRegistrationFilter var1) {
      this.filterCriteria = var1;
   }
}
