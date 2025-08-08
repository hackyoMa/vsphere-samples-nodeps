package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostServicePolicy"
)
@XmlEnum
public enum HostServicePolicy {
   @XmlEnumValue("on")
   ON("on"),
   @XmlEnumValue("automatic")
   AUTOMATIC("automatic"),
   @XmlEnumValue("off")
   OFF("off");

   private final String value;

   private HostServicePolicy(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostServicePolicy fromValue(String var0) {
      HostServicePolicy[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostServicePolicy var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
