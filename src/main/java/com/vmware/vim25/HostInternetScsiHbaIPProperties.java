package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostInternetScsiHbaIPProperties",
   propOrder = {"mac", "address", "dhcpConfigurationEnabled", "subnetMask", "defaultGateway", "primaryDnsServerAddress", "alternateDnsServerAddress", "ipv6Address", "ipv6SubnetMask", "ipv6DefaultGateway", "arpRedirectEnabled", "mtu", "jumboFramesEnabled", "ipv4Enabled", "ipv6Enabled", "ipv6Properties"}
)
public class HostInternetScsiHbaIPProperties extends DynamicData {
   protected String mac;
   protected String address;
   protected boolean dhcpConfigurationEnabled;
   protected String subnetMask;
   protected String defaultGateway;
   protected String primaryDnsServerAddress;
   protected String alternateDnsServerAddress;
   protected String ipv6Address;
   protected String ipv6SubnetMask;
   protected String ipv6DefaultGateway;
   protected Boolean arpRedirectEnabled;
   protected Integer mtu;
   protected Boolean jumboFramesEnabled;
   protected Boolean ipv4Enabled;
   protected Boolean ipv6Enabled;
   @XmlElement(
      name = "ipv6properties"
   )
   protected HostInternetScsiHbaIPv6Properties ipv6Properties;

   public String getMac() {
      return this.mac;
   }

   public void setMac(String var1) {
      this.mac = var1;
   }

   public String getAddress() {
      return this.address;
   }

   public void setAddress(String var1) {
      this.address = var1;
   }

   public boolean isDhcpConfigurationEnabled() {
      return this.dhcpConfigurationEnabled;
   }

   public void setDhcpConfigurationEnabled(boolean var1) {
      this.dhcpConfigurationEnabled = var1;
   }

   public String getSubnetMask() {
      return this.subnetMask;
   }

   public void setSubnetMask(String var1) {
      this.subnetMask = var1;
   }

   public String getDefaultGateway() {
      return this.defaultGateway;
   }

   public void setDefaultGateway(String var1) {
      this.defaultGateway = var1;
   }

   public String getPrimaryDnsServerAddress() {
      return this.primaryDnsServerAddress;
   }

   public void setPrimaryDnsServerAddress(String var1) {
      this.primaryDnsServerAddress = var1;
   }

   public String getAlternateDnsServerAddress() {
      return this.alternateDnsServerAddress;
   }

   public void setAlternateDnsServerAddress(String var1) {
      this.alternateDnsServerAddress = var1;
   }

   public String getIpv6Address() {
      return this.ipv6Address;
   }

   public void setIpv6Address(String var1) {
      this.ipv6Address = var1;
   }

   public String getIpv6SubnetMask() {
      return this.ipv6SubnetMask;
   }

   public void setIpv6SubnetMask(String var1) {
      this.ipv6SubnetMask = var1;
   }

   public String getIpv6DefaultGateway() {
      return this.ipv6DefaultGateway;
   }

   public void setIpv6DefaultGateway(String var1) {
      this.ipv6DefaultGateway = var1;
   }

   public Boolean isArpRedirectEnabled() {
      return this.arpRedirectEnabled;
   }

   public void setArpRedirectEnabled(Boolean var1) {
      this.arpRedirectEnabled = var1;
   }

   public Integer getMtu() {
      return this.mtu;
   }

   public void setMtu(Integer var1) {
      this.mtu = var1;
   }

   public Boolean isJumboFramesEnabled() {
      return this.jumboFramesEnabled;
   }

   public void setJumboFramesEnabled(Boolean var1) {
      this.jumboFramesEnabled = var1;
   }

   public Boolean isIpv4Enabled() {
      return this.ipv4Enabled;
   }

   public void setIpv4Enabled(Boolean var1) {
      this.ipv4Enabled = var1;
   }

   public Boolean isIpv6Enabled() {
      return this.ipv6Enabled;
   }

   public void setIpv6Enabled(Boolean var1) {
      this.ipv6Enabled = var1;
   }

   public HostInternetScsiHbaIPv6Properties getIpv6Properties() {
      return this.ipv6Properties;
   }

   public void setIpv6Properties(HostInternetScsiHbaIPv6Properties var1) {
      this.ipv6Properties = var1;
   }
}
