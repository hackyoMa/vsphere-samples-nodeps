package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostInternetScsiHbaIPCapabilities",
   propOrder = {"addressSettable", "ipConfigurationMethodSettable", "subnetMaskSettable", "defaultGatewaySettable", "primaryDnsServerAddressSettable", "alternateDnsServerAddressSettable", "ipv6Supported", "arpRedirectSettable", "mtuSettable", "hostNameAsTargetAddress", "nameAliasSettable", "ipv4EnableSettable", "ipv6EnableSettable", "ipv6PrefixLengthSettable", "ipv6PrefixLength", "ipv6DhcpConfigurationSettable", "ipv6LinkLocalAutoConfigurationSettable", "ipv6RouterAdvertisementConfigurationSettable", "ipv6DefaultGatewaySettable", "ipv6MaxStaticAddressesSupported"}
)
public class HostInternetScsiHbaIPCapabilities extends DynamicData {
   protected boolean addressSettable;
   protected boolean ipConfigurationMethodSettable;
   protected boolean subnetMaskSettable;
   protected boolean defaultGatewaySettable;
   protected boolean primaryDnsServerAddressSettable;
   protected boolean alternateDnsServerAddressSettable;
   protected Boolean ipv6Supported;
   protected Boolean arpRedirectSettable;
   protected Boolean mtuSettable;
   protected Boolean hostNameAsTargetAddress;
   protected Boolean nameAliasSettable;
   protected Boolean ipv4EnableSettable;
   protected Boolean ipv6EnableSettable;
   protected Boolean ipv6PrefixLengthSettable;
   protected Integer ipv6PrefixLength;
   protected Boolean ipv6DhcpConfigurationSettable;
   protected Boolean ipv6LinkLocalAutoConfigurationSettable;
   protected Boolean ipv6RouterAdvertisementConfigurationSettable;
   protected Boolean ipv6DefaultGatewaySettable;
   protected Integer ipv6MaxStaticAddressesSupported;

   public boolean isAddressSettable() {
      return this.addressSettable;
   }

   public void setAddressSettable(boolean var1) {
      this.addressSettable = var1;
   }

   public boolean isIpConfigurationMethodSettable() {
      return this.ipConfigurationMethodSettable;
   }

   public void setIpConfigurationMethodSettable(boolean var1) {
      this.ipConfigurationMethodSettable = var1;
   }

   public boolean isSubnetMaskSettable() {
      return this.subnetMaskSettable;
   }

   public void setSubnetMaskSettable(boolean var1) {
      this.subnetMaskSettable = var1;
   }

   public boolean isDefaultGatewaySettable() {
      return this.defaultGatewaySettable;
   }

   public void setDefaultGatewaySettable(boolean var1) {
      this.defaultGatewaySettable = var1;
   }

   public boolean isPrimaryDnsServerAddressSettable() {
      return this.primaryDnsServerAddressSettable;
   }

   public void setPrimaryDnsServerAddressSettable(boolean var1) {
      this.primaryDnsServerAddressSettable = var1;
   }

   public boolean isAlternateDnsServerAddressSettable() {
      return this.alternateDnsServerAddressSettable;
   }

   public void setAlternateDnsServerAddressSettable(boolean var1) {
      this.alternateDnsServerAddressSettable = var1;
   }

   public Boolean isIpv6Supported() {
      return this.ipv6Supported;
   }

   public void setIpv6Supported(Boolean var1) {
      this.ipv6Supported = var1;
   }

   public Boolean isArpRedirectSettable() {
      return this.arpRedirectSettable;
   }

   public void setArpRedirectSettable(Boolean var1) {
      this.arpRedirectSettable = var1;
   }

   public Boolean isMtuSettable() {
      return this.mtuSettable;
   }

   public void setMtuSettable(Boolean var1) {
      this.mtuSettable = var1;
   }

   public Boolean isHostNameAsTargetAddress() {
      return this.hostNameAsTargetAddress;
   }

   public void setHostNameAsTargetAddress(Boolean var1) {
      this.hostNameAsTargetAddress = var1;
   }

   public Boolean isNameAliasSettable() {
      return this.nameAliasSettable;
   }

   public void setNameAliasSettable(Boolean var1) {
      this.nameAliasSettable = var1;
   }

   public Boolean isIpv4EnableSettable() {
      return this.ipv4EnableSettable;
   }

   public void setIpv4EnableSettable(Boolean var1) {
      this.ipv4EnableSettable = var1;
   }

   public Boolean isIpv6EnableSettable() {
      return this.ipv6EnableSettable;
   }

   public void setIpv6EnableSettable(Boolean var1) {
      this.ipv6EnableSettable = var1;
   }

   public Boolean isIpv6PrefixLengthSettable() {
      return this.ipv6PrefixLengthSettable;
   }

   public void setIpv6PrefixLengthSettable(Boolean var1) {
      this.ipv6PrefixLengthSettable = var1;
   }

   public Integer getIpv6PrefixLength() {
      return this.ipv6PrefixLength;
   }

   public void setIpv6PrefixLength(Integer var1) {
      this.ipv6PrefixLength = var1;
   }

   public Boolean isIpv6DhcpConfigurationSettable() {
      return this.ipv6DhcpConfigurationSettable;
   }

   public void setIpv6DhcpConfigurationSettable(Boolean var1) {
      this.ipv6DhcpConfigurationSettable = var1;
   }

   public Boolean isIpv6LinkLocalAutoConfigurationSettable() {
      return this.ipv6LinkLocalAutoConfigurationSettable;
   }

   public void setIpv6LinkLocalAutoConfigurationSettable(Boolean var1) {
      this.ipv6LinkLocalAutoConfigurationSettable = var1;
   }

   public Boolean isIpv6RouterAdvertisementConfigurationSettable() {
      return this.ipv6RouterAdvertisementConfigurationSettable;
   }

   public void setIpv6RouterAdvertisementConfigurationSettable(Boolean var1) {
      this.ipv6RouterAdvertisementConfigurationSettable = var1;
   }

   public Boolean isIpv6DefaultGatewaySettable() {
      return this.ipv6DefaultGatewaySettable;
   }

   public void setIpv6DefaultGatewaySettable(Boolean var1) {
      this.ipv6DefaultGatewaySettable = var1;
   }

   public Integer getIpv6MaxStaticAddressesSupported() {
      return this.ipv6MaxStaticAddressesSupported;
   }

   public void setIpv6MaxStaticAddressesSupported(Integer var1) {
      this.ipv6MaxStaticAddressesSupported = var1;
   }
}
