package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "OvfCreateImportSpecParamsDiskProvisioningType"
)
@XmlEnum
public enum OvfCreateImportSpecParamsDiskProvisioningType {
   @XmlEnumValue("monolithicSparse")
   MONOLITHIC_SPARSE("monolithicSparse"),
   @XmlEnumValue("monolithicFlat")
   MONOLITHIC_FLAT("monolithicFlat"),
   @XmlEnumValue("twoGbMaxExtentSparse")
   TWO_GB_MAX_EXTENT_SPARSE("twoGbMaxExtentSparse"),
   @XmlEnumValue("twoGbMaxExtentFlat")
   TWO_GB_MAX_EXTENT_FLAT("twoGbMaxExtentFlat"),
   @XmlEnumValue("thin")
   THIN("thin"),
   @XmlEnumValue("thick")
   THICK("thick"),
   @XmlEnumValue("seSparse")
   SE_SPARSE("seSparse"),
   @XmlEnumValue("eagerZeroedThick")
   EAGER_ZEROED_THICK("eagerZeroedThick"),
   @XmlEnumValue("sparse")
   SPARSE("sparse"),
   @XmlEnumValue("flat")
   FLAT("flat");

   private final String value;

   private OvfCreateImportSpecParamsDiskProvisioningType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static OvfCreateImportSpecParamsDiskProvisioningType fromValue(String var0) {
      OvfCreateImportSpecParamsDiskProvisioningType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         OvfCreateImportSpecParamsDiskProvisioningType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
