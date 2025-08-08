package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "EntityImportType"
)
@XmlEnum
public enum EntityImportType {
   @XmlEnumValue("createEntityWithNewIdentifier")
   CREATE_ENTITY_WITH_NEW_IDENTIFIER("createEntityWithNewIdentifier"),
   @XmlEnumValue("createEntityWithOriginalIdentifier")
   CREATE_ENTITY_WITH_ORIGINAL_IDENTIFIER("createEntityWithOriginalIdentifier"),
   @XmlEnumValue("applyToEntitySpecified")
   APPLY_TO_ENTITY_SPECIFIED("applyToEntitySpecified");

   private final String value;

   private EntityImportType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static EntityImportType fromValue(String var0) {
      EntityImportType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         EntityImportType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
