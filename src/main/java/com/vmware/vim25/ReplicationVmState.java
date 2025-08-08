package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ReplicationVmState"
)
@XmlEnum
public enum ReplicationVmState {
   @XmlEnumValue("none")
   NONE("none"),
   @XmlEnumValue("paused")
   PAUSED("paused"),
   @XmlEnumValue("syncing")
   SYNCING("syncing"),
   @XmlEnumValue("idle")
   IDLE("idle"),
   @XmlEnumValue("active")
   ACTIVE("active"),
   @XmlEnumValue("error")
   ERROR("error");

   private final String value;

   private ReplicationVmState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ReplicationVmState fromValue(String var0) {
      ReplicationVmState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ReplicationVmState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
