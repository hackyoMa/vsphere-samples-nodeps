package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "RecommendationReasonCode"
)
@XmlEnum
public enum RecommendationReasonCode {
   @XmlEnumValue("fairnessCpuAvg")
   FAIRNESS_CPU_AVG("fairnessCpuAvg"),
   @XmlEnumValue("fairnessMemAvg")
   FAIRNESS_MEM_AVG("fairnessMemAvg"),
   @XmlEnumValue("jointAffin")
   JOINT_AFFIN("jointAffin"),
   @XmlEnumValue("antiAffin")
   ANTI_AFFIN("antiAffin"),
   @XmlEnumValue("hostMaint")
   HOST_MAINT("hostMaint"),
   @XmlEnumValue("enterStandby")
   ENTER_STANDBY("enterStandby"),
   @XmlEnumValue("reservationCpu")
   RESERVATION_CPU("reservationCpu"),
   @XmlEnumValue("reservationMem")
   RESERVATION_MEM("reservationMem"),
   @XmlEnumValue("powerOnVm")
   POWER_ON_VM("powerOnVm"),
   @XmlEnumValue("powerSaving")
   POWER_SAVING("powerSaving"),
   @XmlEnumValue("increaseCapacity")
   INCREASE_CAPACITY("increaseCapacity"),
   @XmlEnumValue("checkResource")
   CHECK_RESOURCE("checkResource"),
   @XmlEnumValue("unreservedCapacity")
   UNRESERVED_CAPACITY("unreservedCapacity"),
   @XmlEnumValue("vmHostHardAffinity")
   VM_HOST_HARD_AFFINITY("vmHostHardAffinity"),
   @XmlEnumValue("vmHostSoftAffinity")
   VM_HOST_SOFT_AFFINITY("vmHostSoftAffinity"),
   @XmlEnumValue("balanceDatastoreSpaceUsage")
   BALANCE_DATASTORE_SPACE_USAGE("balanceDatastoreSpaceUsage"),
   @XmlEnumValue("balanceDatastoreIOLoad")
   BALANCE_DATASTORE_IO_LOAD("balanceDatastoreIOLoad"),
   @XmlEnumValue("balanceDatastoreIOPSReservation")
   BALANCE_DATASTORE_IOPS_RESERVATION("balanceDatastoreIOPSReservation"),
   @XmlEnumValue("datastoreMaint")
   DATASTORE_MAINT("datastoreMaint"),
   @XmlEnumValue("virtualDiskJointAffin")
   VIRTUAL_DISK_JOINT_AFFIN("virtualDiskJointAffin"),
   @XmlEnumValue("virtualDiskAntiAffin")
   VIRTUAL_DISK_ANTI_AFFIN("virtualDiskAntiAffin"),
   @XmlEnumValue("datastoreSpaceOutage")
   DATASTORE_SPACE_OUTAGE("datastoreSpaceOutage"),
   @XmlEnumValue("storagePlacement")
   STORAGE_PLACEMENT("storagePlacement"),
   @XmlEnumValue("iolbDisabledInternal")
   IOLB_DISABLED_INTERNAL("iolbDisabledInternal"),
   @XmlEnumValue("xvmotionPlacement")
   XVMOTION_PLACEMENT("xvmotionPlacement"),
   @XmlEnumValue("networkBandwidthReservation")
   NETWORK_BANDWIDTH_RESERVATION("networkBandwidthReservation"),
   @XmlEnumValue("hostInDegradation")
   HOST_IN_DEGRADATION("hostInDegradation"),
   @XmlEnumValue("hostExitDegradation")
   HOST_EXIT_DEGRADATION("hostExitDegradation"),
   @XmlEnumValue("maxVmsConstraint")
   MAX_VMS_CONSTRAINT("maxVmsConstraint"),
   @XmlEnumValue("ftConstraints")
   FT_CONSTRAINTS("ftConstraints");

   private final String value;

   private RecommendationReasonCode(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static RecommendationReasonCode fromValue(String var0) {
      RecommendationReasonCode[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         RecommendationReasonCode var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
