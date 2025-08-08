package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachinePowerState"
)
@XmlEnum
public enum VirtualMachinePowerState {
   @XmlEnumValue("poweredOff")
   POWERED_OFF("poweredOff"),
   @XmlEnumValue("poweredOn")
   POWERED_ON("poweredOn"),
   @XmlEnumValue("suspended")
   SUSPENDED("suspended");

   private final String value;

   private VirtualMachinePowerState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachinePowerState fromValue(String var0) {
      VirtualMachinePowerState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachinePowerState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
