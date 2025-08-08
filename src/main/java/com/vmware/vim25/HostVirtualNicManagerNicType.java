package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostVirtualNicManagerNicType"
)
@XmlEnum
public enum HostVirtualNicManagerNicType {
   @XmlEnumValue("vmotion")
   VMOTION("vmotion"),
   @XmlEnumValue("faultToleranceLogging")
   FAULT_TOLERANCE_LOGGING("faultToleranceLogging"),
   @XmlEnumValue("vSphereReplication")
   V_SPHERE_REPLICATION("vSphereReplication"),
   @XmlEnumValue("vSphereReplicationNFC")
   V_SPHERE_REPLICATION_NFC("vSphereReplicationNFC"),
   @XmlEnumValue("management")
   MANAGEMENT("management"),
   @XmlEnumValue("vsan")
   VSAN("vsan"),
   @XmlEnumValue("vSphereProvisioning")
   V_SPHERE_PROVISIONING("vSphereProvisioning"),
   @XmlEnumValue("vsanWitness")
   VSAN_WITNESS("vsanWitness");

   private final String value;

   private HostVirtualNicManagerNicType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostVirtualNicManagerNicType fromValue(String var0) {
      HostVirtualNicManagerNicType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostVirtualNicManagerNicType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
