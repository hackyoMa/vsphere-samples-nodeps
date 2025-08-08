package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineFaultToleranceType"
)
@XmlEnum
public enum VirtualMachineFaultToleranceType {
   @XmlEnumValue("unset")
   UNSET("unset"),
   @XmlEnumValue("recordReplay")
   RECORD_REPLAY("recordReplay"),
   @XmlEnumValue("checkpointing")
   CHECKPOINTING("checkpointing");

   private final String value;

   private VirtualMachineFaultToleranceType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineFaultToleranceType fromValue(String var0) {
      VirtualMachineFaultToleranceType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineFaultToleranceType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
