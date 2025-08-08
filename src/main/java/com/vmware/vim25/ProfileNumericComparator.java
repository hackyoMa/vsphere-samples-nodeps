package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ProfileNumericComparator"
)
@XmlEnum
public enum ProfileNumericComparator {
   @XmlEnumValue("lessThan")
   LESS_THAN("lessThan"),
   @XmlEnumValue("lessThanEqual")
   LESS_THAN_EQUAL("lessThanEqual"),
   @XmlEnumValue("equal")
   EQUAL("equal"),
   @XmlEnumValue("notEqual")
   NOT_EQUAL("notEqual"),
   @XmlEnumValue("greaterThanEqual")
   GREATER_THAN_EQUAL("greaterThanEqual"),
   @XmlEnumValue("greaterThan")
   GREATER_THAN("greaterThan");

   private final String value;

   private ProfileNumericComparator(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ProfileNumericComparator fromValue(String var0) {
      ProfileNumericComparator[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ProfileNumericComparator var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
