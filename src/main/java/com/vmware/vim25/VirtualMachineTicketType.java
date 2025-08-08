package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineTicketType"
)
@XmlEnum
public enum VirtualMachineTicketType {
   @XmlEnumValue("mks")
   MKS("mks"),
   @XmlEnumValue("device")
   DEVICE("device"),
   @XmlEnumValue("guestControl")
   GUEST_CONTROL("guestControl"),
   @XmlEnumValue("webmks")
   WEBMKS("webmks"),
   @XmlEnumValue("guestIntegrity")
   GUEST_INTEGRITY("guestIntegrity");

   private final String value;

   private VirtualMachineTicketType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineTicketType fromValue(String var0) {
      VirtualMachineTicketType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineTicketType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
