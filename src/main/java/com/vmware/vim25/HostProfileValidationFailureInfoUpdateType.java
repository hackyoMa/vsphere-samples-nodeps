package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostProfileValidationFailureInfoUpdateType"
)
@XmlEnum
public enum HostProfileValidationFailureInfoUpdateType {
   @XmlEnumValue("HostBased")
   HOST_BASED("HostBased"),
   @XmlEnumValue("Import")
   IMPORT("Import"),
   @XmlEnumValue("Edit")
   EDIT("Edit"),
   @XmlEnumValue("Compose")
   COMPOSE("Compose");

   private final String value;

   private HostProfileValidationFailureInfoUpdateType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostProfileValidationFailureInfoUpdateType fromValue(String var0) {
      HostProfileValidationFailureInfoUpdateType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostProfileValidationFailureInfoUpdateType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
