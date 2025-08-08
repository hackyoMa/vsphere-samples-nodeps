package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineMovePriority"
)
@XmlEnum
public enum VirtualMachineMovePriority {
   @XmlEnumValue("lowPriority")
   LOW_PRIORITY("lowPriority"),
   @XmlEnumValue("highPriority")
   HIGH_PRIORITY("highPriority"),
   @XmlEnumValue("defaultPriority")
   DEFAULT_PRIORITY("defaultPriority");

   private final String value;

   private VirtualMachineMovePriority(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineMovePriority fromValue(String var0) {
      VirtualMachineMovePriority[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineMovePriority var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
