package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostVirtualNicSpec",
   propOrder = {"ip", "mac", "distributedVirtualPort", "portgroup", "mtu", "tsoEnabled", "netStackInstanceKey", "opaqueNetwork", "externalId", "pinnedPnic", "ipRouteSpec"}
)
public class HostVirtualNicSpec extends DynamicData {
   protected HostIpConfig ip;
   protected String mac;
   protected DistributedVirtualSwitchPortConnection distributedVirtualPort;
   protected String portgroup;
   protected Integer mtu;
   protected Boolean tsoEnabled;
   protected String netStackInstanceKey;
   protected HostVirtualNicOpaqueNetworkSpec opaqueNetwork;
   protected String externalId;
   protected String pinnedPnic;
   protected HostVirtualNicIpRouteSpec ipRouteSpec;

   public HostIpConfig getIp() {
      return this.ip;
   }

   public void setIp(HostIpConfig var1) {
      this.ip = var1;
   }

   public String getMac() {
      return this.mac;
   }

   public void setMac(String var1) {
      this.mac = var1;
   }

   public DistributedVirtualSwitchPortConnection getDistributedVirtualPort() {
      return this.distributedVirtualPort;
   }

   public void setDistributedVirtualPort(DistributedVirtualSwitchPortConnection var1) {
      this.distributedVirtualPort = var1;
   }

   public String getPortgroup() {
      return this.portgroup;
   }

   public void setPortgroup(String var1) {
      this.portgroup = var1;
   }

   public Integer getMtu() {
      return this.mtu;
   }

   public void setMtu(Integer var1) {
      this.mtu = var1;
   }

   public Boolean isTsoEnabled() {
      return this.tsoEnabled;
   }

   public void setTsoEnabled(Boolean var1) {
      this.tsoEnabled = var1;
   }

   public String getNetStackInstanceKey() {
      return this.netStackInstanceKey;
   }

   public void setNetStackInstanceKey(String var1) {
      this.netStackInstanceKey = var1;
   }

   public HostVirtualNicOpaqueNetworkSpec getOpaqueNetwork() {
      return this.opaqueNetwork;
   }

   public void setOpaqueNetwork(HostVirtualNicOpaqueNetworkSpec var1) {
      this.opaqueNetwork = var1;
   }

   public String getExternalId() {
      return this.externalId;
   }

   public void setExternalId(String var1) {
      this.externalId = var1;
   }

   public String getPinnedPnic() {
      return this.pinnedPnic;
   }

   public void setPinnedPnic(String var1) {
      this.pinnedPnic = var1;
   }

   public HostVirtualNicIpRouteSpec getIpRouteSpec() {
      return this.ipRouteSpec;
   }

   public void setIpRouteSpec(HostVirtualNicIpRouteSpec var1) {
      this.ipRouteSpec = var1;
   }
}
