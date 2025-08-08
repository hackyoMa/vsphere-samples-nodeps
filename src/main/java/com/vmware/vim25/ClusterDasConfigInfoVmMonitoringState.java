package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ClusterDasConfigInfoVmMonitoringState"
)
@XmlEnum
public enum ClusterDasConfigInfoVmMonitoringState {
   @XmlEnumValue("vmMonitoringDisabled")
   VM_MONITORING_DISABLED("vmMonitoringDisabled"),
   @XmlEnumValue("vmMonitoringOnly")
   VM_MONITORING_ONLY("vmMonitoringOnly"),
   @XmlEnumValue("vmAndAppMonitoring")
   VM_AND_APP_MONITORING("vmAndAppMonitoring");

   private final String value;

   private ClusterDasConfigInfoVmMonitoringState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ClusterDasConfigInfoVmMonitoringState fromValue(String var0) {
      ClusterDasConfigInfoVmMonitoringState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ClusterDasConfigInfoVmMonitoringState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
