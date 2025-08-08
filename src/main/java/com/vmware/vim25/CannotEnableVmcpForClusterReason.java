package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "CannotEnableVmcpForClusterReason"
)
@XmlEnum
public enum CannotEnableVmcpForClusterReason {
   @XmlEnumValue("APDTimeoutDisabled")
   APD_TIMEOUT_DISABLED("APDTimeoutDisabled"),
   @XmlEnumValue("IncompatibleHostVersion")
   INCOMPATIBLE_HOST_VERSION("IncompatibleHostVersion");

   private final String value;

   private CannotEnableVmcpForClusterReason(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static CannotEnableVmcpForClusterReason fromValue(String var0) {
      CannotEnableVmcpForClusterReason[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         CannotEnableVmcpForClusterReason var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
