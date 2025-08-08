package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ScsiDiskType"
)
@XmlEnum
public enum ScsiDiskType {
   @XmlEnumValue("native512")
   NATIVE_512("native512"),
   @XmlEnumValue("emulated512")
   EMULATED_512("emulated512"),
   @XmlEnumValue("native4k")
   NATIVE_4_K("native4k"),
   @XmlEnumValue("SoftwareEmulated4k")
   SOFTWARE_EMULATED_4_K("SoftwareEmulated4k"),
   @XmlEnumValue("unknown")
   UNKNOWN("unknown");

   private final String value;

   private ScsiDiskType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ScsiDiskType fromValue(String var0) {
      ScsiDiskType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ScsiDiskType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
