package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualDiskType"
)
@XmlEnum
public enum VirtualDiskType {
   @XmlEnumValue("preallocated")
   PREALLOCATED("preallocated"),
   @XmlEnumValue("thin")
   THIN("thin"),
   @XmlEnumValue("seSparse")
   SE_SPARSE("seSparse"),
   @XmlEnumValue("rdm")
   RDM("rdm"),
   @XmlEnumValue("rdmp")
   RDMP("rdmp"),
   @XmlEnumValue("raw")
   RAW("raw"),
   @XmlEnumValue("delta")
   DELTA("delta"),
   @XmlEnumValue("sparse2Gb")
   SPARSE_2_GB("sparse2Gb"),
   @XmlEnumValue("thick2Gb")
   THICK_2_GB("thick2Gb"),
   @XmlEnumValue("eagerZeroedThick")
   EAGER_ZEROED_THICK("eagerZeroedThick"),
   @XmlEnumValue("sparseMonolithic")
   SPARSE_MONOLITHIC("sparseMonolithic"),
   @XmlEnumValue("flatMonolithic")
   FLAT_MONOLITHIC("flatMonolithic"),
   @XmlEnumValue("thick")
   THICK("thick");

   private final String value;

   private VirtualDiskType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualDiskType fromValue(String var0) {
      VirtualDiskType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualDiskType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
