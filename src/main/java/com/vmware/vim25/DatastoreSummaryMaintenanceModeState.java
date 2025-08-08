package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "DatastoreSummaryMaintenanceModeState"
)
@XmlEnum
public enum DatastoreSummaryMaintenanceModeState {
   @XmlEnumValue("normal")
   NORMAL("normal"),
   @XmlEnumValue("enteringMaintenance")
   ENTERING_MAINTENANCE("enteringMaintenance"),
   @XmlEnumValue("inMaintenance")
   IN_MAINTENANCE("inMaintenance");

   private final String value;

   private DatastoreSummaryMaintenanceModeState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static DatastoreSummaryMaintenanceModeState fromValue(String var0) {
      DatastoreSummaryMaintenanceModeState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         DatastoreSummaryMaintenanceModeState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
