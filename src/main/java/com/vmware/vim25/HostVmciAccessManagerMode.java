package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostVmciAccessManagerMode"
)
@XmlEnum
public enum HostVmciAccessManagerMode {
   @XmlEnumValue("grant")
   GRANT("grant"),
   @XmlEnumValue("replace")
   REPLACE("replace"),
   @XmlEnumValue("revoke")
   REVOKE("revoke");

   private final String value;

   private HostVmciAccessManagerMode(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostVmciAccessManagerMode fromValue(String var0) {
      HostVmciAccessManagerMode[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostVmciAccessManagerMode var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
