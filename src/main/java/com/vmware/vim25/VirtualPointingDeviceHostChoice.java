package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualPointingDeviceHostChoice"
)
@XmlEnum
public enum VirtualPointingDeviceHostChoice {
   @XmlEnumValue("autodetect")
   AUTODETECT("autodetect"),
   @XmlEnumValue("intellimouseExplorer")
   INTELLIMOUSE_EXPLORER("intellimouseExplorer"),
   @XmlEnumValue("intellimousePs2")
   INTELLIMOUSE_PS_2("intellimousePs2"),
   @XmlEnumValue("logitechMouseman")
   LOGITECH_MOUSEMAN("logitechMouseman"),
   @XmlEnumValue("microsoft_serial")
   MICROSOFT_SERIAL("microsoft_serial"),
   @XmlEnumValue("mouseSystems")
   MOUSE_SYSTEMS("mouseSystems"),
   @XmlEnumValue("mousemanSerial")
   MOUSEMAN_SERIAL("mousemanSerial"),
   @XmlEnumValue("ps2")
   PS_2("ps2");

   private final String value;

   private VirtualPointingDeviceHostChoice(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualPointingDeviceHostChoice fromValue(String var0) {
      VirtualPointingDeviceHostChoice[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualPointingDeviceHostChoice var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
