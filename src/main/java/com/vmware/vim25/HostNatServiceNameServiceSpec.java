package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostNatServiceNameServiceSpec",
   propOrder = {"dnsAutoDetect", "dnsPolicy", "dnsRetries", "dnsTimeout", "dnsNameServer", "nbdsTimeout", "nbnsRetries", "nbnsTimeout"}
)
public class HostNatServiceNameServiceSpec extends DynamicData {
   protected boolean dnsAutoDetect;
   @XmlElement(
      required = true
   )
   protected String dnsPolicy;
   protected int dnsRetries;
   protected int dnsTimeout;
   protected List<String> dnsNameServer;
   protected int nbdsTimeout;
   protected int nbnsRetries;
   protected int nbnsTimeout;

   public boolean isDnsAutoDetect() {
      return this.dnsAutoDetect;
   }

   public void setDnsAutoDetect(boolean var1) {
      this.dnsAutoDetect = var1;
   }

   public String getDnsPolicy() {
      return this.dnsPolicy;
   }

   public void setDnsPolicy(String var1) {
      this.dnsPolicy = var1;
   }

   public int getDnsRetries() {
      return this.dnsRetries;
   }

   public void setDnsRetries(int var1) {
      this.dnsRetries = var1;
   }

   public int getDnsTimeout() {
      return this.dnsTimeout;
   }

   public void setDnsTimeout(int var1) {
      this.dnsTimeout = var1;
   }

   public List<String> getDnsNameServer() {
      if (this.dnsNameServer == null) {
         this.dnsNameServer = new ArrayList();
      }

      return this.dnsNameServer;
   }

   public int getNbdsTimeout() {
      return this.nbdsTimeout;
   }

   public void setNbdsTimeout(int var1) {
      this.nbdsTimeout = var1;
   }

   public int getNbnsRetries() {
      return this.nbnsRetries;
   }

   public void setNbnsRetries(int var1) {
      this.nbnsRetries = var1;
   }

   public int getNbnsTimeout() {
      return this.nbnsTimeout;
   }

   public void setNbnsTimeout(int var1) {
      this.nbnsTimeout = var1;
   }
}
