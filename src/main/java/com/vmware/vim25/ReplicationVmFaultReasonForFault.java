package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ReplicationVmFaultReasonForFault"
)
@XmlEnum
public enum ReplicationVmFaultReasonForFault {
   @XmlEnumValue("notConfigured")
   NOT_CONFIGURED("notConfigured"),
   @XmlEnumValue("poweredOff")
   POWERED_OFF("poweredOff"),
   @XmlEnumValue("suspended")
   SUSPENDED("suspended"),
   @XmlEnumValue("poweredOn")
   POWERED_ON("poweredOn"),
   @XmlEnumValue("offlineReplicating")
   OFFLINE_REPLICATING("offlineReplicating"),
   @XmlEnumValue("invalidState")
   INVALID_STATE("invalidState"),
   @XmlEnumValue("invalidInstanceId")
   INVALID_INSTANCE_ID("invalidInstanceId"),
   @XmlEnumValue("closeDiskError")
   CLOSE_DISK_ERROR("closeDiskError"),
   @XmlEnumValue("groupExist")
   GROUP_EXIST("groupExist");

   private final String value;

   private ReplicationVmFaultReasonForFault(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ReplicationVmFaultReasonForFault fromValue(String var0) {
      ReplicationVmFaultReasonForFault[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ReplicationVmFaultReasonForFault var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
