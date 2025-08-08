package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VsanHostDecommissionModeObjectAction"
)
@XmlEnum
public enum VsanHostDecommissionModeObjectAction {
   @XmlEnumValue("noAction")
   NO_ACTION("noAction"),
   @XmlEnumValue("ensureObjectAccessibility")
   ENSURE_OBJECT_ACCESSIBILITY("ensureObjectAccessibility"),
   @XmlEnumValue("evacuateAllData")
   EVACUATE_ALL_DATA("evacuateAllData");

   private final String value;

   private VsanHostDecommissionModeObjectAction(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VsanHostDecommissionModeObjectAction fromValue(String var0) {
      VsanHostDecommissionModeObjectAction[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VsanHostDecommissionModeObjectAction var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
