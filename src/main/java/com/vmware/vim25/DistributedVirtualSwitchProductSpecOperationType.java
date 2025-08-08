package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "DistributedVirtualSwitchProductSpecOperationType"
)
@XmlEnum
public enum DistributedVirtualSwitchProductSpecOperationType {
   @XmlEnumValue("preInstall")
   PRE_INSTALL("preInstall"),
   @XmlEnumValue("upgrade")
   UPGRADE("upgrade"),
   @XmlEnumValue("notifyAvailableUpgrade")
   NOTIFY_AVAILABLE_UPGRADE("notifyAvailableUpgrade"),
   @XmlEnumValue("proceedWithUpgrade")
   PROCEED_WITH_UPGRADE("proceedWithUpgrade"),
   @XmlEnumValue("updateBundleInfo")
   UPDATE_BUNDLE_INFO("updateBundleInfo");

   private final String value;

   private DistributedVirtualSwitchProductSpecOperationType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static DistributedVirtualSwitchProductSpecOperationType fromValue(String var0) {
      DistributedVirtualSwitchProductSpecOperationType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         DistributedVirtualSwitchProductSpecOperationType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
