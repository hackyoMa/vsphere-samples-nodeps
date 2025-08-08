package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "GuestInfoAppStateType"
)
@XmlEnum
public enum GuestInfoAppStateType {
   @XmlEnumValue("none")
   NONE("none"),
   @XmlEnumValue("appStateOk")
   APP_STATE_OK("appStateOk"),
   @XmlEnumValue("appStateNeedReset")
   APP_STATE_NEED_RESET("appStateNeedReset");

   private final String value;

   private GuestInfoAppStateType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static GuestInfoAppStateType fromValue(String var0) {
      GuestInfoAppStateType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         GuestInfoAppStateType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
