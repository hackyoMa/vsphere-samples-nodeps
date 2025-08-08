package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostServiceTicket",
   propOrder = {"host", "port", "sslThumbprint", "service", "serviceVersion", "sessionId"}
)
public class HostServiceTicket extends DynamicData {
   protected String host;
   protected Integer port;
   protected String sslThumbprint;
   @XmlElement(
      required = true
   )
   protected String service;
   @XmlElement(
      required = true
   )
   protected String serviceVersion;
   @XmlElement(
      required = true
   )
   protected String sessionId;

   public String getHost() {
      return this.host;
   }

   public void setHost(String var1) {
      this.host = var1;
   }

   public Integer getPort() {
      return this.port;
   }

   public void setPort(Integer var1) {
      this.port = var1;
   }

   public String getSslThumbprint() {
      return this.sslThumbprint;
   }

   public void setSslThumbprint(String var1) {
      this.sslThumbprint = var1;
   }

   public String getService() {
      return this.service;
   }

   public void setService(String var1) {
      this.service = var1;
   }

   public String getServiceVersion() {
      return this.serviceVersion;
   }

   public void setServiceVersion(String var1) {
      this.serviceVersion = var1;
   }

   public String getSessionId() {
      return this.sessionId;
   }

   public void setSessionId(String var1) {
      this.sessionId = var1;
   }
}
