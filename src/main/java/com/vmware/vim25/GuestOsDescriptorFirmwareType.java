package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "GuestOsDescriptorFirmwareType"
)
@XmlEnum
public enum GuestOsDescriptorFirmwareType {
   @XmlEnumValue("bios")
   BIOS("bios"),
   @XmlEnumValue("efi")
   EFI("efi");

   private final String value;

   private GuestOsDescriptorFirmwareType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static GuestOsDescriptorFirmwareType fromValue(String var0) {
      GuestOsDescriptorFirmwareType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         GuestOsDescriptorFirmwareType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
