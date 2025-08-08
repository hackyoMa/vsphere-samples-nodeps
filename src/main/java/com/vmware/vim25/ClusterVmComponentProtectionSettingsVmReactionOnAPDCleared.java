package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ClusterVmComponentProtectionSettingsVmReactionOnAPDCleared"
)
@XmlEnum
public enum ClusterVmComponentProtectionSettingsVmReactionOnAPDCleared {
   @XmlEnumValue("none")
   NONE("none"),
   @XmlEnumValue("reset")
   RESET("reset"),
   @XmlEnumValue("useClusterDefault")
   USE_CLUSTER_DEFAULT("useClusterDefault");

   private final String value;

   private ClusterVmComponentProtectionSettingsVmReactionOnAPDCleared(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ClusterVmComponentProtectionSettingsVmReactionOnAPDCleared fromValue(String var0) {
      ClusterVmComponentProtectionSettingsVmReactionOnAPDCleared[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ClusterVmComponentProtectionSettingsVmReactionOnAPDCleared var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
