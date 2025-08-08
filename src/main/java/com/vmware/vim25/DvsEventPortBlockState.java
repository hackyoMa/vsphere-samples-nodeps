package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "DvsEventPortBlockState"
)
@XmlEnum
public enum DvsEventPortBlockState {
   @XmlEnumValue("unset")
   UNSET("unset"),
   @XmlEnumValue("blocked")
   BLOCKED("blocked"),
   @XmlEnumValue("unblocked")
   UNBLOCKED("unblocked"),
   @XmlEnumValue("unknown")
   UNKNOWN("unknown");

   private final String value;

   private DvsEventPortBlockState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static DvsEventPortBlockState fromValue(String var0) {
      DvsEventPortBlockState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         DvsEventPortBlockState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
