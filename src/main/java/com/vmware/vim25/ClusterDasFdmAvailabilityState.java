package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ClusterDasFdmAvailabilityState"
)
@XmlEnum
public enum ClusterDasFdmAvailabilityState {
   @XmlEnumValue("uninitialized")
   UNINITIALIZED("uninitialized"),
   @XmlEnumValue("election")
   ELECTION("election"),
   @XmlEnumValue("master")
   MASTER("master"),
   @XmlEnumValue("connectedToMaster")
   CONNECTED_TO_MASTER("connectedToMaster"),
   @XmlEnumValue("networkPartitionedFromMaster")
   NETWORK_PARTITIONED_FROM_MASTER("networkPartitionedFromMaster"),
   @XmlEnumValue("networkIsolated")
   NETWORK_ISOLATED("networkIsolated"),
   @XmlEnumValue("hostDown")
   HOST_DOWN("hostDown"),
   @XmlEnumValue("initializationError")
   INITIALIZATION_ERROR("initializationError"),
   @XmlEnumValue("uninitializationError")
   UNINITIALIZATION_ERROR("uninitializationError"),
   @XmlEnumValue("fdmUnreachable")
   FDM_UNREACHABLE("fdmUnreachable");

   private final String value;

   private ClusterDasFdmAvailabilityState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ClusterDasFdmAvailabilityState fromValue(String var0) {
      ClusterDasFdmAvailabilityState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ClusterDasFdmAvailabilityState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
