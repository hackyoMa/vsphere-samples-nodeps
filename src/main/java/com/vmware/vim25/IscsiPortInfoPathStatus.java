package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "IscsiPortInfoPathStatus"
)
@XmlEnum
public enum IscsiPortInfoPathStatus {
   @XmlEnumValue("notUsed")
   NOT_USED("notUsed"),
   @XmlEnumValue("active")
   ACTIVE("active"),
   @XmlEnumValue("standBy")
   STAND_BY("standBy"),
   @XmlEnumValue("lastActive")
   LAST_ACTIVE("lastActive");

   private final String value;

   private IscsiPortInfoPathStatus(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static IscsiPortInfoPathStatus fromValue(String var0) {
      IscsiPortInfoPathStatus[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         IscsiPortInfoPathStatus var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
