package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineGuestState"
)
@XmlEnum
public enum VirtualMachineGuestState {
   @XmlEnumValue("running")
   RUNNING("running"),
   @XmlEnumValue("shuttingDown")
   SHUTTING_DOWN("shuttingDown"),
   @XmlEnumValue("resetting")
   RESETTING("resetting"),
   @XmlEnumValue("standby")
   STANDBY("standby"),
   @XmlEnumValue("notRunning")
   NOT_RUNNING("notRunning"),
   @XmlEnumValue("unknown")
   UNKNOWN("unknown");

   private final String value;

   private VirtualMachineGuestState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineGuestState fromValue(String var0) {
      VirtualMachineGuestState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineGuestState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
