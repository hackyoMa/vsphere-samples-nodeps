package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineConfigInfoNpivWwnType"
)
@XmlEnum
public enum VirtualMachineConfigInfoNpivWwnType {
   @XmlEnumValue("vc")
   VC("vc"),
   @XmlEnumValue("host")
   HOST("host"),
   @XmlEnumValue("external")
   EXTERNAL("external");

   private final String value;

   private VirtualMachineConfigInfoNpivWwnType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineConfigInfoNpivWwnType fromValue(String var0) {
      VirtualMachineConfigInfoNpivWwnType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineConfigInfoNpivWwnType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
