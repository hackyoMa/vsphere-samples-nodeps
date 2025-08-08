package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ActionParameter"
)
@XmlEnum
public enum ActionParameter {
   @XmlEnumValue("targetName")
   TARGET_NAME("targetName"),
   @XmlEnumValue("alarmName")
   ALARM_NAME("alarmName"),
   @XmlEnumValue("oldStatus")
   OLD_STATUS("oldStatus"),
   @XmlEnumValue("newStatus")
   NEW_STATUS("newStatus"),
   @XmlEnumValue("triggeringSummary")
   TRIGGERING_SUMMARY("triggeringSummary"),
   @XmlEnumValue("declaringSummary")
   DECLARING_SUMMARY("declaringSummary"),
   @XmlEnumValue("eventDescription")
   EVENT_DESCRIPTION("eventDescription"),
   @XmlEnumValue("target")
   TARGET("target"),
   @XmlEnumValue("alarm")
   ALARM("alarm");

   private final String value;

   private ActionParameter(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ActionParameter fromValue(String var0) {
      ActionParameter[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ActionParameter var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
