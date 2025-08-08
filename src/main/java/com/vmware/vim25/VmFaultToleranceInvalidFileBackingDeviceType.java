package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VmFaultToleranceInvalidFileBackingDeviceType"
)
@XmlEnum
public enum VmFaultToleranceInvalidFileBackingDeviceType {
   @XmlEnumValue("virtualFloppy")
   VIRTUAL_FLOPPY("virtualFloppy"),
   @XmlEnumValue("virtualCdrom")
   VIRTUAL_CDROM("virtualCdrom"),
   @XmlEnumValue("virtualSerialPort")
   VIRTUAL_SERIAL_PORT("virtualSerialPort"),
   @XmlEnumValue("virtualParallelPort")
   VIRTUAL_PARALLEL_PORT("virtualParallelPort"),
   @XmlEnumValue("virtualDisk")
   VIRTUAL_DISK("virtualDisk");

   private final String value;

   private VmFaultToleranceInvalidFileBackingDeviceType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VmFaultToleranceInvalidFileBackingDeviceType fromValue(String var0) {
      VmFaultToleranceInvalidFileBackingDeviceType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VmFaultToleranceInvalidFileBackingDeviceType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
