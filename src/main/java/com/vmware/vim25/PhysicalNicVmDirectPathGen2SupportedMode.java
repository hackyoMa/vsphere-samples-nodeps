package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "PhysicalNicVmDirectPathGen2SupportedMode"
)
@XmlEnum
public enum PhysicalNicVmDirectPathGen2SupportedMode {
   @XmlEnumValue("upt")
   UPT("upt");

   private final String value;

   private PhysicalNicVmDirectPathGen2SupportedMode(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static PhysicalNicVmDirectPathGen2SupportedMode fromValue(String var0) {
      PhysicalNicVmDirectPathGen2SupportedMode[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         PhysicalNicVmDirectPathGen2SupportedMode var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
