package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostIncompatibleForRecordReplayReason"
)
@XmlEnum
public enum HostIncompatibleForRecordReplayReason {
   @XmlEnumValue("product")
   PRODUCT("product"),
   @XmlEnumValue("processor")
   PROCESSOR("processor");

   private final String value;

   private HostIncompatibleForRecordReplayReason(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostIncompatibleForRecordReplayReason fromValue(String var0) {
      HostIncompatibleForRecordReplayReason[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostIncompatibleForRecordReplayReason var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
