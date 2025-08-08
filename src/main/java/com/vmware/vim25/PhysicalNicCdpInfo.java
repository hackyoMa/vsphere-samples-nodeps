package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PhysicalNicCdpInfo",
   propOrder = {"cdpVersion", "timeout", "ttl", "samples", "devId", "address", "portId", "deviceCapability", "softwareVersion", "hardwarePlatform", "ipPrefix", "ipPrefixLen", "vlan", "fullDuplex", "mtu", "systemName", "systemOID", "mgmtAddr", "location"}
)
public class PhysicalNicCdpInfo extends DynamicData {
   protected Integer cdpVersion;
   protected Integer timeout;
   protected Integer ttl;
   protected Integer samples;
   protected String devId;
   protected String address;
   protected String portId;
   protected PhysicalNicCdpDeviceCapability deviceCapability;
   protected String softwareVersion;
   protected String hardwarePlatform;
   protected String ipPrefix;
   protected Integer ipPrefixLen;
   protected Integer vlan;
   protected Boolean fullDuplex;
   protected Integer mtu;
   protected String systemName;
   protected String systemOID;
   protected String mgmtAddr;
   protected String location;

   public Integer getCdpVersion() {
      return this.cdpVersion;
   }

   public void setCdpVersion(Integer var1) {
      this.cdpVersion = var1;
   }

   public Integer getTimeout() {
      return this.timeout;
   }

   public void setTimeout(Integer var1) {
      this.timeout = var1;
   }

   public Integer getTtl() {
      return this.ttl;
   }

   public void setTtl(Integer var1) {
      this.ttl = var1;
   }

   public Integer getSamples() {
      return this.samples;
   }

   public void setSamples(Integer var1) {
      this.samples = var1;
   }

   public String getDevId() {
      return this.devId;
   }

   public void setDevId(String var1) {
      this.devId = var1;
   }

   public String getAddress() {
      return this.address;
   }

   public void setAddress(String var1) {
      this.address = var1;
   }

   public String getPortId() {
      return this.portId;
   }

   public void setPortId(String var1) {
      this.portId = var1;
   }

   public PhysicalNicCdpDeviceCapability getDeviceCapability() {
      return this.deviceCapability;
   }

   public void setDeviceCapability(PhysicalNicCdpDeviceCapability var1) {
      this.deviceCapability = var1;
   }

   public String getSoftwareVersion() {
      return this.softwareVersion;
   }

   public void setSoftwareVersion(String var1) {
      this.softwareVersion = var1;
   }

   public String getHardwarePlatform() {
      return this.hardwarePlatform;
   }

   public void setHardwarePlatform(String var1) {
      this.hardwarePlatform = var1;
   }

   public String getIpPrefix() {
      return this.ipPrefix;
   }

   public void setIpPrefix(String var1) {
      this.ipPrefix = var1;
   }

   public Integer getIpPrefixLen() {
      return this.ipPrefixLen;
   }

   public void setIpPrefixLen(Integer var1) {
      this.ipPrefixLen = var1;
   }

   public Integer getVlan() {
      return this.vlan;
   }

   public void setVlan(Integer var1) {
      this.vlan = var1;
   }

   public Boolean isFullDuplex() {
      return this.fullDuplex;
   }

   public void setFullDuplex(Boolean var1) {
      this.fullDuplex = var1;
   }

   public Integer getMtu() {
      return this.mtu;
   }

   public void setMtu(Integer var1) {
      this.mtu = var1;
   }

   public String getSystemName() {
      return this.systemName;
   }

   public void setSystemName(String var1) {
      this.systemName = var1;
   }

   public String getSystemOID() {
      return this.systemOID;
   }

   public void setSystemOID(String var1) {
      this.systemOID = var1;
   }

   public String getMgmtAddr() {
      return this.mgmtAddr;
   }

   public void setMgmtAddr(String var1) {
      this.mgmtAddr = var1;
   }

   public String getLocation() {
      return this.location;
   }

   public void setLocation(String var1) {
      this.location = var1;
   }
}
