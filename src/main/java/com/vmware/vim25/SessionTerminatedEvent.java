package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "SessionTerminatedEvent",
   propOrder = {"sessionId", "terminatedUsername"}
)
public class SessionTerminatedEvent extends SessionEvent {
   @XmlElement(
      required = true
   )
   protected String sessionId;
   @XmlElement(
      required = true
   )
   protected String terminatedUsername;

   public String getSessionId() {
      return this.sessionId;
   }

   public void setSessionId(String var1) {
      this.sessionId = var1;
   }

   public String getTerminatedUsername() {
      return this.terminatedUsername;
   }

   public void setTerminatedUsername(String var1) {
      this.terminatedUsername = var1;
   }
}
