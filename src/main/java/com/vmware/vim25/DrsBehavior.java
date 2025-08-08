package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "DrsBehavior"
)
@XmlEnum
public enum DrsBehavior {
   @XmlEnumValue("manual")
   MANUAL("manual"),
   @XmlEnumValue("partiallyAutomated")
   PARTIALLY_AUTOMATED("partiallyAutomated"),
   @XmlEnumValue("fullyAutomated")
   FULLY_AUTOMATED("fullyAutomated");

   private final String value;

   private DrsBehavior(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static DrsBehavior fromValue(String var0) {
      DrsBehavior[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         DrsBehavior var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
