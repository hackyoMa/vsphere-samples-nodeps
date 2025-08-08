package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AlarmScriptFailedEvent",
   propOrder = {"entity", "script", "reason"}
)
public class AlarmScriptFailedEvent extends AlarmEvent {
   @XmlElement(
      required = true
   )
   protected ManagedEntityEventArgument entity;
   @XmlElement(
      required = true
   )
   protected String script;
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

   public String getScript() {
      return this.script;
   }

   public void setScript(String var1) {
      this.script = var1;
   }

   public LocalizedMethodFault getReason() {
      return this.reason;
   }

   public void setReason(LocalizedMethodFault var1) {
      this.reason = var1;
   }
}
