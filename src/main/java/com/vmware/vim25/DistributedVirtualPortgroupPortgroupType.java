package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "DistributedVirtualPortgroupPortgroupType"
)
@XmlEnum
public enum DistributedVirtualPortgroupPortgroupType {
   @XmlEnumValue("earlyBinding")
   EARLY_BINDING("earlyBinding"),
   @XmlEnumValue("lateBinding")
   LATE_BINDING("lateBinding"),
   @XmlEnumValue("ephemeral")
   EPHEMERAL("ephemeral");

   private final String value;

   private DistributedVirtualPortgroupPortgroupType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static DistributedVirtualPortgroupPortgroupType fromValue(String var0) {
      DistributedVirtualPortgroupPortgroupType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         DistributedVirtualPortgroupPortgroupType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
