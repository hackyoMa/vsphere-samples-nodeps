package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "BaseConfigInfoDiskFileBackingInfoProvisioningType"
)
@XmlEnum
public enum BaseConfigInfoDiskFileBackingInfoProvisioningType {
   @XmlEnumValue("thin")
   THIN("thin"),
   @XmlEnumValue("eagerZeroedThick")
   EAGER_ZEROED_THICK("eagerZeroedThick"),
   @XmlEnumValue("lazyZeroedThick")
   LAZY_ZEROED_THICK("lazyZeroedThick");

   private final String value;

   private BaseConfigInfoDiskFileBackingInfoProvisioningType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static BaseConfigInfoDiskFileBackingInfoProvisioningType fromValue(String var0) {
      BaseConfigInfoDiskFileBackingInfoProvisioningType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         BaseConfigInfoDiskFileBackingInfoProvisioningType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
