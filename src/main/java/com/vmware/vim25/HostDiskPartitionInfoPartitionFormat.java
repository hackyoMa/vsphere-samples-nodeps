package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostDiskPartitionInfoPartitionFormat"
)
@XmlEnum
public enum HostDiskPartitionInfoPartitionFormat {
   @XmlEnumValue("gpt")
   GPT("gpt"),
   @XmlEnumValue("mbr")
   MBR("mbr"),
   @XmlEnumValue("unknown")
   UNKNOWN("unknown");

   private final String value;

   private HostDiskPartitionInfoPartitionFormat(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostDiskPartitionInfoPartitionFormat fromValue(String var0) {
      HostDiskPartitionInfoPartitionFormat[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostDiskPartitionInfoPartitionFormat var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
