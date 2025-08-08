package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineVideoCardUse3dRenderer"
)
@XmlEnum
public enum VirtualMachineVideoCardUse3DRenderer {
   @XmlEnumValue("automatic")
   AUTOMATIC("automatic"),
   @XmlEnumValue("software")
   SOFTWARE("software"),
   @XmlEnumValue("hardware")
   HARDWARE("hardware");

   private final String value;

   private VirtualMachineVideoCardUse3DRenderer(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineVideoCardUse3DRenderer fromValue(String var0) {
      VirtualMachineVideoCardUse3DRenderer[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineVideoCardUse3DRenderer var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
