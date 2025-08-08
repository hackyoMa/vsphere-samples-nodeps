package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualDiskMode"
)
@XmlEnum
public enum VirtualDiskMode {
   @XmlEnumValue("persistent")
   PERSISTENT("persistent"),
   @XmlEnumValue("nonpersistent")
   NONPERSISTENT("nonpersistent"),
   @XmlEnumValue("undoable")
   UNDOABLE("undoable"),
   @XmlEnumValue("independent_persistent")
   INDEPENDENT_PERSISTENT("independent_persistent"),
   @XmlEnumValue("independent_nonpersistent")
   INDEPENDENT_NONPERSISTENT("independent_nonpersistent"),
   @XmlEnumValue("append")
   APPEND("append");

   private final String value;

   private VirtualDiskMode(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualDiskMode fromValue(String var0) {
      VirtualDiskMode[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualDiskMode var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
