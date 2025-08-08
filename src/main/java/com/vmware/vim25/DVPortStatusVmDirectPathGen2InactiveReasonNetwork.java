package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "DVPortStatusVmDirectPathGen2InactiveReasonNetwork"
)
@XmlEnum
public enum DVPortStatusVmDirectPathGen2InactiveReasonNetwork {
   @XmlEnumValue("portNptIncompatibleDvs")
   PORT_NPT_INCOMPATIBLE_DVS("portNptIncompatibleDvs"),
   @XmlEnumValue("portNptNoCompatibleNics")
   PORT_NPT_NO_COMPATIBLE_NICS("portNptNoCompatibleNics"),
   @XmlEnumValue("portNptNoVirtualFunctionsAvailable")
   PORT_NPT_NO_VIRTUAL_FUNCTIONS_AVAILABLE("portNptNoVirtualFunctionsAvailable"),
   @XmlEnumValue("portNptDisabledForPort")
   PORT_NPT_DISABLED_FOR_PORT("portNptDisabledForPort");

   private final String value;

   private DVPortStatusVmDirectPathGen2InactiveReasonNetwork(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static DVPortStatusVmDirectPathGen2InactiveReasonNetwork fromValue(String var0) {
      DVPortStatusVmDirectPathGen2InactiveReasonNetwork[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         DVPortStatusVmDirectPathGen2InactiveReasonNetwork var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
