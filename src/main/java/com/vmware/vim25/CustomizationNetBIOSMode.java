package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "CustomizationNetBIOSMode"
)
@XmlEnum
public enum CustomizationNetBIOSMode {
   @XmlEnumValue("enableNetBIOSViaDhcp")
   ENABLE_NET_BIOS_VIA_DHCP("enableNetBIOSViaDhcp"),
   @XmlEnumValue("enableNetBIOS")
   ENABLE_NET_BIOS("enableNetBIOS"),
   @XmlEnumValue("disableNetBIOS")
   DISABLE_NET_BIOS("disableNetBIOS");

   private final String value;

   private CustomizationNetBIOSMode(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static CustomizationNetBIOSMode fromValue(String var0) {
      CustomizationNetBIOSMode[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         CustomizationNetBIOSMode var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
