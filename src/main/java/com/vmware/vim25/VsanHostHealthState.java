package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VsanHostHealthState"
)
@XmlEnum
public enum VsanHostHealthState {
   @XmlEnumValue("unknown")
   UNKNOWN("unknown"),
   @XmlEnumValue("healthy")
   HEALTHY("healthy"),
   @XmlEnumValue("unhealthy")
   UNHEALTHY("unhealthy");

   private final String value;

   private VsanHostHealthState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VsanHostHealthState fromValue(String var0) {
      VsanHostHealthState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VsanHostHealthState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
