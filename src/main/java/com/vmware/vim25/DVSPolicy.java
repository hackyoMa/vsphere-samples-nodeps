package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DVSPolicy",
   propOrder = {"autoPreInstallAllowed", "autoUpgradeAllowed", "partialUpgradeAllowed"}
)
public class DVSPolicy extends DynamicData {
   protected Boolean autoPreInstallAllowed;
   protected Boolean autoUpgradeAllowed;
   protected Boolean partialUpgradeAllowed;

   public Boolean isAutoPreInstallAllowed() {
      return this.autoPreInstallAllowed;
   }

   public void setAutoPreInstallAllowed(Boolean var1) {
      this.autoPreInstallAllowed = var1;
   }

   public Boolean isAutoUpgradeAllowed() {
      return this.autoUpgradeAllowed;
   }

   public void setAutoUpgradeAllowed(Boolean var1) {
      this.autoUpgradeAllowed = var1;
   }

   public Boolean isPartialUpgradeAllowed() {
      return this.partialUpgradeAllowed;
   }

   public void setPartialUpgradeAllowed(Boolean var1) {
      this.partialUpgradeAllowed = var1;
   }
}
