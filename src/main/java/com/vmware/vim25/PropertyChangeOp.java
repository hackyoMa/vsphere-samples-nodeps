package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "PropertyChangeOp"
)
@XmlEnum
public enum PropertyChangeOp {
   @XmlEnumValue("add")
   ADD("add"),
   @XmlEnumValue("remove")
   REMOVE("remove"),
   @XmlEnumValue("assign")
   ASSIGN("assign"),
   @XmlEnumValue("indirectRemove")
   INDIRECT_REMOVE("indirectRemove");

   private final String value;

   private PropertyChangeOp(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static PropertyChangeOp fromValue(String var0) {
      PropertyChangeOp[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         PropertyChangeOp var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
