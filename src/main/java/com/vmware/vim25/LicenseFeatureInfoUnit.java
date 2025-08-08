package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "LicenseFeatureInfoUnit"
)
@XmlEnum
public enum LicenseFeatureInfoUnit {
   @XmlEnumValue("host")
   HOST("host"),
   @XmlEnumValue("cpuCore")
   CPU_CORE("cpuCore"),
   @XmlEnumValue("cpuPackage")
   CPU_PACKAGE("cpuPackage"),
   @XmlEnumValue("server")
   SERVER("server"),
   @XmlEnumValue("vm")
   VM("vm");

   private final String value;

   private LicenseFeatureInfoUnit(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static LicenseFeatureInfoUnit fromValue(String var0) {
      LicenseFeatureInfoUnit[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         LicenseFeatureInfoUnit var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
