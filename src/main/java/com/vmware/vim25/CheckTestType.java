package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "CheckTestType"
)
@XmlEnum
public enum CheckTestType {
   @XmlEnumValue("sourceTests")
   SOURCE_TESTS("sourceTests"),
   @XmlEnumValue("hostTests")
   HOST_TESTS("hostTests"),
   @XmlEnumValue("resourcePoolTests")
   RESOURCE_POOL_TESTS("resourcePoolTests"),
   @XmlEnumValue("datastoreTests")
   DATASTORE_TESTS("datastoreTests"),
   @XmlEnumValue("networkTests")
   NETWORK_TESTS("networkTests");

   private final String value;

   private CheckTestType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static CheckTestType fromValue(String var0) {
      CheckTestType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         CheckTestType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
