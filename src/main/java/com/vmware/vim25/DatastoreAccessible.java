package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "DatastoreAccessible"
)
@XmlEnum
public enum DatastoreAccessible {
   @XmlEnumValue("True")
   TRUE("True"),
   @XmlEnumValue("False")
   FALSE("False");

   private final String value;

   private DatastoreAccessible(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static DatastoreAccessible fromValue(String var0) {
      DatastoreAccessible[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         DatastoreAccessible var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
