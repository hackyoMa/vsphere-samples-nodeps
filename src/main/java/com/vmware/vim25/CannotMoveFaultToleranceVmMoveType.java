package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "CannotMoveFaultToleranceVmMoveType"
)
@XmlEnum
public enum CannotMoveFaultToleranceVmMoveType {
   @XmlEnumValue("resourcePool")
   RESOURCE_POOL("resourcePool"),
   @XmlEnumValue("cluster")
   CLUSTER("cluster");

   private final String value;

   private CannotMoveFaultToleranceVmMoveType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static CannotMoveFaultToleranceVmMoveType fromValue(String var0) {
      CannotMoveFaultToleranceVmMoveType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         CannotMoveFaultToleranceVmMoveType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
