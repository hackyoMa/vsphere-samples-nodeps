package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "DasConfigFaultDasConfigFaultReason"
)
@XmlEnum
public enum DasConfigFaultDasConfigFaultReason {
   @XmlEnumValue("HostNetworkMisconfiguration")
   HOST_NETWORK_MISCONFIGURATION("HostNetworkMisconfiguration"),
   @XmlEnumValue("HostMisconfiguration")
   HOST_MISCONFIGURATION("HostMisconfiguration"),
   @XmlEnumValue("InsufficientPrivileges")
   INSUFFICIENT_PRIVILEGES("InsufficientPrivileges"),
   @XmlEnumValue("NoPrimaryAgentAvailable")
   NO_PRIMARY_AGENT_AVAILABLE("NoPrimaryAgentAvailable"),
   @XmlEnumValue("Other")
   OTHER("Other"),
   @XmlEnumValue("NoDatastoresConfigured")
   NO_DATASTORES_CONFIGURED("NoDatastoresConfigured"),
   @XmlEnumValue("CreateConfigVvolFailed")
   CREATE_CONFIG_VVOL_FAILED("CreateConfigVvolFailed"),
   @XmlEnumValue("VSanNotSupportedOnHost")
   V_SAN_NOT_SUPPORTED_ON_HOST("VSanNotSupportedOnHost"),
   @XmlEnumValue("DasNetworkMisconfiguration")
   DAS_NETWORK_MISCONFIGURATION("DasNetworkMisconfiguration");

   private final String value;

   private DasConfigFaultDasConfigFaultReason(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static DasConfigFaultDasConfigFaultReason fromValue(String var0) {
      DasConfigFaultDasConfigFaultReason[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         DasConfigFaultDasConfigFaultReason var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
