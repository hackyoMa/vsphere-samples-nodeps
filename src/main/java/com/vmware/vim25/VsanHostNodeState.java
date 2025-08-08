package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VsanHostNodeState"
)
@XmlEnum
public enum VsanHostNodeState {
   @XmlEnumValue("error")
   ERROR("error"),
   @XmlEnumValue("disabled")
   DISABLED("disabled"),
   @XmlEnumValue("agent")
   AGENT("agent"),
   @XmlEnumValue("master")
   MASTER("master"),
   @XmlEnumValue("backup")
   BACKUP("backup"),
   @XmlEnumValue("starting")
   STARTING("starting"),
   @XmlEnumValue("stopping")
   STOPPING("stopping"),
   @XmlEnumValue("enteringMaintenanceMode")
   ENTERING_MAINTENANCE_MODE("enteringMaintenanceMode"),
   @XmlEnumValue("exitingMaintenanceMode")
   EXITING_MAINTENANCE_MODE("exitingMaintenanceMode"),
   @XmlEnumValue("decommissioning")
   DECOMMISSIONING("decommissioning");

   private final String value;

   private VsanHostNodeState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VsanHostNodeState fromValue(String var0) {
      VsanHostNodeState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VsanHostNodeState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
