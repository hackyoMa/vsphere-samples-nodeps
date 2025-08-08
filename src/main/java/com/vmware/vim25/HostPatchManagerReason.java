package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostPatchManagerReason"
)
@XmlEnum
public enum HostPatchManagerReason {
   @XmlEnumValue("obsoleted")
   OBSOLETED("obsoleted"),
   @XmlEnumValue("missingPatch")
   MISSING_PATCH("missingPatch"),
   @XmlEnumValue("missingLib")
   MISSING_LIB("missingLib"),
   @XmlEnumValue("hasDependentPatch")
   HAS_DEPENDENT_PATCH("hasDependentPatch"),
   @XmlEnumValue("conflictPatch")
   CONFLICT_PATCH("conflictPatch"),
   @XmlEnumValue("conflictLib")
   CONFLICT_LIB("conflictLib");

   private final String value;

   private HostPatchManagerReason(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostPatchManagerReason fromValue(String var0) {
      HostPatchManagerReason[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostPatchManagerReason var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
