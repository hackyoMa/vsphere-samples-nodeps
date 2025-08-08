package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "TaskFilterSpecRecursionOption"
)
@XmlEnum
public enum TaskFilterSpecRecursionOption {
   @XmlEnumValue("self")
   SELF("self"),
   @XmlEnumValue("children")
   CHILDREN("children"),
   @XmlEnumValue("all")
   ALL("all");

   private final String value;

   private TaskFilterSpecRecursionOption(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static TaskFilterSpecRecursionOption fromValue(String var0) {
      TaskFilterSpecRecursionOption[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         TaskFilterSpecRecursionOption var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
