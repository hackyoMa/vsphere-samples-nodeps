package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "LicenseManagerState"
)
@XmlEnum
public enum LicenseManagerState {
   @XmlEnumValue("initializing")
   INITIALIZING("initializing"),
   @XmlEnumValue("normal")
   NORMAL("normal"),
   @XmlEnumValue("marginal")
   MARGINAL("marginal"),
   @XmlEnumValue("fault")
   FAULT("fault");

   private final String value;

   private LicenseManagerState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static LicenseManagerState fromValue(String var0) {
      LicenseManagerState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         LicenseManagerState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
