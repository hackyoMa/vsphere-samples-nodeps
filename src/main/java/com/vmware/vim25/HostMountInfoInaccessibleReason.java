package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostMountInfoInaccessibleReason"
)
@XmlEnum
public enum HostMountInfoInaccessibleReason {
   @XmlEnumValue("AllPathsDown_Start")
   ALL_PATHS_DOWN_START("AllPathsDown_Start"),
   @XmlEnumValue("AllPathsDown_Timeout")
   ALL_PATHS_DOWN_TIMEOUT("AllPathsDown_Timeout"),
   @XmlEnumValue("PermanentDeviceLoss")
   PERMANENT_DEVICE_LOSS("PermanentDeviceLoss");

   private final String value;

   private HostMountInfoInaccessibleReason(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostMountInfoInaccessibleReason fromValue(String var0) {
      HostMountInfoInaccessibleReason[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostMountInfoInaccessibleReason var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
