package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "EventAlarmExpressionComparisonOperator"
)
@XmlEnum
public enum EventAlarmExpressionComparisonOperator {
   @XmlEnumValue("equals")
   EQUALS("equals"),
   @XmlEnumValue("notEqualTo")
   NOT_EQUAL_TO("notEqualTo"),
   @XmlEnumValue("startsWith")
   STARTS_WITH("startsWith"),
   @XmlEnumValue("doesNotStartWith")
   DOES_NOT_START_WITH("doesNotStartWith"),
   @XmlEnumValue("endsWith")
   ENDS_WITH("endsWith"),
   @XmlEnumValue("doesNotEndWith")
   DOES_NOT_END_WITH("doesNotEndWith");

   private final String value;

   private EventAlarmExpressionComparisonOperator(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static EventAlarmExpressionComparisonOperator fromValue(String var0) {
      EventAlarmExpressionComparisonOperator[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         EventAlarmExpressionComparisonOperator var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
