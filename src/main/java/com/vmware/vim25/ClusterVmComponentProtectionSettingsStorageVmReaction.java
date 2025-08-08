package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ClusterVmComponentProtectionSettingsStorageVmReaction"
)
@XmlEnum
public enum ClusterVmComponentProtectionSettingsStorageVmReaction {
   @XmlEnumValue("disabled")
   DISABLED("disabled"),
   @XmlEnumValue("warning")
   WARNING("warning"),
   @XmlEnumValue("restartConservative")
   RESTART_CONSERVATIVE("restartConservative"),
   @XmlEnumValue("restartAggressive")
   RESTART_AGGRESSIVE("restartAggressive"),
   @XmlEnumValue("clusterDefault")
   CLUSTER_DEFAULT("clusterDefault");

   private final String value;

   private ClusterVmComponentProtectionSettingsStorageVmReaction(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ClusterVmComponentProtectionSettingsStorageVmReaction fromValue(String var0) {
      ClusterVmComponentProtectionSettingsStorageVmReaction[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ClusterVmComponentProtectionSettingsStorageVmReaction var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
