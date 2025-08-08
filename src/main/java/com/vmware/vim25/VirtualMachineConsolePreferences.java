package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineConsolePreferences",
   propOrder = {"powerOnWhenOpened", "enterFullScreenOnPowerOn", "closeOnPowerOffOrSuspend"}
)
public class VirtualMachineConsolePreferences extends DynamicData {
   protected Boolean powerOnWhenOpened;
   protected Boolean enterFullScreenOnPowerOn;
   protected Boolean closeOnPowerOffOrSuspend;

   public Boolean isPowerOnWhenOpened() {
      return this.powerOnWhenOpened;
   }

   public void setPowerOnWhenOpened(Boolean var1) {
      this.powerOnWhenOpened = var1;
   }

   public Boolean isEnterFullScreenOnPowerOn() {
      return this.enterFullScreenOnPowerOn;
   }

   public void setEnterFullScreenOnPowerOn(Boolean var1) {
      this.enterFullScreenOnPowerOn = var1;
   }

   public Boolean isCloseOnPowerOffOrSuspend() {
      return this.closeOnPowerOffOrSuspend;
   }

   public void setCloseOnPowerOffOrSuspend(Boolean var1) {
      this.closeOnPowerOffOrSuspend = var1;
   }
}
