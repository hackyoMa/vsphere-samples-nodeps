package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ValidateMigrationTestType"
)
@XmlEnum
public enum ValidateMigrationTestType {
   @XmlEnumValue("sourceTests")
   SOURCE_TESTS("sourceTests"),
   @XmlEnumValue("compatibilityTests")
   COMPATIBILITY_TESTS("compatibilityTests"),
   @XmlEnumValue("diskAccessibilityTests")
   DISK_ACCESSIBILITY_TESTS("diskAccessibilityTests"),
   @XmlEnumValue("resourceTests")
   RESOURCE_TESTS("resourceTests");

   private final String value;

   private ValidateMigrationTestType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ValidateMigrationTestType fromValue(String var0) {
      ValidateMigrationTestType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ValidateMigrationTestType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
