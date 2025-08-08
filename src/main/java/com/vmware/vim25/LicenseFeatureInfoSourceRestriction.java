package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "LicenseFeatureInfoSourceRestriction"
)
@XmlEnum
public enum LicenseFeatureInfoSourceRestriction {
   @XmlEnumValue("unrestricted")
   UNRESTRICTED("unrestricted"),
   @XmlEnumValue("served")
   SERVED("served"),
   @XmlEnumValue("file")
   FILE("file");

   private final String value;

   private LicenseFeatureInfoSourceRestriction(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static LicenseFeatureInfoSourceRestriction fromValue(String var0) {
      LicenseFeatureInfoSourceRestriction[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         LicenseFeatureInfoSourceRestriction var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
