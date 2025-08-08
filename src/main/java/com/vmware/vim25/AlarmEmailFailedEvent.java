package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AlarmEmailFailedEvent",
   propOrder = {"entity", "to", "reason"}
)
public class AlarmEmailFailedEvent extends AlarmEvent {
   @XmlElement(
      required = true
   )
   protected ManagedEntityEventArgument entity;
   @XmlElement(
      required = true
   )
   protected String to;
   @XmlElement(
      required = true
   )
   protected LocalizedMethodFault reason;

   public ManagedEntityEventArgument getEntity() {
      return this.entity;
   }

   public void setEntity(ManagedEntityEventArgument var1) {
      this.entity = var1;
   }

   public String getTo() {
      return this.to;
   }

   public void setTo(String var1) {
      this.to = var1;
   }

   public LocalizedMethodFault getReason() {
      return this.reason;
   }

   public void setReason(LocalizedMethodFault var1) {
      this.reason = var1;
   }
}
