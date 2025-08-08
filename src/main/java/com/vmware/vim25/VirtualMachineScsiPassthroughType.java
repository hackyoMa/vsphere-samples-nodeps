package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineScsiPassthroughType"
)
@XmlEnum
public enum VirtualMachineScsiPassthroughType {
   @XmlEnumValue("disk")
   DISK("disk"),
   @XmlEnumValue("tape")
   TAPE("tape"),
   @XmlEnumValue("printer")
   PRINTER("printer"),
   @XmlEnumValue("processor")
   PROCESSOR("processor"),
   @XmlEnumValue("worm")
   WORM("worm"),
   @XmlEnumValue("cdrom")
   CDROM("cdrom"),
   @XmlEnumValue("scanner")
   SCANNER("scanner"),
   @XmlEnumValue("optical")
   OPTICAL("optical"),
   @XmlEnumValue("media")
   MEDIA("media"),
   @XmlEnumValue("com")
   COM("com"),
   @XmlEnumValue("raid")
   RAID("raid"),
   @XmlEnumValue("unknown")
   UNKNOWN("unknown");

   private final String value;

   private VirtualMachineScsiPassthroughType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineScsiPassthroughType fromValue(String var0) {
      VirtualMachineScsiPassthroughType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineScsiPassthroughType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
