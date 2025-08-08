package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "NvdimmNamespaceHealthStatus"
)
@XmlEnum
public enum NvdimmNamespaceHealthStatus {
   @XmlEnumValue("normal")
   NORMAL("normal"),
   @XmlEnumValue("missing")
   MISSING("missing"),
   @XmlEnumValue("labelMissing")
   LABEL_MISSING("labelMissing"),
   @XmlEnumValue("interleaveBroken")
   INTERLEAVE_BROKEN("interleaveBroken"),
   @XmlEnumValue("labelInconsistent")
   LABEL_INCONSISTENT("labelInconsistent"),
   @XmlEnumValue("bttCorrupt")
   BTT_CORRUPT("bttCorrupt"),
   @XmlEnumValue("badBlockSize")
   BAD_BLOCK_SIZE("badBlockSize");

   private final String value;

   private NvdimmNamespaceHealthStatus(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static NvdimmNamespaceHealthStatus fromValue(String var0) {
      NvdimmNamespaceHealthStatus[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         NvdimmNamespaceHealthStatus var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
