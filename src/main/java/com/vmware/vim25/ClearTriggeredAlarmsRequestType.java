package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClearTriggeredAlarmsRequestType",
   propOrder = {"_this", "filter"}
)
public class ClearTriggeredAlarmsRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected AlarmFilterSpec filter;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public AlarmFilterSpec getFilter() {
      return this.filter;
   }

   public void setFilter(AlarmFilterSpec var1) {
      this.filter = var1;
   }
}
