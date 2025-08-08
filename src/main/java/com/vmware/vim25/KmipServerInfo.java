package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "KmipServerInfo",
   propOrder = {"name", "address", "port", "proxyAddress", "proxyPort", "reconnect", "protocol", "nbio", "timeout", "userName"}
)
public class KmipServerInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected String address;
   protected int port;
   protected String proxyAddress;
   protected Integer proxyPort;
   protected Integer reconnect;
   protected String protocol;
   protected Integer nbio;
   protected Integer timeout;
   protected String userName;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getAddress() {
      return this.address;
   }

   public void setAddress(String var1) {
      this.address = var1;
   }

   public int getPort() {
      return this.port;
   }

   public void setPort(int var1) {
      this.port = var1;
   }

   public String getProxyAddress() {
      return this.proxyAddress;
   }

   public void setProxyAddress(String var1) {
      this.proxyAddress = var1;
   }

   public Integer getProxyPort() {
      return this.proxyPort;
   }

   public void setProxyPort(Integer var1) {
      this.proxyPort = var1;
   }

   public Integer getReconnect() {
      return this.reconnect;
   }

   public void setReconnect(Integer var1) {
      this.reconnect = var1;
   }

   public String getProtocol() {
      return this.protocol;
   }

   public void setProtocol(String var1) {
      this.protocol = var1;
   }

   public Integer getNbio() {
      return this.nbio;
   }

   public void setNbio(Integer var1) {
      this.nbio = var1;
   }

   public Integer getTimeout() {
      return this.timeout;
   }

   public void setTimeout(Integer var1) {
      this.timeout = var1;
   }

   public String getUserName() {
      return this.userName;
   }

   public void setUserName(String var1) {
      this.userName = var1;
   }
}
