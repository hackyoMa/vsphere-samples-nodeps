package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostUnresolvedVmfsExtentUnresolvedReason"
)
@XmlEnum
public enum HostUnresolvedVmfsExtentUnresolvedReason {
   @XmlEnumValue("diskIdMismatch")
   DISK_ID_MISMATCH("diskIdMismatch"),
   @XmlEnumValue("uuidConflict")
   UUID_CONFLICT("uuidConflict");

   private final String value;

   private HostUnresolvedVmfsExtentUnresolvedReason(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostUnresolvedVmfsExtentUnresolvedReason fromValue(String var0) {
      HostUnresolvedVmfsExtentUnresolvedReason[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostUnresolvedVmfsExtentUnresolvedReason var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
