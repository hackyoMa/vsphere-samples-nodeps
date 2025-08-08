package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostLicensableResourceKey"
)
@XmlEnum
public enum HostLicensableResourceKey {
   @XmlEnumValue("numCpuPackages")
   NUM_CPU_PACKAGES("numCpuPackages"),
   @XmlEnumValue("numCpuCores")
   NUM_CPU_CORES("numCpuCores"),
   @XmlEnumValue("memorySize")
   MEMORY_SIZE("memorySize"),
   @XmlEnumValue("memoryForVms")
   MEMORY_FOR_VMS("memoryForVms"),
   @XmlEnumValue("numVmsStarted")
   NUM_VMS_STARTED("numVmsStarted"),
   @XmlEnumValue("numVmsStarting")
   NUM_VMS_STARTING("numVmsStarting");

   private final String value;

   private HostLicensableResourceKey(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostLicensableResourceKey fromValue(String var0) {
      HostLicensableResourceKey[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostLicensableResourceKey var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
