package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "PerfSummaryType"
)
@XmlEnum
public enum PerfSummaryType {
   @XmlEnumValue("average")
   AVERAGE("average"),
   @XmlEnumValue("maximum")
   MAXIMUM("maximum"),
   @XmlEnumValue("minimum")
   MINIMUM("minimum"),
   @XmlEnumValue("latest")
   LATEST("latest"),
   @XmlEnumValue("summation")
   SUMMATION("summation"),
   @XmlEnumValue("none")
   NONE("none");

   private final String value;

   private PerfSummaryType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static PerfSummaryType fromValue(String var0) {
      PerfSummaryType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         PerfSummaryType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
