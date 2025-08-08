package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "LicenseAssignmentFailedReason"
)
@XmlEnum
public enum LicenseAssignmentFailedReason {
   @XmlEnumValue("keyEntityMismatch")
   KEY_ENTITY_MISMATCH("keyEntityMismatch"),
   @XmlEnumValue("downgradeDisallowed")
   DOWNGRADE_DISALLOWED("downgradeDisallowed"),
   @XmlEnumValue("inventoryNotManageableByVirtualCenter")
   INVENTORY_NOT_MANAGEABLE_BY_VIRTUAL_CENTER("inventoryNotManageableByVirtualCenter"),
   @XmlEnumValue("hostsUnmanageableByVirtualCenterWithoutLicenseServer")
   HOSTS_UNMANAGEABLE_BY_VIRTUAL_CENTER_WITHOUT_LICENSE_SERVER("hostsUnmanageableByVirtualCenterWithoutLicenseServer");

   private final String value;

   private LicenseAssignmentFailedReason(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static LicenseAssignmentFailedReason fromValue(String var0) {
      LicenseAssignmentFailedReason[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         LicenseAssignmentFailedReason var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
