package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "EventCategory"
)
@XmlEnum
public enum EventCategory {
   @XmlEnumValue("info")
   INFO("info"),
   @XmlEnumValue("warning")
   WARNING("warning"),
   @XmlEnumValue("error")
   ERROR("error"),
   @XmlEnumValue("user")
   USER("user");

   private final String value;

   private EventCategory(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static EventCategory fromValue(String var0) {
      EventCategory[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         EventCategory var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
