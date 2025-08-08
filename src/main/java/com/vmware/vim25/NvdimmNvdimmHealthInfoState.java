package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "NvdimmNvdimmHealthInfoState"
)
@XmlEnum
public enum NvdimmNvdimmHealthInfoState {
   @XmlEnumValue("normal")
   NORMAL("normal"),
   @XmlEnumValue("error")
   ERROR("error");

   private final String value;

   private NvdimmNvdimmHealthInfoState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static NvdimmNvdimmHealthInfoState fromValue(String var0) {
      NvdimmNvdimmHealthInfoState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         NvdimmNvdimmHealthInfoState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
