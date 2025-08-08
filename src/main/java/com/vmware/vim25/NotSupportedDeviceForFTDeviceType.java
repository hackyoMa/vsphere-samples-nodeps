package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "NotSupportedDeviceForFTDeviceType"
)
@XmlEnum
public enum NotSupportedDeviceForFTDeviceType {
   @XmlEnumValue("virtualVmxnet3")
   VIRTUAL_VMXNET_3("virtualVmxnet3"),
   @XmlEnumValue("paraVirtualSCSIController")
   PARA_VIRTUAL_SCSI_CONTROLLER("paraVirtualSCSIController");

   private final String value;

   private NotSupportedDeviceForFTDeviceType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static NotSupportedDeviceForFTDeviceType fromValue(String var0) {
      NotSupportedDeviceForFTDeviceType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         NotSupportedDeviceForFTDeviceType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
