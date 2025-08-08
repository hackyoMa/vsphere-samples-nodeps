package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "NvdimmInterleaveSetState"
)
@XmlEnum
public enum NvdimmInterleaveSetState {
   @XmlEnumValue("invalid")
   INVALID("invalid"),
   @XmlEnumValue("active")
   ACTIVE("active");

   private final String value;

   private NvdimmInterleaveSetState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static NvdimmInterleaveSetState fromValue(String var0) {
      NvdimmInterleaveSetState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         NvdimmInterleaveSetState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
