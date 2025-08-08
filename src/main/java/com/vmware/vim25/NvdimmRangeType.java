package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "NvdimmRangeType"
)
@XmlEnum
public enum NvdimmRangeType {
   @XmlEnumValue("volatileRange")
   VOLATILE_RANGE("volatileRange"),
   @XmlEnumValue("persistentRange")
   PERSISTENT_RANGE("persistentRange"),
   @XmlEnumValue("controlRange")
   CONTROL_RANGE("controlRange"),
   @XmlEnumValue("blockRange")
   BLOCK_RANGE("blockRange"),
   @XmlEnumValue("volatileVirtualDiskRange")
   VOLATILE_VIRTUAL_DISK_RANGE("volatileVirtualDiskRange"),
   @XmlEnumValue("volatileVirtualCDRange")
   VOLATILE_VIRTUAL_CD_RANGE("volatileVirtualCDRange"),
   @XmlEnumValue("persistentVirtualDiskRange")
   PERSISTENT_VIRTUAL_DISK_RANGE("persistentVirtualDiskRange"),
   @XmlEnumValue("persistentVirtualCDRange")
   PERSISTENT_VIRTUAL_CD_RANGE("persistentVirtualCDRange");

   private final String value;

   private NvdimmRangeType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static NvdimmRangeType fromValue(String var0) {
      NvdimmRangeType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         NvdimmRangeType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
