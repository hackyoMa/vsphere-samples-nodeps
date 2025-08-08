package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ComputeResourceHostSPBMLicenseInfoHostSPBMLicenseState"
)
@XmlEnum
public enum ComputeResourceHostSPBMLicenseInfoHostSPBMLicenseState {
   @XmlEnumValue("licensed")
   LICENSED("licensed"),
   @XmlEnumValue("unlicensed")
   UNLICENSED("unlicensed"),
   @XmlEnumValue("unknown")
   UNKNOWN("unknown");

   private final String value;

   private ComputeResourceHostSPBMLicenseInfoHostSPBMLicenseState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ComputeResourceHostSPBMLicenseInfoHostSPBMLicenseState fromValue(String var0) {
      ComputeResourceHostSPBMLicenseInfoHostSPBMLicenseState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ComputeResourceHostSPBMLicenseInfoHostSPBMLicenseState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
