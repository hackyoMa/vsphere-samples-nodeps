package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "EntityType"
)
@XmlEnum
public enum EntityType {
   @XmlEnumValue("distributedVirtualSwitch")
   DISTRIBUTED_VIRTUAL_SWITCH("distributedVirtualSwitch"),
   @XmlEnumValue("distributedVirtualPortgroup")
   DISTRIBUTED_VIRTUAL_PORTGROUP("distributedVirtualPortgroup");

   private final String value;

   private EntityType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static EntityType fromValue(String var0) {
      EntityType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         EntityType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
