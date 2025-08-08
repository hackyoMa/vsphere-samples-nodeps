package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ActionType"
)
@XmlEnum
public enum ActionType {
   @XmlEnumValue("MigrationV1")
   MIGRATION_V_1("MigrationV1"),
   @XmlEnumValue("VmPowerV1")
   VM_POWER_V_1("VmPowerV1"),
   @XmlEnumValue("HostPowerV1")
   HOST_POWER_V_1("HostPowerV1"),
   @XmlEnumValue("HostMaintenanceV1")
   HOST_MAINTENANCE_V_1("HostMaintenanceV1"),
   @XmlEnumValue("StorageMigrationV1")
   STORAGE_MIGRATION_V_1("StorageMigrationV1"),
   @XmlEnumValue("StoragePlacementV1")
   STORAGE_PLACEMENT_V_1("StoragePlacementV1"),
   @XmlEnumValue("PlacementV1")
   PLACEMENT_V_1("PlacementV1"),
   @XmlEnumValue("HostInfraUpdateHaV1")
   HOST_INFRA_UPDATE_HA_V_1("HostInfraUpdateHaV1");

   private final String value;

   private ActionType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ActionType fromValue(String var0) {
      ActionType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ActionType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
