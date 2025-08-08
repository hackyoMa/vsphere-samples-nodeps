package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineBootOptionsNetworkBootProtocolType"
)
@XmlEnum
public enum VirtualMachineBootOptionsNetworkBootProtocolType {
   @XmlEnumValue("ipv4")
   IPV_4("ipv4"),
   @XmlEnumValue("ipv6")
   IPV_6("ipv6");

   private final String value;

   private VirtualMachineBootOptionsNetworkBootProtocolType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineBootOptionsNetworkBootProtocolType fromValue(String var0) {
      VirtualMachineBootOptionsNetworkBootProtocolType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineBootOptionsNetworkBootProtocolType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
