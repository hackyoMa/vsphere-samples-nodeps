package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VAppIPAssignmentInfoIpAllocationPolicy"
)
@XmlEnum
public enum VAppIPAssignmentInfoIpAllocationPolicy {
   @XmlEnumValue("dhcpPolicy")
   DHCP_POLICY("dhcpPolicy"),
   @XmlEnumValue("transientPolicy")
   TRANSIENT_POLICY("transientPolicy"),
   @XmlEnumValue("fixedPolicy")
   FIXED_POLICY("fixedPolicy"),
   @XmlEnumValue("fixedAllocatedPolicy")
   FIXED_ALLOCATED_POLICY("fixedAllocatedPolicy");

   private final String value;

   private VAppIPAssignmentInfoIpAllocationPolicy(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VAppIPAssignmentInfoIpAllocationPolicy fromValue(String var0) {
      VAppIPAssignmentInfoIpAllocationPolicy[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VAppIPAssignmentInfoIpAllocationPolicy var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
