package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineDefaultPowerOpInfo",
   propOrder = {"powerOffType", "suspendType", "resetType", "defaultPowerOffType", "defaultSuspendType", "defaultResetType", "standbyAction"}
)
public class VirtualMachineDefaultPowerOpInfo extends DynamicData {
   protected String powerOffType;
   protected String suspendType;
   protected String resetType;
   protected String defaultPowerOffType;
   protected String defaultSuspendType;
   protected String defaultResetType;
   protected String standbyAction;

   public String getPowerOffType() {
      return this.powerOffType;
   }

   public void setPowerOffType(String var1) {
      this.powerOffType = var1;
   }

   public String getSuspendType() {
      return this.suspendType;
   }

   public void setSuspendType(String var1) {
      this.suspendType = var1;
   }

   public String getResetType() {
      return this.resetType;
   }

   public void setResetType(String var1) {
      this.resetType = var1;
   }

   public String getDefaultPowerOffType() {
      return this.defaultPowerOffType;
   }

   public void setDefaultPowerOffType(String var1) {
      this.defaultPowerOffType = var1;
   }

   public String getDefaultSuspendType() {
      return this.defaultSuspendType;
   }

   public void setDefaultSuspendType(String var1) {
      this.defaultSuspendType = var1;
   }

   public String getDefaultResetType() {
      return this.defaultResetType;
   }

   public void setDefaultResetType(String var1) {
      this.defaultResetType = var1;
   }

   public String getStandbyAction() {
      return this.standbyAction;
   }

   public void setStandbyAction(String var1) {
      this.standbyAction = var1;
   }
}
