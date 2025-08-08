package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostImageAcceptanceLevel"
)
@XmlEnum
public enum HostImageAcceptanceLevel {
   @XmlEnumValue("vmware_certified")
   VMWARE_CERTIFIED("vmware_certified"),
   @XmlEnumValue("vmware_accepted")
   VMWARE_ACCEPTED("vmware_accepted"),
   @XmlEnumValue("partner")
   PARTNER("partner"),
   @XmlEnumValue("community")
   COMMUNITY("community");

   private final String value;

   private HostImageAcceptanceLevel(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostImageAcceptanceLevel fromValue(String var0) {
      HostImageAcceptanceLevel[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostImageAcceptanceLevel var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
