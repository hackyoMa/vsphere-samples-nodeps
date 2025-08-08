package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "TaskInfoState"
)
@XmlEnum
public enum TaskInfoState {
   @XmlEnumValue("queued")
   QUEUED("queued"),
   @XmlEnumValue("running")
   RUNNING("running"),
   @XmlEnumValue("success")
   SUCCESS("success"),
   @XmlEnumValue("error")
   ERROR("error");

   private final String value;

   private TaskInfoState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static TaskInfoState fromValue(String var0) {
      TaskInfoState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         TaskInfoState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
