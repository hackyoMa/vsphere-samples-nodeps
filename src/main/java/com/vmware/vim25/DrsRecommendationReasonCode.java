package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "DrsRecommendationReasonCode"
)
@XmlEnum
public enum DrsRecommendationReasonCode {
   @XmlEnumValue("fairnessCpuAvg")
   FAIRNESS_CPU_AVG("fairnessCpuAvg"),
   @XmlEnumValue("fairnessMemAvg")
   FAIRNESS_MEM_AVG("fairnessMemAvg"),
   @XmlEnumValue("jointAffin")
   JOINT_AFFIN("jointAffin"),
   @XmlEnumValue("antiAffin")
   ANTI_AFFIN("antiAffin"),
   @XmlEnumValue("hostMaint")
   HOST_MAINT("hostMaint");

   private final String value;

   private DrsRecommendationReasonCode(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static DrsRecommendationReasonCode fromValue(String var0) {
      DrsRecommendationReasonCode[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         DrsRecommendationReasonCode var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
