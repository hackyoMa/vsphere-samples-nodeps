package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineConfigSpecEncryptedVMotionModes"
)
@XmlEnum
public enum VirtualMachineConfigSpecEncryptedVMotionModes {
   @XmlEnumValue("disabled")
   DISABLED("disabled"),
   @XmlEnumValue("opportunistic")
   OPPORTUNISTIC("opportunistic"),
   @XmlEnumValue("required")
   REQUIRED("required");

   private final String value;

   private VirtualMachineConfigSpecEncryptedVMotionModes(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineConfigSpecEncryptedVMotionModes fromValue(String var0) {
      VirtualMachineConfigSpecEncryptedVMotionModes[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineConfigSpecEncryptedVMotionModes var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
