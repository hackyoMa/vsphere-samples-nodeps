package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UsbScanCodeSpecModifierType",
   propOrder = {"leftControl", "leftShift", "leftAlt", "leftGui", "rightControl", "rightShift", "rightAlt", "rightGui"}
)
public class UsbScanCodeSpecModifierType extends DynamicData {
   protected Boolean leftControl;
   protected Boolean leftShift;
   protected Boolean leftAlt;
   protected Boolean leftGui;
   protected Boolean rightControl;
   protected Boolean rightShift;
   protected Boolean rightAlt;
   protected Boolean rightGui;

   public Boolean isLeftControl() {
      return this.leftControl;
   }

   public void setLeftControl(Boolean var1) {
      this.leftControl = var1;
   }

   public Boolean isLeftShift() {
      return this.leftShift;
   }

   public void setLeftShift(Boolean var1) {
      this.leftShift = var1;
   }

   public Boolean isLeftAlt() {
      return this.leftAlt;
   }

   public void setLeftAlt(Boolean var1) {
      this.leftAlt = var1;
   }

   public Boolean isLeftGui() {
      return this.leftGui;
   }

   public void setLeftGui(Boolean var1) {
      this.leftGui = var1;
   }

   public Boolean isRightControl() {
      return this.rightControl;
   }

   public void setRightControl(Boolean var1) {
      this.rightControl = var1;
   }

   public Boolean isRightShift() {
      return this.rightShift;
   }

   public void setRightShift(Boolean var1) {
      this.rightShift = var1;
   }

   public Boolean isRightAlt() {
      return this.rightAlt;
   }

   public void setRightAlt(Boolean var1) {
      this.rightAlt = var1;
   }

   public Boolean isRightGui() {
      return this.rightGui;
   }

   public void setRightGui(Boolean var1) {
      this.rightGui = var1;
   }
}
