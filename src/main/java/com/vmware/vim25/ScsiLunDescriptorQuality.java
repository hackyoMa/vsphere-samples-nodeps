package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ScsiLunDescriptorQuality"
)
@XmlEnum
public enum ScsiLunDescriptorQuality {
   @XmlEnumValue("highQuality")
   HIGH_QUALITY("highQuality"),
   @XmlEnumValue("mediumQuality")
   MEDIUM_QUALITY("mediumQuality"),
   @XmlEnumValue("lowQuality")
   LOW_QUALITY("lowQuality"),
   @XmlEnumValue("unknownQuality")
   UNKNOWN_QUALITY("unknownQuality");

   private final String value;

   private ScsiLunDescriptorQuality(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ScsiLunDescriptorQuality fromValue(String var0) {
      ScsiLunDescriptorQuality[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ScsiLunDescriptorQuality var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
