package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostIpConfig",
   propOrder = {"dhcp", "ipAddress", "subnetMask", "ipV6Config"}
)
public class HostIpConfig extends DynamicData {
   protected boolean dhcp;
   protected String ipAddress;
   protected String subnetMask;
   protected HostIpConfigIpV6AddressConfiguration ipV6Config;

   public boolean isDhcp() {
      return this.dhcp;
   }

   public void setDhcp(boolean var1) {
      this.dhcp = var1;
   }

   public String getIpAddress() {
      return this.ipAddress;
   }

   public void setIpAddress(String var1) {
      this.ipAddress = var1;
   }

   public String getSubnetMask() {
      return this.subnetMask;
   }

   public void setSubnetMask(String var1) {
      this.subnetMask = var1;
   }

   public HostIpConfigIpV6AddressConfiguration getIpV6Config() {
      return this.ipV6Config;
   }

   public void setIpV6Config(HostIpConfigIpV6AddressConfiguration var1) {
      this.ipV6Config = var1;
   }
}
