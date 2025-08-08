package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "NvdimmNamespaceState"
)
@XmlEnum
public enum NvdimmNamespaceState {
   @XmlEnumValue("invalid")
   INVALID("invalid"),
   @XmlEnumValue("notInUse")
   NOT_IN_USE("notInUse"),
   @XmlEnumValue("inUse")
   IN_USE("inUse");

   private final String value;

   private NvdimmNamespaceState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static NvdimmNamespaceState fromValue(String var0) {
      NvdimmNamespaceState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         NvdimmNamespaceState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
