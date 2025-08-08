package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AlarmStatusChangedEvent",
   propOrder = {"source", "entity", "from", "to"}
)
public class AlarmStatusChangedEvent extends AlarmEvent {
   @XmlElement(
      required = true
   )
   protected ManagedEntityEventArgument source;
   @XmlElement(
      required = true
   )
   protected ManagedEntityEventArgument entity;
   @XmlElement(
      required = true
   )
   protected String from;
   @XmlElement(
      required = true
   )
   protected String to;

   public ManagedEntityEventArgument getSource() {
      return this.source;
   }

   public void setSource(ManagedEntityEventArgument var1) {
      this.source = var1;
   }

   public ManagedEntityEventArgument getEntity() {
      return this.entity;
   }

   public void setEntity(ManagedEntityEventArgument var1) {
      this.entity = var1;
   }

   public String getFrom() {
      return this.from;
   }

   public void setFrom(String var1) {
      this.from = var1;
   }

   public String getTo() {
      return this.to;
   }

   public void setTo(String var1) {
      this.to = var1;
   }
}
