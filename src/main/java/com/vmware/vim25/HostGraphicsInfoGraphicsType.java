package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostGraphicsInfoGraphicsType"
)
@XmlEnum
public enum HostGraphicsInfoGraphicsType {
   @XmlEnumValue("basic")
   BASIC("basic"),
   @XmlEnumValue("shared")
   SHARED("shared"),
   @XmlEnumValue("direct")
   DIRECT("direct"),
   @XmlEnumValue("sharedDirect")
   SHARED_DIRECT("sharedDirect");

   private final String value;

   private HostGraphicsInfoGraphicsType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostGraphicsInfoGraphicsType fromValue(String var0) {
      HostGraphicsInfoGraphicsType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostGraphicsInfoGraphicsType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
