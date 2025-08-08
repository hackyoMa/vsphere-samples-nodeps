package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "PlacementAffinityRuleRuleScope"
)
@XmlEnum
public enum PlacementAffinityRuleRuleScope {
   @XmlEnumValue("cluster")
   CLUSTER("cluster"),
   @XmlEnumValue("host")
   HOST("host"),
   @XmlEnumValue("storagePod")
   STORAGE_POD("storagePod"),
   @XmlEnumValue("datastore")
   DATASTORE("datastore");

   private final String value;

   private PlacementAffinityRuleRuleScope(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static PlacementAffinityRuleRuleScope fromValue(String var0) {
      PlacementAffinityRuleRuleScope[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         PlacementAffinityRuleRuleScope var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
