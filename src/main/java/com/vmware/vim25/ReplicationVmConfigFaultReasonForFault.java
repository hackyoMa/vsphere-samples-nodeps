package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ReplicationVmConfigFaultReasonForFault"
)
@XmlEnum
public enum ReplicationVmConfigFaultReasonForFault {
   @XmlEnumValue("incompatibleHwVersion")
   INCOMPATIBLE_HW_VERSION("incompatibleHwVersion"),
   @XmlEnumValue("invalidVmReplicationId")
   INVALID_VM_REPLICATION_ID("invalidVmReplicationId"),
   @XmlEnumValue("invalidGenerationNumber")
   INVALID_GENERATION_NUMBER("invalidGenerationNumber"),
   @XmlEnumValue("outOfBoundsRpoValue")
   OUT_OF_BOUNDS_RPO_VALUE("outOfBoundsRpoValue"),
   @XmlEnumValue("invalidDestinationIpAddress")
   INVALID_DESTINATION_IP_ADDRESS("invalidDestinationIpAddress"),
   @XmlEnumValue("invalidDestinationPort")
   INVALID_DESTINATION_PORT("invalidDestinationPort"),
   @XmlEnumValue("invalidExtraVmOptions")
   INVALID_EXTRA_VM_OPTIONS("invalidExtraVmOptions"),
   @XmlEnumValue("staleGenerationNumber")
   STALE_GENERATION_NUMBER("staleGenerationNumber"),
   @XmlEnumValue("reconfigureVmReplicationIdNotAllowed")
   RECONFIGURE_VM_REPLICATION_ID_NOT_ALLOWED("reconfigureVmReplicationIdNotAllowed"),
   @XmlEnumValue("cannotRetrieveVmReplicationConfiguration")
   CANNOT_RETRIEVE_VM_REPLICATION_CONFIGURATION("cannotRetrieveVmReplicationConfiguration"),
   @XmlEnumValue("replicationAlreadyEnabled")
   REPLICATION_ALREADY_ENABLED("replicationAlreadyEnabled"),
   @XmlEnumValue("invalidPriorConfiguration")
   INVALID_PRIOR_CONFIGURATION("invalidPriorConfiguration"),
   @XmlEnumValue("replicationNotEnabled")
   REPLICATION_NOT_ENABLED("replicationNotEnabled"),
   @XmlEnumValue("replicationConfigurationFailed")
   REPLICATION_CONFIGURATION_FAILED("replicationConfigurationFailed"),
   @XmlEnumValue("encryptedVm")
   ENCRYPTED_VM("encryptedVm"),
   @XmlEnumValue("invalidThumbprint")
   INVALID_THUMBPRINT("invalidThumbprint"),
   @XmlEnumValue("incompatibleDevice")
   INCOMPATIBLE_DEVICE("incompatibleDevice");

   private final String value;

   private ReplicationVmConfigFaultReasonForFault(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ReplicationVmConfigFaultReasonForFault fromValue(String var0) {
      ReplicationVmConfigFaultReasonForFault[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ReplicationVmConfigFaultReasonForFault var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
