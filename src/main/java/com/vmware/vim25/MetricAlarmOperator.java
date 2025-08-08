package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "MetricAlarmOperator"
)
@XmlEnum
public enum MetricAlarmOperator {
   @XmlEnumValue("isAbove")
   IS_ABOVE("isAbove"),
   @XmlEnumValue("isBelow")
   IS_BELOW("isBelow");

   private final String value;

   private MetricAlarmOperator(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static MetricAlarmOperator fromValue(String var0) {
      MetricAlarmOperator[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         MetricAlarmOperator var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
