package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualDiskAdapterType"
)
@XmlEnum
public enum VirtualDiskAdapterType {
   @XmlEnumValue("ide")
   IDE("ide"),
   @XmlEnumValue("busLogic")
   BUS_LOGIC("busLogic"),
   @XmlEnumValue("lsiLogic")
   LSI_LOGIC("lsiLogic");

   private final String value;

   private VirtualDiskAdapterType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualDiskAdapterType fromValue(String var0) {
      VirtualDiskAdapterType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualDiskAdapterType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
