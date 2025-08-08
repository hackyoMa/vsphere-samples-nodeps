package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VMwareDVSVspanSessionEncapType"
)
@XmlEnum
public enum VMwareDVSVspanSessionEncapType {
   @XmlEnumValue("gre")
   GRE("gre"),
   @XmlEnumValue("erspan2")
   ERSPAN_2("erspan2"),
   @XmlEnumValue("erspan3")
   ERSPAN_3("erspan3");

   private final String value;

   private VMwareDVSVspanSessionEncapType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VMwareDVSVspanSessionEncapType fromValue(String var0) {
      VMwareDVSVspanSessionEncapType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VMwareDVSVspanSessionEncapType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
