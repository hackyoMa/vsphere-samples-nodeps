package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VchaState"
)
@XmlEnum
public enum VchaState {
   @XmlEnumValue("configured")
   CONFIGURED("configured"),
   @XmlEnumValue("notConfigured")
   NOT_CONFIGURED("notConfigured"),
   @XmlEnumValue("invalid")
   INVALID("invalid"),
   @XmlEnumValue("prepared")
   PREPARED("prepared");

   private final String value;

   private VchaState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VchaState fromValue(String var0) {
      VchaState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VchaState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
