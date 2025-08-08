package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "DistributedVirtualSwitchHostMemberHostComponentState"
)
@XmlEnum
public enum DistributedVirtualSwitchHostMemberHostComponentState {
   @XmlEnumValue("up")
   UP("up"),
   @XmlEnumValue("pending")
   PENDING("pending"),
   @XmlEnumValue("outOfSync")
   OUT_OF_SYNC("outOfSync"),
   @XmlEnumValue("warning")
   WARNING("warning"),
   @XmlEnumValue("disconnected")
   DISCONNECTED("disconnected"),
   @XmlEnumValue("down")
   DOWN("down");

   private final String value;

   private DistributedVirtualSwitchHostMemberHostComponentState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static DistributedVirtualSwitchHostMemberHostComponentState fromValue(String var0) {
      DistributedVirtualSwitchHostMemberHostComponentState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         DistributedVirtualSwitchHostMemberHostComponentState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
