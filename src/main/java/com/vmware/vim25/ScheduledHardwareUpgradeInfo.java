package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ScheduledHardwareUpgradeInfo",
   propOrder = {"upgradePolicy", "versionKey", "scheduledHardwareUpgradeStatus", "fault"}
)
public class ScheduledHardwareUpgradeInfo extends DynamicData {
   protected String upgradePolicy;
   protected String versionKey;
   protected String scheduledHardwareUpgradeStatus;
   protected LocalizedMethodFault fault;

   public String getUpgradePolicy() {
      return this.upgradePolicy;
   }

   public void setUpgradePolicy(String var1) {
      this.upgradePolicy = var1;
   }

   public String getVersionKey() {
      return this.versionKey;
   }

   public void setVersionKey(String var1) {
      this.versionKey = var1;
   }

   public String getScheduledHardwareUpgradeStatus() {
      return this.scheduledHardwareUpgradeStatus;
   }

   public void setScheduledHardwareUpgradeStatus(String var1) {
      this.scheduledHardwareUpgradeStatus = var1;
   }

   public LocalizedMethodFault getFault() {
      return this.fault;
   }

   public void setFault(LocalizedMethodFault var1) {
      this.fault = var1;
   }
}
