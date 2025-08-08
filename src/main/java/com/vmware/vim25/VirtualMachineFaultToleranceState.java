package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineFaultToleranceState"
)
@XmlEnum
public enum VirtualMachineFaultToleranceState {
   @XmlEnumValue("notConfigured")
   NOT_CONFIGURED("notConfigured"),
   @XmlEnumValue("disabled")
   DISABLED("disabled"),
   @XmlEnumValue("enabled")
   ENABLED("enabled"),
   @XmlEnumValue("needSecondary")
   NEED_SECONDARY("needSecondary"),
   @XmlEnumValue("starting")
   STARTING("starting"),
   @XmlEnumValue("running")
   RUNNING("running");

   private final String value;

   private VirtualMachineFaultToleranceState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineFaultToleranceState fromValue(String var0) {
      VirtualMachineFaultToleranceState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineFaultToleranceState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
