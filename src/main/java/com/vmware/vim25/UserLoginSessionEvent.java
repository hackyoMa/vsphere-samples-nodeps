package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UserLoginSessionEvent",
   propOrder = {"ipAddress", "userAgent", "locale", "sessionId"}
)
public class UserLoginSessionEvent extends SessionEvent {
   @XmlElement(
      required = true
   )
   protected String ipAddress;
   protected String userAgent;
   @XmlElement(
      required = true
   )
   protected String locale;
   @XmlElement(
      required = true
   )
   protected String sessionId;

   public String getIpAddress() {
      return this.ipAddress;
   }

   public void setIpAddress(String var1) {
      this.ipAddress = var1;
   }

   public String getUserAgent() {
      return this.userAgent;
   }

   public void setUserAgent(String var1) {
      this.userAgent = var1;
   }

   public String getLocale() {
      return this.locale;
   }

   public void setLocale(String var1) {
      this.locale = var1;
   }

   public String getSessionId() {
      return this.sessionId;
   }

   public void setSessionId(String var1) {
      this.sessionId = var1;
   }
}
