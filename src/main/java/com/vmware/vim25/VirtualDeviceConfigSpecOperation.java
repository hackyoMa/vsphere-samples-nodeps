package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualDeviceConfigSpecOperation"
)
@XmlEnum
public enum VirtualDeviceConfigSpecOperation {
   @XmlEnumValue("add")
   ADD("add"),
   @XmlEnumValue("remove")
   REMOVE("remove"),
   @XmlEnumValue("edit")
   EDIT("edit");

   private final String value;

   private VirtualDeviceConfigSpecOperation(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualDeviceConfigSpecOperation fromValue(String var0) {
      VirtualDeviceConfigSpecOperation[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualDeviceConfigSpecOperation var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
