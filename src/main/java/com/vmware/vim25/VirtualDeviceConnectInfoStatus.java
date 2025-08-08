package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualDeviceConnectInfoStatus"
)
@XmlEnum
public enum VirtualDeviceConnectInfoStatus {
   @XmlEnumValue("ok")
   OK("ok"),
   @XmlEnumValue("recoverableError")
   RECOVERABLE_ERROR("recoverableError"),
   @XmlEnumValue("unrecoverableError")
   UNRECOVERABLE_ERROR("unrecoverableError"),
   @XmlEnumValue("untried")
   UNTRIED("untried");

   private final String value;

   private VirtualDeviceConnectInfoStatus(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualDeviceConnectInfoStatus fromValue(String var0) {
      VirtualDeviceConnectInfoStatus[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualDeviceConnectInfoStatus var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
