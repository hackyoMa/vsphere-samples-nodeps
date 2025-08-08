package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ManagedEntityStatus"
)
@XmlEnum
public enum ManagedEntityStatus {
   @XmlEnumValue("gray")
   GRAY("gray"),
   @XmlEnumValue("green")
   GREEN("green"),
   @XmlEnumValue("yellow")
   YELLOW("yellow"),
   @XmlEnumValue("red")
   RED("red");

   private final String value;

   private ManagedEntityStatus(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ManagedEntityStatus fromValue(String var0) {
      ManagedEntityStatus[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ManagedEntityStatus var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
