package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "GuestStackInfo",
   propOrder = {"dnsConfig", "ipRouteConfig", "ipStackConfig", "dhcpConfig"}
)
public class GuestStackInfo extends DynamicData {
   protected NetDnsConfigInfo dnsConfig;
   protected NetIpRouteConfigInfo ipRouteConfig;
   protected List<KeyValue> ipStackConfig;
   protected NetDhcpConfigInfo dhcpConfig;

   public NetDnsConfigInfo getDnsConfig() {
      return this.dnsConfig;
   }

   public void setDnsConfig(NetDnsConfigInfo var1) {
      this.dnsConfig = var1;
   }

   public NetIpRouteConfigInfo getIpRouteConfig() {
      return this.ipRouteConfig;
   }

   public void setIpRouteConfig(NetIpRouteConfigInfo var1) {
      this.ipRouteConfig = var1;
   }

   public List<KeyValue> getIpStackConfig() {
      if (this.ipStackConfig == null) {
         this.ipStackConfig = new ArrayList();
      }

      return this.ipStackConfig;
   }

   public NetDhcpConfigInfo getDhcpConfig() {
      return this.dhcpConfig;
   }

   public void setDhcpConfig(NetDhcpConfigInfo var1) {
      this.dhcpConfig = var1;
   }
}
