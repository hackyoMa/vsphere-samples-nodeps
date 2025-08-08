package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NetDhcpConfigInfo",
   propOrder = {"ipv6", "ipv4"}
)
public class NetDhcpConfigInfo extends DynamicData {
   protected NetDhcpConfigInfoDhcpOptions ipv6;
   protected NetDhcpConfigInfoDhcpOptions ipv4;

   public NetDhcpConfigInfoDhcpOptions getIpv6() {
      return this.ipv6;
   }

   public void setIpv6(NetDhcpConfigInfoDhcpOptions var1) {
      this.ipv6 = var1;
   }

   public NetDhcpConfigInfoDhcpOptions getIpv4() {
      return this.ipv4;
   }

   public void setIpv4(NetDhcpConfigInfoDhcpOptions var1) {
      this.ipv4 = var1;
   }
}
