package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineUsbInfoFamily"
)
@XmlEnum
public enum VirtualMachineUsbInfoFamily {
   @XmlEnumValue("audio")
   AUDIO("audio"),
   @XmlEnumValue("hid")
   HID("hid"),
   @XmlEnumValue("hid_bootable")
   HID_BOOTABLE("hid_bootable"),
   @XmlEnumValue("physical")
   PHYSICAL("physical"),
   @XmlEnumValue("communication")
   COMMUNICATION("communication"),
   @XmlEnumValue("imaging")
   IMAGING("imaging"),
   @XmlEnumValue("printer")
   PRINTER("printer"),
   @XmlEnumValue("storage")
   STORAGE("storage"),
   @XmlEnumValue("hub")
   HUB("hub"),
   @XmlEnumValue("smart_card")
   SMART_CARD("smart_card"),
   @XmlEnumValue("security")
   SECURITY("security"),
   @XmlEnumValue("video")
   VIDEO("video"),
   @XmlEnumValue("wireless")
   WIRELESS("wireless"),
   @XmlEnumValue("bluetooth")
   BLUETOOTH("bluetooth"),
   @XmlEnumValue("wusb")
   WUSB("wusb"),
   @XmlEnumValue("pda")
   PDA("pda"),
   @XmlEnumValue("vendor_specific")
   VENDOR_SPECIFIC("vendor_specific"),
   @XmlEnumValue("other")
   OTHER("other"),
   @XmlEnumValue("unknownFamily")
   UNKNOWN_FAMILY("unknownFamily");

   private final String value;

   private VirtualMachineUsbInfoFamily(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineUsbInfoFamily fromValue(String var0) {
      VirtualMachineUsbInfoFamily[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineUsbInfoFamily var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
