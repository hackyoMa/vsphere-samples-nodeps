package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "SoftwarePackageVibType"
)
@XmlEnum
public enum SoftwarePackageVibType {
   @XmlEnumValue("bootbank")
   BOOTBANK("bootbank"),
   @XmlEnumValue("tools")
   TOOLS("tools"),
   @XmlEnumValue("meta")
   META("meta");

   private final String value;

   private SoftwarePackageVibType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static SoftwarePackageVibType fromValue(String var0) {
      SoftwarePackageVibType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         SoftwarePackageVibType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
