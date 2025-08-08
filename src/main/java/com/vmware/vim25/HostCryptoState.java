package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostCryptoState"
)
@XmlEnum
public enum HostCryptoState {
   @XmlEnumValue("incapable")
   INCAPABLE("incapable"),
   @XmlEnumValue("prepared")
   PREPARED("prepared"),
   @XmlEnumValue("safe")
   SAFE("safe");

   private final String value;

   private HostCryptoState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostCryptoState fromValue(String var0) {
      HostCryptoState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostCryptoState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
