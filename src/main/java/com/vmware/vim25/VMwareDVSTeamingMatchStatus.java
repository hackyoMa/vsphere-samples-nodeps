package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VMwareDVSTeamingMatchStatus"
)
@XmlEnum
public enum VMwareDVSTeamingMatchStatus {
   @XmlEnumValue("iphashMatch")
   IPHASH_MATCH("iphashMatch"),
   @XmlEnumValue("nonIphashMatch")
   NON_IPHASH_MATCH("nonIphashMatch"),
   @XmlEnumValue("iphashMismatch")
   IPHASH_MISMATCH("iphashMismatch"),
   @XmlEnumValue("nonIphashMismatch")
   NON_IPHASH_MISMATCH("nonIphashMismatch");

   private final String value;

   private VMwareDVSTeamingMatchStatus(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VMwareDVSTeamingMatchStatus fromValue(String var0) {
      VMwareDVSTeamingMatchStatus[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VMwareDVSTeamingMatchStatus var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
