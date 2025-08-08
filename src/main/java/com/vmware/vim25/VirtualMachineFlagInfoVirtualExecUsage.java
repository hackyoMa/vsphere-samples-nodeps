package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineFlagInfoVirtualExecUsage"
)
@XmlEnum
public enum VirtualMachineFlagInfoVirtualExecUsage {
   @XmlEnumValue("hvAuto")
   HV_AUTO("hvAuto"),
   @XmlEnumValue("hvOn")
   HV_ON("hvOn"),
   @XmlEnumValue("hvOff")
   HV_OFF("hvOff");

   private final String value;

   private VirtualMachineFlagInfoVirtualExecUsage(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineFlagInfoVirtualExecUsage fromValue(String var0) {
      VirtualMachineFlagInfoVirtualExecUsage[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineFlagInfoVirtualExecUsage var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
