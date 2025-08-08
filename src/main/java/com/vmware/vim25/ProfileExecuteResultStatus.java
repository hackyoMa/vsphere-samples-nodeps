package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ProfileExecuteResultStatus"
)
@XmlEnum
public enum ProfileExecuteResultStatus {
   @XmlEnumValue("success")
   SUCCESS("success"),
   @XmlEnumValue("needInput")
   NEED_INPUT("needInput"),
   @XmlEnumValue("error")
   ERROR("error");

   private final String value;

   private ProfileExecuteResultStatus(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ProfileExecuteResultStatus fromValue(String var0) {
      ProfileExecuteResultStatus[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ProfileExecuteResultStatus var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
