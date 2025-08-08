package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "DVPortStatusVmDirectPathGen2InactiveReasonOther"
)
@XmlEnum
public enum DVPortStatusVmDirectPathGen2InactiveReasonOther {
   @XmlEnumValue("portNptIncompatibleHost")
   PORT_NPT_INCOMPATIBLE_HOST("portNptIncompatibleHost"),
   @XmlEnumValue("portNptIncompatibleConnectee")
   PORT_NPT_INCOMPATIBLE_CONNECTEE("portNptIncompatibleConnectee");

   private final String value;

   private DVPortStatusVmDirectPathGen2InactiveReasonOther(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static DVPortStatusVmDirectPathGen2InactiveReasonOther fromValue(String var0) {
      DVPortStatusVmDirectPathGen2InactiveReasonOther[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         DVPortStatusVmDirectPathGen2InactiveReasonOther var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
