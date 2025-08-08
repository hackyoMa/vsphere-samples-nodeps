package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "AutoStartWaitHeartbeatSetting"
)
@XmlEnum
public enum AutoStartWaitHeartbeatSetting {
   @XmlEnumValue("yes")
   YES("yes"),
   @XmlEnumValue("no")
   NO("no"),
   @XmlEnumValue("systemDefault")
   SYSTEM_DEFAULT("systemDefault");

   private final String value;

   private AutoStartWaitHeartbeatSetting(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static AutoStartWaitHeartbeatSetting fromValue(String var0) {
      AutoStartWaitHeartbeatSetting[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         AutoStartWaitHeartbeatSetting var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
