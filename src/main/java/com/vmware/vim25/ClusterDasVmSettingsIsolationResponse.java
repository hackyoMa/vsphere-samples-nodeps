package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ClusterDasVmSettingsIsolationResponse"
)
@XmlEnum
public enum ClusterDasVmSettingsIsolationResponse {
   @XmlEnumValue("none")
   NONE("none"),
   @XmlEnumValue("powerOff")
   POWER_OFF("powerOff"),
   @XmlEnumValue("shutdown")
   SHUTDOWN("shutdown"),
   @XmlEnumValue("clusterIsolationResponse")
   CLUSTER_ISOLATION_RESPONSE("clusterIsolationResponse");

   private final String value;

   private ClusterDasVmSettingsIsolationResponse(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ClusterDasVmSettingsIsolationResponse fromValue(String var0) {
      ClusterDasVmSettingsIsolationResponse[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ClusterDasVmSettingsIsolationResponse var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
