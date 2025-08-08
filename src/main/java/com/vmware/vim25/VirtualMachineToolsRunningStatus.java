package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineToolsRunningStatus"
)
@XmlEnum
public enum VirtualMachineToolsRunningStatus {
   @XmlEnumValue("guestToolsNotRunning")
   GUEST_TOOLS_NOT_RUNNING("guestToolsNotRunning"),
   @XmlEnumValue("guestToolsRunning")
   GUEST_TOOLS_RUNNING("guestToolsRunning"),
   @XmlEnumValue("guestToolsExecutingScripts")
   GUEST_TOOLS_EXECUTING_SCRIPTS("guestToolsExecutingScripts");

   private final String value;

   private VirtualMachineToolsRunningStatus(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineToolsRunningStatus fromValue(String var0) {
      VirtualMachineToolsRunningStatus[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineToolsRunningStatus var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
