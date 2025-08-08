package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostNetworkConfig",
   propOrder = {"vswitch", "proxySwitch", "portgroup", "pnic", "vnic", "consoleVnic", "dnsConfig", "ipRouteConfig", "consoleIpRouteConfig", "routeTableConfig", "dhcp", "nat", "ipV6Enabled", "netStackSpec"}
)
public class HostNetworkConfig extends DynamicData {
   protected List<HostVirtualSwitchConfig> vswitch;
   protected List<HostProxySwitchConfig> proxySwitch;
   protected List<HostPortGroupConfig> portgroup;
   protected List<PhysicalNicConfig> pnic;
   protected List<HostVirtualNicConfig> vnic;
   protected List<HostVirtualNicConfig> consoleVnic;
   protected HostDnsConfig dnsConfig;
   protected HostIpRouteConfig ipRouteConfig;
   protected HostIpRouteConfig consoleIpRouteConfig;
   protected HostIpRouteTableConfig routeTableConfig;
   protected List<HostDhcpServiceConfig> dhcp;
   protected List<HostNatServiceConfig> nat;
   protected Boolean ipV6Enabled;
   protected List<HostNetworkConfigNetStackSpec> netStackSpec;

   public List<HostVirtualSwitchConfig> getVswitch() {
      if (this.vswitch == null) {
         this.vswitch = new ArrayList();
      }

      return this.vswitch;
   }

   public List<HostProxySwitchConfig> getProxySwitch() {
      if (this.proxySwitch == null) {
         this.proxySwitch = new ArrayList();
      }

      return this.proxySwitch;
   }

   public List<HostPortGroupConfig> getPortgroup() {
      if (this.portgroup == null) {
         this.portgroup = new ArrayList();
      }

      return this.portgroup;
   }

   public List<PhysicalNicConfig> getPnic() {
      if (this.pnic == null) {
         this.pnic = new ArrayList();
      }

      return this.pnic;
   }

   public List<HostVirtualNicConfig> getVnic() {
      if (this.vnic == null) {
         this.vnic = new ArrayList();
      }

      return this.vnic;
   }

   public List<HostVirtualNicConfig> getConsoleVnic() {
      if (this.consoleVnic == null) {
         this.consoleVnic = new ArrayList();
      }

      return this.consoleVnic;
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

   public HostIpRouteConfig getConsoleIpRouteConfig() {
      return this.consoleIpRouteConfig;
   }

   public void setConsoleIpRouteConfig(HostIpRouteConfig var1) {
      this.consoleIpRouteConfig = var1;
   }

   public HostIpRouteTableConfig getRouteTableConfig() {
      return this.routeTableConfig;
   }

   public void setRouteTableConfig(HostIpRouteTableConfig var1) {
      this.routeTableConfig = var1;
   }

   public List<HostDhcpServiceConfig> getDhcp() {
      if (this.dhcp == null) {
         this.dhcp = new ArrayList();
      }

      return this.dhcp;
   }

   public List<HostNatServiceConfig> getNat() {
      if (this.nat == null) {
         this.nat = new ArrayList();
      }

      return this.nat;
   }

   public Boolean isIpV6Enabled() {
      return this.ipV6Enabled;
   }

   public void setIpV6Enabled(Boolean var1) {
      this.ipV6Enabled = var1;
   }

   public List<HostNetworkConfigNetStackSpec> getNetStackSpec() {
      if (this.netStackSpec == null) {
         this.netStackSpec = new ArrayList();
      }

      return this.netStackSpec;
   }
}
