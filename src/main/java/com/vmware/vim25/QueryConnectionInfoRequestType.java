package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "QueryConnectionInfoRequestType",
   propOrder = {"_this", "hostname", "port", "username", "password", "sslThumbprint"}
)
public class QueryConnectionInfoRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String hostname;
   protected int port;
   @XmlElement(
      required = true
   )
   protected String username;
   @XmlElement(
      required = true
   )
   protected String password;
   protected String sslThumbprint;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getHostname() {
      return this.hostname;
   }

   public void setHostname(String var1) {
      this.hostname = var1;
   }

   public int getPort() {
      return this.port;
   }

   public void setPort(int var1) {
      this.port = var1;
   }

   public String getUsername() {
      return this.username;
   }

   public void setUsername(String var1) {
      this.username = var1;
   }

   public String getPassword() {
      return this.password;
   }

   public void setPassword(String var1) {
      this.password = var1;
   }

   public String getSslThumbprint() {
      return this.sslThumbprint;
   }

   public void setSslThumbprint(String var1) {
      this.sslThumbprint = var1;
   }
}
