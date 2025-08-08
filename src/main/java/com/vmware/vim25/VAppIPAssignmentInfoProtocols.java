package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VAppIPAssignmentInfoProtocols"
)
@XmlEnum
public enum VAppIPAssignmentInfoProtocols {
   @XmlEnumValue("IPv4")
   I_PV_4("IPv4"),
   @XmlEnumValue("IPv6")
   I_PV_6("IPv6");

   private final String value;

   private VAppIPAssignmentInfoProtocols(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VAppIPAssignmentInfoProtocols fromValue(String var0) {
      VAppIPAssignmentInfoProtocols[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VAppIPAssignmentInfoProtocols var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
