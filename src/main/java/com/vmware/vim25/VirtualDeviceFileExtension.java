package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualDeviceFileExtension"
)
@XmlEnum
public enum VirtualDeviceFileExtension {
   @XmlEnumValue("iso")
   ISO("iso"),
   @XmlEnumValue("flp")
   FLP("flp"),
   @XmlEnumValue("vmdk")
   VMDK("vmdk"),
   @XmlEnumValue("dsk")
   DSK("dsk"),
   @XmlEnumValue("rdm")
   RDM("rdm");

   private final String value;

   private VirtualDeviceFileExtension(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualDeviceFileExtension fromValue(String var0) {
      VirtualDeviceFileExtension[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualDeviceFileExtension var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
