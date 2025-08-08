package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VmwareDistributedVirtualSwitchPvlanPortType"
)
@XmlEnum
public enum VmwareDistributedVirtualSwitchPvlanPortType {
   @XmlEnumValue("promiscuous")
   PROMISCUOUS("promiscuous"),
   @XmlEnumValue("isolated")
   ISOLATED("isolated"),
   @XmlEnumValue("community")
   COMMUNITY("community");

   private final String value;

   private VmwareDistributedVirtualSwitchPvlanPortType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VmwareDistributedVirtualSwitchPvlanPortType fromValue(String var0) {
      VmwareDistributedVirtualSwitchPvlanPortType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VmwareDistributedVirtualSwitchPvlanPortType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
