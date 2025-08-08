package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VMwareDvsLacpApiVersion"
)
@XmlEnum
public enum VMwareDvsLacpApiVersion {
   @XmlEnumValue("singleLag")
   SINGLE_LAG("singleLag"),
   @XmlEnumValue("multipleLag")
   MULTIPLE_LAG("multipleLag");

   private final String value;

   private VMwareDvsLacpApiVersion(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VMwareDvsLacpApiVersion fromValue(String var0) {
      VMwareDvsLacpApiVersion[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VMwareDvsLacpApiVersion var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
