package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualAppVAppState"
)
@XmlEnum
public enum VirtualAppVAppState {
   @XmlEnumValue("started")
   STARTED("started"),
   @XmlEnumValue("stopped")
   STOPPED("stopped"),
   @XmlEnumValue("starting")
   STARTING("starting"),
   @XmlEnumValue("stopping")
   STOPPING("stopping");

   private final String value;

   private VirtualAppVAppState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualAppVAppState fromValue(String var0) {
      VirtualAppVAppState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualAppVAppState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
