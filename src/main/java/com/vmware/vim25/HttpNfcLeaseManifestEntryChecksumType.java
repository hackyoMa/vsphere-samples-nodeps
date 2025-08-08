package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HttpNfcLeaseManifestEntryChecksumType"
)
@XmlEnum
public enum HttpNfcLeaseManifestEntryChecksumType {
   @XmlEnumValue("sha1")
   SHA_1("sha1"),
   @XmlEnumValue("sha256")
   SHA_256("sha256");

   private final String value;

   private HttpNfcLeaseManifestEntryChecksumType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HttpNfcLeaseManifestEntryChecksumType fromValue(String var0) {
      HttpNfcLeaseManifestEntryChecksumType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HttpNfcLeaseManifestEntryChecksumType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
