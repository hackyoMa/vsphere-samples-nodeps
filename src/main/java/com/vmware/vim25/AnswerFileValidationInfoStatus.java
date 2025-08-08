package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "AnswerFileValidationInfoStatus"
)
@XmlEnum
public enum AnswerFileValidationInfoStatus {
   @XmlEnumValue("success")
   SUCCESS("success"),
   @XmlEnumValue("failed")
   FAILED("failed"),
   @XmlEnumValue("failed_defaults")
   FAILED_DEFAULTS("failed_defaults");

   private final String value;

   private AnswerFileValidationInfoStatus(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static AnswerFileValidationInfoStatus fromValue(String var0) {
      AnswerFileValidationInfoStatus[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         AnswerFileValidationInfoStatus var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
