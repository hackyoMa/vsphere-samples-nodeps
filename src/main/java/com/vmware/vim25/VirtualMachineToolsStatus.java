package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineToolsStatus"
)
@XmlEnum
public enum VirtualMachineToolsStatus {
   @XmlEnumValue("toolsNotInstalled")
   TOOLS_NOT_INSTALLED("toolsNotInstalled"),
   @XmlEnumValue("toolsNotRunning")
   TOOLS_NOT_RUNNING("toolsNotRunning"),
   @XmlEnumValue("toolsOld")
   TOOLS_OLD("toolsOld"),
   @XmlEnumValue("toolsOk")
   TOOLS_OK("toolsOk");

   private final String value;

   private VirtualMachineToolsStatus(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineToolsStatus fromValue(String var0) {
      VirtualMachineToolsStatus[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineToolsStatus var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
