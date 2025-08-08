package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VMwareDvsLacpLoadBalanceAlgorithm"
)
@XmlEnum
public enum VMwareDvsLacpLoadBalanceAlgorithm {
   @XmlEnumValue("srcMac")
   SRC_MAC("srcMac"),
   @XmlEnumValue("destMac")
   DEST_MAC("destMac"),
   @XmlEnumValue("srcDestMac")
   SRC_DEST_MAC("srcDestMac"),
   @XmlEnumValue("destIpVlan")
   DEST_IP_VLAN("destIpVlan"),
   @XmlEnumValue("srcIpVlan")
   SRC_IP_VLAN("srcIpVlan"),
   @XmlEnumValue("srcDestIpVlan")
   SRC_DEST_IP_VLAN("srcDestIpVlan"),
   @XmlEnumValue("destTcpUdpPort")
   DEST_TCP_UDP_PORT("destTcpUdpPort"),
   @XmlEnumValue("srcTcpUdpPort")
   SRC_TCP_UDP_PORT("srcTcpUdpPort"),
   @XmlEnumValue("srcDestTcpUdpPort")
   SRC_DEST_TCP_UDP_PORT("srcDestTcpUdpPort"),
   @XmlEnumValue("destIpTcpUdpPort")
   DEST_IP_TCP_UDP_PORT("destIpTcpUdpPort"),
   @XmlEnumValue("srcIpTcpUdpPort")
   SRC_IP_TCP_UDP_PORT("srcIpTcpUdpPort"),
   @XmlEnumValue("srcDestIpTcpUdpPort")
   SRC_DEST_IP_TCP_UDP_PORT("srcDestIpTcpUdpPort"),
   @XmlEnumValue("destIpTcpUdpPortVlan")
   DEST_IP_TCP_UDP_PORT_VLAN("destIpTcpUdpPortVlan"),
   @XmlEnumValue("srcIpTcpUdpPortVlan")
   SRC_IP_TCP_UDP_PORT_VLAN("srcIpTcpUdpPortVlan"),
   @XmlEnumValue("srcDestIpTcpUdpPortVlan")
   SRC_DEST_IP_TCP_UDP_PORT_VLAN("srcDestIpTcpUdpPortVlan"),
   @XmlEnumValue("destIp")
   DEST_IP("destIp"),
   @XmlEnumValue("srcIp")
   SRC_IP("srcIp"),
   @XmlEnumValue("srcDestIp")
   SRC_DEST_IP("srcDestIp"),
   @XmlEnumValue("vlan")
   VLAN("vlan"),
   @XmlEnumValue("srcPortId")
   SRC_PORT_ID("srcPortId");

   private final String value;

   private VMwareDvsLacpLoadBalanceAlgorithm(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VMwareDvsLacpLoadBalanceAlgorithm fromValue(String var0) {
      VMwareDvsLacpLoadBalanceAlgorithm[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VMwareDvsLacpLoadBalanceAlgorithm var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
