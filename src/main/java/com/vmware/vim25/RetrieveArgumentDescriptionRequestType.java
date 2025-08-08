package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RetrieveArgumentDescriptionRequestType",
   propOrder = {"_this", "eventTypeId"}
)
public class RetrieveArgumentDescriptionRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String eventTypeId;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getEventTypeId() {
      return this.eventTypeId;
   }

   public void setEventTypeId(String var1) {
      this.eventTypeId = var1;
   }
}
