package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "NumVirtualCpusIncompatibleReason"
)
@XmlEnum
public enum NumVirtualCpusIncompatibleReason {
   @XmlEnumValue("recordReplay")
   RECORD_REPLAY("recordReplay"),
   @XmlEnumValue("faultTolerance")
   FAULT_TOLERANCE("faultTolerance");

   private final String value;

   private NumVirtualCpusIncompatibleReason(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static NumVirtualCpusIncompatibleReason fromValue(String var0) {
      NumVirtualCpusIncompatibleReason[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         NumVirtualCpusIncompatibleReason var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
