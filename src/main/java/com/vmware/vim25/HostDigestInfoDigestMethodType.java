package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostDigestInfoDigestMethodType"
)
@XmlEnum
public enum HostDigestInfoDigestMethodType {
   @XmlEnumValue("SHA1")
   SHA_1("SHA1"),
   @XmlEnumValue("MD5")
   MD_5("MD5"),
   @XmlEnumValue("SHA256")
   SHA_256("SHA256"),
   @XmlEnumValue("SHA384")
   SHA_384("SHA384"),
   @XmlEnumValue("SHA512")
   SHA_512("SHA512"),
   @XmlEnumValue("SM3_256")
   SM_3_256("SM3_256");

   private final String value;

   private HostDigestInfoDigestMethodType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostDigestInfoDigestMethodType fromValue(String var0) {
      HostDigestInfoDigestMethodType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostDigestInfoDigestMethodType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
