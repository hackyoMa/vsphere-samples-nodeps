package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "GuestRegKeyWowSpec"
)
@XmlEnum
public enum GuestRegKeyWowSpec {
   @XmlEnumValue("WOWNative")
   WOW_NATIVE("WOWNative"),
   @XmlEnumValue("WOW32")
   WOW_32("WOW32"),
   @XmlEnumValue("WOW64")
   WOW_64("WOW64");

   private final String value;

   private GuestRegKeyWowSpec(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static GuestRegKeyWowSpec fromValue(String var0) {
      GuestRegKeyWowSpec[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         GuestRegKeyWowSpec var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
