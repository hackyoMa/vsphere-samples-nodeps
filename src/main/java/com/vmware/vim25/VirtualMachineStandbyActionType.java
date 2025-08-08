package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineStandbyActionType"
)
@XmlEnum
public enum VirtualMachineStandbyActionType {
   @XmlEnumValue("checkpoint")
   CHECKPOINT("checkpoint"),
   @XmlEnumValue("powerOnSuspend")
   POWER_ON_SUSPEND("powerOnSuspend");

   private final String value;

   private VirtualMachineStandbyActionType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineStandbyActionType fromValue(String var0) {
      VirtualMachineStandbyActionType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineStandbyActionType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
