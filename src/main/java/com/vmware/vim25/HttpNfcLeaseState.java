package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HttpNfcLeaseState"
)
@XmlEnum
public enum HttpNfcLeaseState {
   @XmlEnumValue("initializing")
   INITIALIZING("initializing"),
   @XmlEnumValue("ready")
   READY("ready"),
   @XmlEnumValue("done")
   DONE("done"),
   @XmlEnumValue("error")
   ERROR("error");

   private final String value;

   private HttpNfcLeaseState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HttpNfcLeaseState fromValue(String var0) {
      HttpNfcLeaseState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HttpNfcLeaseState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
