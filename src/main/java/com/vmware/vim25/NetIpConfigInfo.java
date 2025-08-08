package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NetIpConfigInfo",
   propOrder = {"ipAddress", "dhcp", "autoConfigurationEnabled"}
)
public class NetIpConfigInfo extends DynamicData {
   protected List<NetIpConfigInfoIpAddress> ipAddress;
   protected NetDhcpConfigInfo dhcp;
   protected Boolean autoConfigurationEnabled;

   public List<NetIpConfigInfoIpAddress> getIpAddress() {
      if (this.ipAddress == null) {
         this.ipAddress = new ArrayList();
      }

      return this.ipAddress;
   }

   public NetDhcpConfigInfo getDhcp() {
      return this.dhcp;
   }

   public void setDhcp(NetDhcpConfigInfo var1) {
      this.dhcp = var1;
   }

   public Boolean isAutoConfigurationEnabled() {
      return this.autoConfigurationEnabled;
   }

   public void setAutoConfigurationEnabled(Boolean var1) {
      this.autoConfigurationEnabled = var1;
   }
}
