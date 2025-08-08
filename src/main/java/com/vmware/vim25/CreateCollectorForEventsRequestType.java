package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CreateCollectorForEventsRequestType",
   propOrder = {"_this", "filter"}
)
public class CreateCollectorForEventsRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected EventFilterSpec filter;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public EventFilterSpec getFilter() {
      return this.filter;
   }

   public void setFilter(EventFilterSpec var1) {
      this.filter = var1;
   }
}
