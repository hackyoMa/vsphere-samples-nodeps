package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "LicenseReservationInfoState"
)
@XmlEnum
public enum LicenseReservationInfoState {
   @XmlEnumValue("notUsed")
   NOT_USED("notUsed"),
   @XmlEnumValue("noLicense")
   NO_LICENSE("noLicense"),
   @XmlEnumValue("unlicensedUse")
   UNLICENSED_USE("unlicensedUse"),
   @XmlEnumValue("licensed")
   LICENSED("licensed");

   private final String value;

   private LicenseReservationInfoState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static LicenseReservationInfoState fromValue(String var0) {
      LicenseReservationInfoState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         LicenseReservationInfoState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
