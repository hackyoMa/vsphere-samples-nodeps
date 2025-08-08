package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineConfigInfoSwapPlacementType"
)
@XmlEnum
public enum VirtualMachineConfigInfoSwapPlacementType {
   @XmlEnumValue("inherit")
   INHERIT("inherit"),
   @XmlEnumValue("vmDirectory")
   VM_DIRECTORY("vmDirectory"),
   @XmlEnumValue("hostLocal")
   HOST_LOCAL("hostLocal");

   private final String value;

   private VirtualMachineConfigInfoSwapPlacementType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineConfigInfoSwapPlacementType fromValue(String var0) {
      VirtualMachineConfigInfoSwapPlacementType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineConfigInfoSwapPlacementType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
