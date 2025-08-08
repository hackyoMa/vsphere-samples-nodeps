package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "DistributedVirtualPortgroupMetaTagName"
)
@XmlEnum
public enum DistributedVirtualPortgroupMetaTagName {
   @XmlEnumValue("dvsName")
   DVS_NAME("dvsName"),
   @XmlEnumValue("portgroupName")
   PORTGROUP_NAME("portgroupName"),
   @XmlEnumValue("portIndex")
   PORT_INDEX("portIndex");

   private final String value;

   private DistributedVirtualPortgroupMetaTagName(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static DistributedVirtualPortgroupMetaTagName fromValue(String var0) {
      DistributedVirtualPortgroupMetaTagName[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         DistributedVirtualPortgroupMetaTagName var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
