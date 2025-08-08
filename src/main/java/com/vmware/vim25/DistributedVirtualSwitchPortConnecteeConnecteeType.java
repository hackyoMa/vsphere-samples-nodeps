package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "DistributedVirtualSwitchPortConnecteeConnecteeType"
)
@XmlEnum
public enum DistributedVirtualSwitchPortConnecteeConnecteeType {
   @XmlEnumValue("pnic")
   PNIC("pnic"),
   @XmlEnumValue("vmVnic")
   VM_VNIC("vmVnic"),
   @XmlEnumValue("hostConsoleVnic")
   HOST_CONSOLE_VNIC("hostConsoleVnic"),
   @XmlEnumValue("hostVmkVnic")
   HOST_VMK_VNIC("hostVmkVnic");

   private final String value;

   private DistributedVirtualSwitchPortConnecteeConnecteeType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static DistributedVirtualSwitchPortConnecteeConnecteeType fromValue(String var0) {
      DistributedVirtualSwitchPortConnecteeConnecteeType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         DistributedVirtualSwitchPortConnecteeConnecteeType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
