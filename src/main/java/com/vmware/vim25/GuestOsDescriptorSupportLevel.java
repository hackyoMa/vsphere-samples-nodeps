package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "GuestOsDescriptorSupportLevel"
)
@XmlEnum
public enum GuestOsDescriptorSupportLevel {
   @XmlEnumValue("experimental")
   EXPERIMENTAL("experimental"),
   @XmlEnumValue("legacy")
   LEGACY("legacy"),
   @XmlEnumValue("terminated")
   TERMINATED("terminated"),
   @XmlEnumValue("supported")
   SUPPORTED("supported"),
   @XmlEnumValue("unsupported")
   UNSUPPORTED("unsupported"),
   @XmlEnumValue("deprecated")
   DEPRECATED("deprecated"),
   @XmlEnumValue("techPreview")
   TECH_PREVIEW("techPreview");

   private final String value;

   private GuestOsDescriptorSupportLevel(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static GuestOsDescriptorSupportLevel fromValue(String var0) {
      GuestOsDescriptorSupportLevel[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         GuestOsDescriptorSupportLevel var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
