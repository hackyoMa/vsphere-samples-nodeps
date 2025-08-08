package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ClusterVmReadinessReadyCondition"
)
@XmlEnum
public enum ClusterVmReadinessReadyCondition {
   @XmlEnumValue("none")
   NONE("none"),
   @XmlEnumValue("poweredOn")
   POWERED_ON("poweredOn"),
   @XmlEnumValue("guestHbStatusGreen")
   GUEST_HB_STATUS_GREEN("guestHbStatusGreen"),
   @XmlEnumValue("appHbStatusGreen")
   APP_HB_STATUS_GREEN("appHbStatusGreen"),
   @XmlEnumValue("useClusterDefault")
   USE_CLUSTER_DEFAULT("useClusterDefault");

   private final String value;

   private ClusterVmReadinessReadyCondition(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ClusterVmReadinessReadyCondition fromValue(String var0) {
      ClusterVmReadinessReadyCondition[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ClusterVmReadinessReadyCondition var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
