package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "OvfConsumerOstNodeType"
)
@XmlEnum
public enum OvfConsumerOstNodeType {
   @XmlEnumValue("envelope")
   ENVELOPE("envelope"),
   @XmlEnumValue("virtualSystem")
   VIRTUAL_SYSTEM("virtualSystem"),
   @XmlEnumValue("virtualSystemCollection")
   VIRTUAL_SYSTEM_COLLECTION("virtualSystemCollection");

   private final String value;

   private OvfConsumerOstNodeType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static OvfConsumerOstNodeType fromValue(String var0) {
      OvfConsumerOstNodeType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         OvfConsumerOstNodeType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
