package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "DvsNetworkRuleDirectionType"
)
@XmlEnum
public enum DvsNetworkRuleDirectionType {
   @XmlEnumValue("incomingPackets")
   INCOMING_PACKETS("incomingPackets"),
   @XmlEnumValue("outgoingPackets")
   OUTGOING_PACKETS("outgoingPackets"),
   @XmlEnumValue("both")
   BOTH("both");

   private final String value;

   private DvsNetworkRuleDirectionType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static DvsNetworkRuleDirectionType fromValue(String var0) {
      DvsNetworkRuleDirectionType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         DvsNetworkRuleDirectionType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
