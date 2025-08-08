package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineMksTicket",
   propOrder = {"ticket", "cfgFile", "host", "port", "sslThumbprint"}
)
public class VirtualMachineMksTicket extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String ticket;
   @XmlElement(
      required = true
   )
   protected String cfgFile;
   protected String host;
   protected Integer port;
   protected String sslThumbprint;

   public String getTicket() {
      return this.ticket;
   }

   public void setTicket(String var1) {
      this.ticket = var1;
   }

   public String getCfgFile() {
      return this.cfgFile;
   }

   public void setCfgFile(String var1) {
      this.cfgFile = var1;
   }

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
}
