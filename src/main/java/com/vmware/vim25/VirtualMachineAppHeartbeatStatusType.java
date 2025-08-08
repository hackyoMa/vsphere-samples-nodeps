package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineAppHeartbeatStatusType"
)
@XmlEnum
public enum VirtualMachineAppHeartbeatStatusType {
   @XmlEnumValue("appStatusGray")
   APP_STATUS_GRAY("appStatusGray"),
   @XmlEnumValue("appStatusGreen")
   APP_STATUS_GREEN("appStatusGreen"),
   @XmlEnumValue("appStatusRed")
   APP_STATUS_RED("appStatusRed");

   private final String value;

   private VirtualMachineAppHeartbeatStatusType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineAppHeartbeatStatusType fromValue(String var0) {
      VirtualMachineAppHeartbeatStatusType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineAppHeartbeatStatusType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
