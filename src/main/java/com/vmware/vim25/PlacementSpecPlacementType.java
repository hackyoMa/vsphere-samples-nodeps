package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "PlacementSpecPlacementType"
)
@XmlEnum
public enum PlacementSpecPlacementType {
   @XmlEnumValue("create")
   CREATE("create"),
   @XmlEnumValue("reconfigure")
   RECONFIGURE("reconfigure"),
   @XmlEnumValue("relocate")
   RELOCATE("relocate"),
   @XmlEnumValue("clone")
   CLONE("clone");

   private final String value;

   private PlacementSpecPlacementType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static PlacementSpecPlacementType fromValue(String var0) {
      PlacementSpecPlacementType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         PlacementSpecPlacementType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
