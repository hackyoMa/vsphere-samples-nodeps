package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UserLogoutSessionEvent",
   propOrder = {"ipAddress", "userAgent", "callCount", "sessionId", "loginTime"}
)
public class UserLogoutSessionEvent extends SessionEvent {
   protected String ipAddress;
   protected String userAgent;
   protected Long callCount;
   protected String sessionId;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar loginTime;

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

   public Long getCallCount() {
      return this.callCount;
   }

   public void setCallCount(Long var1) {
      this.callCount = var1;
   }

   public String getSessionId() {
      return this.sessionId;
   }

   public void setSessionId(String var1) {
      this.sessionId = var1;
   }

   public XMLGregorianCalendar getLoginTime() {
      return this.loginTime;
   }

   public void setLoginTime(XMLGregorianCalendar var1) {
      this.loginTime = var1;
   }
}
