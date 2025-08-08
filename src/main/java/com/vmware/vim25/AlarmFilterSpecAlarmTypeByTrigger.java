package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "AlarmFilterSpecAlarmTypeByTrigger"
)
@XmlEnum
public enum AlarmFilterSpecAlarmTypeByTrigger {
   @XmlEnumValue("triggerTypeAll")
   TRIGGER_TYPE_ALL("triggerTypeAll"),
   @XmlEnumValue("triggerTypeEvent")
   TRIGGER_TYPE_EVENT("triggerTypeEvent"),
   @XmlEnumValue("triggerTypeMetric")
   TRIGGER_TYPE_METRIC("triggerTypeMetric");

   private final String value;

   private AlarmFilterSpecAlarmTypeByTrigger(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static AlarmFilterSpecAlarmTypeByTrigger fromValue(String var0) {
      AlarmFilterSpecAlarmTypeByTrigger[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         AlarmFilterSpecAlarmTypeByTrigger var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
