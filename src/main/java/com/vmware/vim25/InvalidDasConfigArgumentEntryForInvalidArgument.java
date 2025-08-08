package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "InvalidDasConfigArgumentEntryForInvalidArgument"
)
@XmlEnum
public enum InvalidDasConfigArgumentEntryForInvalidArgument {
   @XmlEnumValue("admissionControl")
   ADMISSION_CONTROL("admissionControl"),
   @XmlEnumValue("userHeartbeatDs")
   USER_HEARTBEAT_DS("userHeartbeatDs"),
   @XmlEnumValue("vmConfig")
   VM_CONFIG("vmConfig");

   private final String value;

   private InvalidDasConfigArgumentEntryForInvalidArgument(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static InvalidDasConfigArgumentEntryForInvalidArgument fromValue(String var0) {
      InvalidDasConfigArgumentEntryForInvalidArgument[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         InvalidDasConfigArgumentEntryForInvalidArgument var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
