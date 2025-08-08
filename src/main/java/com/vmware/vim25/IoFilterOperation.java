package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "IoFilterOperation"
)
@XmlEnum
public enum IoFilterOperation {
   @XmlEnumValue("install")
   INSTALL("install"),
   @XmlEnumValue("uninstall")
   UNINSTALL("uninstall"),
   @XmlEnumValue("upgrade")
   UPGRADE("upgrade");

   private final String value;

   private IoFilterOperation(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static IoFilterOperation fromValue(String var0) {
      IoFilterOperation[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         IoFilterOperation var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
