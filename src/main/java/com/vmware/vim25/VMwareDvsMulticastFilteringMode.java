package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VMwareDvsMulticastFilteringMode"
)
@XmlEnum
public enum VMwareDvsMulticastFilteringMode {
   @XmlEnumValue("legacyFiltering")
   LEGACY_FILTERING("legacyFiltering"),
   @XmlEnumValue("snooping")
   SNOOPING("snooping");

   private final String value;

   private VMwareDvsMulticastFilteringMode(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VMwareDvsMulticastFilteringMode fromValue(String var0) {
      VMwareDvsMulticastFilteringMode[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VMwareDvsMulticastFilteringMode var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
