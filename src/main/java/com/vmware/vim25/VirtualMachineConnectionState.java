package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineConnectionState"
)
@XmlEnum
public enum VirtualMachineConnectionState {
   @XmlEnumValue("connected")
   CONNECTED("connected"),
   @XmlEnumValue("disconnected")
   DISCONNECTED("disconnected"),
   @XmlEnumValue("orphaned")
   ORPHANED("orphaned"),
   @XmlEnumValue("inaccessible")
   INACCESSIBLE("inaccessible"),
   @XmlEnumValue("invalid")
   INVALID("invalid");

   private final String value;

   private VirtualMachineConnectionState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineConnectionState fromValue(String var0) {
      VirtualMachineConnectionState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineConnectionState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
