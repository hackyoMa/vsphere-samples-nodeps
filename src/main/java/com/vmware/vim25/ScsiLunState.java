package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ScsiLunState"
)
@XmlEnum
public enum ScsiLunState {
   @XmlEnumValue("unknownState")
   UNKNOWN_STATE("unknownState"),
   @XmlEnumValue("ok")
   OK("ok"),
   @XmlEnumValue("error")
   ERROR("error"),
   @XmlEnumValue("off")
   OFF("off"),
   @XmlEnumValue("quiesced")
   QUIESCED("quiesced"),
   @XmlEnumValue("degraded")
   DEGRADED("degraded"),
   @XmlEnumValue("lostCommunication")
   LOST_COMMUNICATION("lostCommunication"),
   @XmlEnumValue("timeout")
   TIMEOUT("timeout");

   private final String value;

   private ScsiLunState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ScsiLunState fromValue(String var0) {
      ScsiLunState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ScsiLunState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
