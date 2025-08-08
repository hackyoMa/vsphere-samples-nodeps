package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostSystemIdentificationInfoIdentifier"
)
@XmlEnum
public enum HostSystemIdentificationInfoIdentifier {
   @XmlEnumValue("AssetTag")
   ASSET_TAG("AssetTag"),
   @XmlEnumValue("ServiceTag")
   SERVICE_TAG("ServiceTag"),
   @XmlEnumValue("OemSpecificString")
   OEM_SPECIFIC_STRING("OemSpecificString");

   private final String value;

   private HostSystemIdentificationInfoIdentifier(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostSystemIdentificationInfoIdentifier fromValue(String var0) {
      HostSystemIdentificationInfoIdentifier[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostSystemIdentificationInfoIdentifier var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
