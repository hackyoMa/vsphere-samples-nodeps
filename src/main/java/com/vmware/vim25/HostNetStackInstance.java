package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostNetStackInstance",
   propOrder = {"key", "name", "dnsConfig", "ipRouteConfig", "requestedMaxNumberOfConnections", "congestionControlAlgorithm", "ipV6Enabled", "routeTableConfig"}
)
public class HostNetStackInstance extends DynamicData {
   protected String key;
   protected String name;
   protected HostDnsConfig dnsConfig;
   protected HostIpRouteConfig ipRouteConfig;
   protected Integer requestedMaxNumberOfConnections;
   protected String congestionControlAlgorithm;
   protected Boolean ipV6Enabled;
   protected HostIpRouteTableConfig routeTableConfig;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public HostDnsConfig getDnsConfig() {
      return this.dnsConfig;
   }

   public void setDnsConfig(HostDnsConfig var1) {
      this.dnsConfig = var1;
   }

   public HostIpRouteConfig getIpRouteConfig() {
      return this.ipRouteConfig;
   }

   public void setIpRouteConfig(HostIpRouteConfig var1) {
      this.ipRouteConfig = var1;
   }

   public Integer getRequestedMaxNumberOfConnections() {
      return this.requestedMaxNumberOfConnections;
   }

   public void setRequestedMaxNumberOfConnections(Integer var1) {
      this.requestedMaxNumberOfConnections = var1;
   }

   public String getCongestionControlAlgorithm() {
      return this.congestionControlAlgorithm;
   }

   public void setCongestionControlAlgorithm(String var1) {
      this.congestionControlAlgorithm = var1;
   }

   public Boolean isIpV6Enabled() {
      return this.ipV6Enabled;
   }

   public void setIpV6Enabled(Boolean var1) {
      this.ipV6Enabled = var1;
   }

   public HostIpRouteTableConfig getRouteTableConfig() {
      return this.routeTableConfig;
   }

   public void setRouteTableConfig(HostIpRouteTableConfig var1) {
      this.routeTableConfig = var1;
   }
}
