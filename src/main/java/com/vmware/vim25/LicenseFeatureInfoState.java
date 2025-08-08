package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "LicenseFeatureInfoState"
)
@XmlEnum
public enum LicenseFeatureInfoState {
   @XmlEnumValue("enabled")
   ENABLED("enabled"),
   @XmlEnumValue("disabled")
   DISABLED("disabled"),
   @XmlEnumValue("optional")
   OPTIONAL("optional");

   private final String value;

   private LicenseFeatureInfoState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static LicenseFeatureInfoState fromValue(String var0) {
      LicenseFeatureInfoState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         LicenseFeatureInfoState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
