package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UsbScanCodeSpecKeyEvent",
   propOrder = {"usbHidCode", "modifiers"}
)
public class UsbScanCodeSpecKeyEvent extends DynamicData {
   protected int usbHidCode;
   protected UsbScanCodeSpecModifierType modifiers;

   public int getUsbHidCode() {
      return this.usbHidCode;
   }

   public void setUsbHidCode(int var1) {
      this.usbHidCode = var1;
   }

   public UsbScanCodeSpecModifierType getModifiers() {
      return this.modifiers;
   }

   public void setModifiers(UsbScanCodeSpecModifierType var1) {
      this.modifiers = var1;
   }
}
