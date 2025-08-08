package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostAccessMode"
)
@XmlEnum
public enum HostAccessMode {
   @XmlEnumValue("accessNone")
   ACCESS_NONE("accessNone"),
   @XmlEnumValue("accessAdmin")
   ACCESS_ADMIN("accessAdmin"),
   @XmlEnumValue("accessNoAccess")
   ACCESS_NO_ACCESS("accessNoAccess"),
   @XmlEnumValue("accessReadOnly")
   ACCESS_READ_ONLY("accessReadOnly"),
   @XmlEnumValue("accessOther")
   ACCESS_OTHER("accessOther");

   private final String value;

   private HostAccessMode(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostAccessMode fromValue(String var0) {
      HostAccessMode[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostAccessMode var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
