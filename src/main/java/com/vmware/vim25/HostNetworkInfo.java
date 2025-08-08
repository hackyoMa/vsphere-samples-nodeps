package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostNetworkInfo",
   propOrder = {"vswitch", "proxySwitch", "portgroup", "pnic", "vnic", "consoleVnic", "dnsConfig", "ipRouteConfig", "consoleIpRouteConfig", "routeTableInfo", "dhcp", "nat", "ipV6Enabled", "atBootIpV6Enabled", "netStackInstance", "opaqueSwitch", "opaqueNetwork"}
)
public class HostNetworkInfo extends DynamicData {
   protected List<HostVirtualSwitch> vswitch;
   protected List<HostProxySwitch> proxySwitch;
   protected List<HostPortGroup> portgroup;
   protected List<PhysicalNic> pnic;
   protected List<HostVirtualNic> vnic;
   protected List<HostVirtualNic> consoleVnic;
   protected HostDnsConfig dnsConfig;
   protected HostIpRouteConfig ipRouteConfig;
   protected HostIpRouteConfig consoleIpRouteConfig;
   protected HostIpRouteTableInfo routeTableInfo;
   protected List<HostDhcpService> dhcp;
   protected List<HostNatService> nat;
   protected Boolean ipV6Enabled;
   protected Boolean atBootIpV6Enabled;
   protected List<HostNetStackInstance> netStackInstance;
   protected List<HostOpaqueSwitch> opaqueSwitch;
   protected List<HostOpaqueNetworkInfo> opaqueNetwork;

   public List<HostVirtualSwitch> getVswitch() {
      if (this.vswitch == null) {
         this.vswitch = new ArrayList();
      }

      return this.vswitch;
   }

   public List<HostProxySwitch> getProxySwitch() {
      if (this.proxySwitch == null) {
         this.proxySwitch = new ArrayList();
      }

      return this.proxySwitch;
   }

   public List<HostPortGroup> getPortgroup() {
      if (this.portgroup == null) {
         this.portgroup = new ArrayList();
      }

      return this.portgroup;
   }

   public List<PhysicalNic> getPnic() {
      if (this.pnic == null) {
         this.pnic = new ArrayList();
      }

      return this.pnic;
   }

   public List<HostVirtualNic> getVnic() {
      if (this.vnic == null) {
         this.vnic = new ArrayList();
      }

      return this.vnic;
   }

   public List<HostVirtualNic> getConsoleVnic() {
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

   public HostIpRouteTableInfo getRouteTableInfo() {
      return this.routeTableInfo;
   }

   public void setRouteTableInfo(HostIpRouteTableInfo var1) {
      this.routeTableInfo = var1;
   }

   public List<HostDhcpService> getDhcp() {
      if (this.dhcp == null) {
         this.dhcp = new ArrayList();
      }

      return this.dhcp;
   }

   public List<HostNatService> getNat() {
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

   public Boolean isAtBootIpV6Enabled() {
      return this.atBootIpV6Enabled;
   }

   public void setAtBootIpV6Enabled(Boolean var1) {
      this.atBootIpV6Enabled = var1;
   }

   public List<HostNetStackInstance> getNetStackInstance() {
      if (this.netStackInstance == null) {
         this.netStackInstance = new ArrayList();
      }

      return this.netStackInstance;
   }

   public List<HostOpaqueSwitch> getOpaqueSwitch() {
      if (this.opaqueSwitch == null) {
         this.opaqueSwitch = new ArrayList();
      }

      return this.opaqueSwitch;
   }

   public List<HostOpaqueNetworkInfo> getOpaqueNetwork() {
      if (this.opaqueNetwork == null) {
         this.opaqueNetwork = new ArrayList();
      }

      return this.opaqueNetwork;
   }
}
