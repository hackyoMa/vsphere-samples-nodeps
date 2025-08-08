package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "GuestNicInfo",
   propOrder = {"network", "ipAddress", "macAddress", "connected", "deviceConfigId", "dnsConfig", "ipConfig", "netBIOSConfig"}
)
public class GuestNicInfo extends DynamicData {
   protected String network;
   protected List<String> ipAddress;
   protected String macAddress;
   protected boolean connected;
   protected int deviceConfigId;
   protected NetDnsConfigInfo dnsConfig;
   protected NetIpConfigInfo ipConfig;
   protected NetBIOSConfigInfo netBIOSConfig;

   public String getNetwork() {
      return this.network;
   }

   public void setNetwork(String var1) {
      this.network = var1;
   }

   public List<String> getIpAddress() {
      if (this.ipAddress == null) {
         this.ipAddress = new ArrayList();
      }

      return this.ipAddress;
   }

   public String getMacAddress() {
      return this.macAddress;
   }

   public void setMacAddress(String var1) {
      this.macAddress = var1;
   }

   public boolean isConnected() {
      return this.connected;
   }

   public void setConnected(boolean var1) {
      this.connected = var1;
   }

   public int getDeviceConfigId() {
      return this.deviceConfigId;
   }

   public void setDeviceConfigId(int var1) {
      this.deviceConfigId = var1;
   }

   public NetDnsConfigInfo getDnsConfig() {
      return this.dnsConfig;
   }

   public void setDnsConfig(NetDnsConfigInfo var1) {
      this.dnsConfig = var1;
   }

   public NetIpConfigInfo getIpConfig() {
      return this.ipConfig;
   }

   public void setIpConfig(NetIpConfigInfo var1) {
      this.ipConfig = var1;
   }

   public NetBIOSConfigInfo getNetBIOSConfig() {
      return this.netBIOSConfig;
   }

   public void setNetBIOSConfig(NetBIOSConfigInfo var1) {
      this.netBIOSConfig = var1;
   }
}
