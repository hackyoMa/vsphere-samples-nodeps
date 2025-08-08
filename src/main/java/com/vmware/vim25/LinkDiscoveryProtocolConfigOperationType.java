package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "LinkDiscoveryProtocolConfigOperationType"
)
@XmlEnum
public enum LinkDiscoveryProtocolConfigOperationType {
   @XmlEnumValue("none")
   NONE("none"),
   @XmlEnumValue("listen")
   LISTEN("listen"),
   @XmlEnumValue("advertise")
   ADVERTISE("advertise"),
   @XmlEnumValue("both")
   BOTH("both");

   private final String value;

   private LinkDiscoveryProtocolConfigOperationType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static LinkDiscoveryProtocolConfigOperationType fromValue(String var0) {
      LinkDiscoveryProtocolConfigOperationType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         LinkDiscoveryProtocolConfigOperationType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
