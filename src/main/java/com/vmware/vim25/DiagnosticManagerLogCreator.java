package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "DiagnosticManagerLogCreator"
)
@XmlEnum
public enum DiagnosticManagerLogCreator {
   @XmlEnumValue("vpxd")
   VPXD("vpxd"),
   @XmlEnumValue("vpxa")
   VPXA("vpxa"),
   @XmlEnumValue("hostd")
   HOSTD("hostd"),
   @XmlEnumValue("serverd")
   SERVERD("serverd"),
   @XmlEnumValue("install")
   INSTALL("install"),
   @XmlEnumValue("vpxClient")
   VPX_CLIENT("vpxClient"),
   @XmlEnumValue("recordLog")
   RECORD_LOG("recordLog");

   private final String value;

   private DiagnosticManagerLogCreator(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static DiagnosticManagerLogCreator fromValue(String var0) {
      DiagnosticManagerLogCreator[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         DiagnosticManagerLogCreator var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
