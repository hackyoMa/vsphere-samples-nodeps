package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostNetCapabilities",
   propOrder = {"canSetPhysicalNicLinkSpeed", "supportsNicTeaming", "nicTeamingPolicy", "supportsVlan", "usesServiceConsoleNic", "supportsNetworkHints", "maxPortGroupsPerVswitch", "vswitchConfigSupported", "vnicConfigSupported", "ipRouteConfigSupported", "dnsConfigSupported", "dhcpOnVnicSupported", "ipV6Supported"}
)
public class HostNetCapabilities extends DynamicData {
   protected boolean canSetPhysicalNicLinkSpeed;
   protected boolean supportsNicTeaming;
   protected List<String> nicTeamingPolicy;
   protected boolean supportsVlan;
   protected boolean usesServiceConsoleNic;
   protected boolean supportsNetworkHints;
   protected Integer maxPortGroupsPerVswitch;
   protected boolean vswitchConfigSupported;
   protected boolean vnicConfigSupported;
   protected boolean ipRouteConfigSupported;
   protected boolean dnsConfigSupported;
   protected boolean dhcpOnVnicSupported;
   protected Boolean ipV6Supported;

   public boolean isCanSetPhysicalNicLinkSpeed() {
      return this.canSetPhysicalNicLinkSpeed;
   }

   public void setCanSetPhysicalNicLinkSpeed(boolean var1) {
      this.canSetPhysicalNicLinkSpeed = var1;
   }

   public boolean isSupportsNicTeaming() {
      return this.supportsNicTeaming;
   }

   public void setSupportsNicTeaming(boolean var1) {
      this.supportsNicTeaming = var1;
   }

   public List<String> getNicTeamingPolicy() {
      if (this.nicTeamingPolicy == null) {
         this.nicTeamingPolicy = new ArrayList();
      }

      return this.nicTeamingPolicy;
   }

   public boolean isSupportsVlan() {
      return this.supportsVlan;
   }

   public void setSupportsVlan(boolean var1) {
      this.supportsVlan = var1;
   }

   public boolean isUsesServiceConsoleNic() {
      return this.usesServiceConsoleNic;
   }

   public void setUsesServiceConsoleNic(boolean var1) {
      this.usesServiceConsoleNic = var1;
   }

   public boolean isSupportsNetworkHints() {
      return this.supportsNetworkHints;
   }

   public void setSupportsNetworkHints(boolean var1) {
      this.supportsNetworkHints = var1;
   }

   public Integer getMaxPortGroupsPerVswitch() {
      return this.maxPortGroupsPerVswitch;
   }

   public void setMaxPortGroupsPerVswitch(Integer var1) {
      this.maxPortGroupsPerVswitch = var1;
   }

   public boolean isVswitchConfigSupported() {
      return this.vswitchConfigSupported;
   }

   public void setVswitchConfigSupported(boolean var1) {
      this.vswitchConfigSupported = var1;
   }

   public boolean isVnicConfigSupported() {
      return this.vnicConfigSupported;
   }

   public void setVnicConfigSupported(boolean var1) {
      this.vnicConfigSupported = var1;
   }

   public boolean isIpRouteConfigSupported() {
      return this.ipRouteConfigSupported;
   }

   public void setIpRouteConfigSupported(boolean var1) {
      this.ipRouteConfigSupported = var1;
   }

   public boolean isDnsConfigSupported() {
      return this.dnsConfigSupported;
   }

   public void setDnsConfigSupported(boolean var1) {
      this.dnsConfigSupported = var1;
   }

   public boolean isDhcpOnVnicSupported() {
      return this.dhcpOnVnicSupported;
   }

   public void setDhcpOnVnicSupported(boolean var1) {
      this.dhcpOnVnicSupported = var1;
   }

   public Boolean isIpV6Supported() {
      return this.ipV6Supported;
   }

   public void setIpV6Supported(Boolean var1) {
      this.ipV6Supported = var1;
   }
}
