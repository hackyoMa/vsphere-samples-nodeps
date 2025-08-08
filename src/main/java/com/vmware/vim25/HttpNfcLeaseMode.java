package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HttpNfcLeaseMode"
)
@XmlEnum
public enum HttpNfcLeaseMode {
   @XmlEnumValue("pushOrGet")
   PUSH_OR_GET("pushOrGet"),
   @XmlEnumValue("pull")
   PULL("pull");

   private final String value;

   private HttpNfcLeaseMode(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HttpNfcLeaseMode fromValue(String var0) {
      HttpNfcLeaseMode[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HttpNfcLeaseMode var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
