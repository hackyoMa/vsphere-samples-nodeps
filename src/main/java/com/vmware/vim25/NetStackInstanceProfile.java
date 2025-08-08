package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NetStackInstanceProfile",
   propOrder = {"key", "dnsConfig", "ipRouteConfig"}
)
public class NetStackInstanceProfile extends ApplyProfile {
   @XmlElement(
      required = true
   )
   protected String key;
   @XmlElement(
      required = true
   )
   protected NetworkProfileDnsConfigProfile dnsConfig;
   @XmlElement(
      required = true
   )
   protected IpRouteProfile ipRouteConfig;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public NetworkProfileDnsConfigProfile getDnsConfig() {
      return this.dnsConfig;
   }

   public void setDnsConfig(NetworkProfileDnsConfigProfile var1) {
      this.dnsConfig = var1;
   }

   public IpRouteProfile getIpRouteConfig() {
      return this.ipRouteConfig;
   }

   public void setIpRouteConfig(IpRouteProfile var1) {
      this.ipRouteConfig = var1;
   }
}
