package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CustomizationWinOptions",
   propOrder = {"changeSID", "deleteAccounts", "reboot"}
)
public class CustomizationWinOptions extends CustomizationOptions {
   protected boolean changeSID;
   protected boolean deleteAccounts;
   protected CustomizationSysprepRebootOption reboot;

   public boolean isChangeSID() {
      return this.changeSID;
   }

   public void setChangeSID(boolean var1) {
      this.changeSID = var1;
   }

   public boolean isDeleteAccounts() {
      return this.deleteAccounts;
   }

   public void setDeleteAccounts(boolean var1) {
      this.deleteAccounts = var1;
   }

   public CustomizationSysprepRebootOption getReboot() {
      return this.reboot;
   }

   public void setReboot(CustomizationSysprepRebootOption var1) {
      this.reboot = var1;
   }
}
