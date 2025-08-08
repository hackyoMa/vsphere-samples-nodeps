package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UserSession",
   propOrder = {"key", "userName", "fullName", "loginTime", "lastActiveTime", "locale", "messageLocale", "extensionSession", "ipAddress", "userAgent", "callCount"}
)
public class UserSession extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String key;
   @XmlElement(
      required = true
   )
   protected String userName;
   @XmlElement(
      required = true
   )
   protected String fullName;
   @XmlElement(
      required = true
   )
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar loginTime;
   @XmlElement(
      required = true
   )
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar lastActiveTime;
   @XmlElement(
      required = true
   )
   protected String locale;
   @XmlElement(
      required = true
   )
   protected String messageLocale;
   protected Boolean extensionSession;
   protected String ipAddress;
   protected String userAgent;
   protected Long callCount;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getUserName() {
      return this.userName;
   }

   public void setUserName(String var1) {
      this.userName = var1;
   }

   public String getFullName() {
      return this.fullName;
   }

   public void setFullName(String var1) {
      this.fullName = var1;
   }

   public XMLGregorianCalendar getLoginTime() {
      return this.loginTime;
   }

   public void setLoginTime(XMLGregorianCalendar var1) {
      this.loginTime = var1;
   }

   public XMLGregorianCalendar getLastActiveTime() {
      return this.lastActiveTime;
   }

   public void setLastActiveTime(XMLGregorianCalendar var1) {
      this.lastActiveTime = var1;
   }

   public String getLocale() {
      return this.locale;
   }

   public void setLocale(String var1) {
      this.locale = var1;
   }

   public String getMessageLocale() {
      return this.messageLocale;
   }

   public void setMessageLocale(String var1) {
      this.messageLocale = var1;
   }

   public Boolean isExtensionSession() {
      return this.extensionSession;
   }

   public void setExtensionSession(Boolean var1) {
      this.extensionSession = var1;
   }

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
}
