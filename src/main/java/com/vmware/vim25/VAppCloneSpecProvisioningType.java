package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VAppCloneSpecProvisioningType"
)
@XmlEnum
public enum VAppCloneSpecProvisioningType {
   @XmlEnumValue("sameAsSource")
   SAME_AS_SOURCE("sameAsSource"),
   @XmlEnumValue("thin")
   THIN("thin"),
   @XmlEnumValue("thick")
   THICK("thick");

   private final String value;

   private VAppCloneSpecProvisioningType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VAppCloneSpecProvisioningType fromValue(String var0) {
      VAppCloneSpecProvisioningType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VAppCloneSpecProvisioningType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
