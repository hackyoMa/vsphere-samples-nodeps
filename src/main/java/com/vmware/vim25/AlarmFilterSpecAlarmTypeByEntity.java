package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "AlarmFilterSpecAlarmTypeByEntity"
)
@XmlEnum
public enum AlarmFilterSpecAlarmTypeByEntity {
   @XmlEnumValue("entityTypeAll")
   ENTITY_TYPE_ALL("entityTypeAll"),
   @XmlEnumValue("entityTypeHost")
   ENTITY_TYPE_HOST("entityTypeHost"),
   @XmlEnumValue("entityTypeVm")
   ENTITY_TYPE_VM("entityTypeVm");

   private final String value;

   private AlarmFilterSpecAlarmTypeByEntity(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static AlarmFilterSpecAlarmTypeByEntity fromValue(String var0) {
      AlarmFilterSpecAlarmTypeByEntity[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         AlarmFilterSpecAlarmTypeByEntity var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
