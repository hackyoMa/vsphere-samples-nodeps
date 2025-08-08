package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineNeedSecondaryReason"
)
@XmlEnum
public enum VirtualMachineNeedSecondaryReason {
   @XmlEnumValue("initializing")
   INITIALIZING("initializing"),
   @XmlEnumValue("divergence")
   DIVERGENCE("divergence"),
   @XmlEnumValue("lostConnection")
   LOST_CONNECTION("lostConnection"),
   @XmlEnumValue("partialHardwareFailure")
   PARTIAL_HARDWARE_FAILURE("partialHardwareFailure"),
   @XmlEnumValue("userAction")
   USER_ACTION("userAction"),
   @XmlEnumValue("checkpointError")
   CHECKPOINT_ERROR("checkpointError"),
   @XmlEnumValue("other")
   OTHER("other");

   private final String value;

   private VirtualMachineNeedSecondaryReason(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineNeedSecondaryReason fromValue(String var0) {
      VirtualMachineNeedSecondaryReason[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineNeedSecondaryReason var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
