package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "QuarantineModeFaultFaultType"
)
@XmlEnum
public enum QuarantineModeFaultFaultType {
   @XmlEnumValue("NoCompatibleNonQuarantinedHost")
   NO_COMPATIBLE_NON_QUARANTINED_HOST("NoCompatibleNonQuarantinedHost"),
   @XmlEnumValue("CorrectionDisallowed")
   CORRECTION_DISALLOWED("CorrectionDisallowed"),
   @XmlEnumValue("CorrectionImpact")
   CORRECTION_IMPACT("CorrectionImpact");

   private final String value;

   private QuarantineModeFaultFaultType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static QuarantineModeFaultFaultType fromValue(String var0) {
      QuarantineModeFaultFaultType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         QuarantineModeFaultFaultType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
