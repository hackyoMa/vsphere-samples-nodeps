package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ClusterHostInfraUpdateHaModeActionOperationType"
)
@XmlEnum
public enum ClusterHostInfraUpdateHaModeActionOperationType {
   @XmlEnumValue("enterQuarantine")
   ENTER_QUARANTINE("enterQuarantine"),
   @XmlEnumValue("exitQuarantine")
   EXIT_QUARANTINE("exitQuarantine"),
   @XmlEnumValue("enterMaintenance")
   ENTER_MAINTENANCE("enterMaintenance");

   private final String value;

   private ClusterHostInfraUpdateHaModeActionOperationType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ClusterHostInfraUpdateHaModeActionOperationType fromValue(String var0) {
      ClusterHostInfraUpdateHaModeActionOperationType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ClusterHostInfraUpdateHaModeActionOperationType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
