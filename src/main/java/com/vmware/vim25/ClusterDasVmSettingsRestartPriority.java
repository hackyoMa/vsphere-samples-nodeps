package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ClusterDasVmSettingsRestartPriority"
)
@XmlEnum
public enum ClusterDasVmSettingsRestartPriority {
   @XmlEnumValue("disabled")
   DISABLED("disabled"),
   @XmlEnumValue("lowest")
   LOWEST("lowest"),
   @XmlEnumValue("low")
   LOW("low"),
   @XmlEnumValue("medium")
   MEDIUM("medium"),
   @XmlEnumValue("high")
   HIGH("high"),
   @XmlEnumValue("highest")
   HIGHEST("highest"),
   @XmlEnumValue("clusterRestartPriority")
   CLUSTER_RESTART_PRIORITY("clusterRestartPriority");

   private final String value;

   private ClusterDasVmSettingsRestartPriority(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ClusterDasVmSettingsRestartPriority fromValue(String var0) {
      ClusterDasVmSettingsRestartPriority[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ClusterDasVmSettingsRestartPriority var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
