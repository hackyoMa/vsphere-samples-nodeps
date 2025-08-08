package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ProfileParameterMetadataRelationType"
)
@XmlEnum
public enum ProfileParameterMetadataRelationType {
   @XmlEnumValue("dynamic_relation")
   DYNAMIC_RELATION("dynamic_relation"),
   @XmlEnumValue("extensible_relation")
   EXTENSIBLE_RELATION("extensible_relation"),
   @XmlEnumValue("localizable_relation")
   LOCALIZABLE_RELATION("localizable_relation"),
   @XmlEnumValue("static_relation")
   STATIC_RELATION("static_relation"),
   @XmlEnumValue("validation_relation")
   VALIDATION_RELATION("validation_relation");

   private final String value;

   private ProfileParameterMetadataRelationType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ProfileParameterMetadataRelationType fromValue(String var0) {
      ProfileParameterMetadataRelationType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ProfileParameterMetadataRelationType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
