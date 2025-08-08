package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ObjectUpdateKind"
)
@XmlEnum
public enum ObjectUpdateKind {
   @XmlEnumValue("modify")
   MODIFY("modify"),
   @XmlEnumValue("enter")
   ENTER("enter"),
   @XmlEnumValue("leave")
   LEAVE("leave");

   private final String value;

   private ObjectUpdateKind(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ObjectUpdateKind fromValue(String var0) {
      ObjectUpdateKind[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ObjectUpdateKind var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
