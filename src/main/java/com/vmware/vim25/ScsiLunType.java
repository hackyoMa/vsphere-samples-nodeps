package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ScsiLunType"
)
@XmlEnum
public enum ScsiLunType {
   @XmlEnumValue("disk")
   DISK("disk"),
   @XmlEnumValue("tape")
   TAPE("tape"),
   @XmlEnumValue("printer")
   PRINTER("printer"),
   @XmlEnumValue("processor")
   PROCESSOR("processor"),
   @XmlEnumValue("worm")
   WORM("worm"),
   @XmlEnumValue("cdrom")
   CDROM("cdrom"),
   @XmlEnumValue("scanner")
   SCANNER("scanner"),
   @XmlEnumValue("opticalDevice")
   OPTICAL_DEVICE("opticalDevice"),
   @XmlEnumValue("mediaChanger")
   MEDIA_CHANGER("mediaChanger"),
   @XmlEnumValue("communications")
   COMMUNICATIONS("communications"),
   @XmlEnumValue("storageArrayController")
   STORAGE_ARRAY_CONTROLLER("storageArrayController"),
   @XmlEnumValue("enclosure")
   ENCLOSURE("enclosure"),
   @XmlEnumValue("unknown")
   UNKNOWN("unknown");

   private final String value;

   private ScsiLunType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ScsiLunType fromValue(String var0) {
      ScsiLunType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ScsiLunType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
