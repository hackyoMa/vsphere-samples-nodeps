package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ClusterDasConfigInfoHBDatastoreCandidate"
)
@XmlEnum
public enum ClusterDasConfigInfoHBDatastoreCandidate {
   @XmlEnumValue("userSelectedDs")
   USER_SELECTED_DS("userSelectedDs"),
   @XmlEnumValue("allFeasibleDs")
   ALL_FEASIBLE_DS("allFeasibleDs"),
   @XmlEnumValue("allFeasibleDsWithUserPreference")
   ALL_FEASIBLE_DS_WITH_USER_PREFERENCE("allFeasibleDsWithUserPreference");

   private final String value;

   private ClusterDasConfigInfoHBDatastoreCandidate(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ClusterDasConfigInfoHBDatastoreCandidate fromValue(String var0) {
      ClusterDasConfigInfoHBDatastoreCandidate[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ClusterDasConfigInfoHBDatastoreCandidate var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
