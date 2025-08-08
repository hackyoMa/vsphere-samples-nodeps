package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ToolsConfigInfo",
   propOrder = {"toolsVersion", "toolsInstallType", "afterPowerOn", "afterResume", "beforeGuestStandby", "beforeGuestShutdown", "beforeGuestReboot", "toolsUpgradePolicy", "pendingCustomization", "customizationKeyId", "syncTimeWithHost", "lastInstallInfo"}
)
public class ToolsConfigInfo extends DynamicData {
   protected Integer toolsVersion;
   protected String toolsInstallType;
   protected Boolean afterPowerOn;
   protected Boolean afterResume;
   protected Boolean beforeGuestStandby;
   protected Boolean beforeGuestShutdown;
   protected Boolean beforeGuestReboot;
   protected String toolsUpgradePolicy;
   protected String pendingCustomization;
   protected CryptoKeyId customizationKeyId;
   protected Boolean syncTimeWithHost;
   protected ToolsConfigInfoToolsLastInstallInfo lastInstallInfo;

   public Integer getToolsVersion() {
      return this.toolsVersion;
   }

   public void setToolsVersion(Integer var1) {
      this.toolsVersion = var1;
   }

   public String getToolsInstallType() {
      return this.toolsInstallType;
   }

   public void setToolsInstallType(String var1) {
      this.toolsInstallType = var1;
   }

   public Boolean isAfterPowerOn() {
      return this.afterPowerOn;
   }

   public void setAfterPowerOn(Boolean var1) {
      this.afterPowerOn = var1;
   }

   public Boolean isAfterResume() {
      return this.afterResume;
   }

   public void setAfterResume(Boolean var1) {
      this.afterResume = var1;
   }

   public Boolean isBeforeGuestStandby() {
      return this.beforeGuestStandby;
   }

   public void setBeforeGuestStandby(Boolean var1) {
      this.beforeGuestStandby = var1;
   }

   public Boolean isBeforeGuestShutdown() {
      return this.beforeGuestShutdown;
   }

   public void setBeforeGuestShutdown(Boolean var1) {
      this.beforeGuestShutdown = var1;
   }

   public Boolean isBeforeGuestReboot() {
      return this.beforeGuestReboot;
   }

   public void setBeforeGuestReboot(Boolean var1) {
      this.beforeGuestReboot = var1;
   }

   public String getToolsUpgradePolicy() {
      return this.toolsUpgradePolicy;
   }

   public void setToolsUpgradePolicy(String var1) {
      this.toolsUpgradePolicy = var1;
   }

   public String getPendingCustomization() {
      return this.pendingCustomization;
   }

   public void setPendingCustomization(String var1) {
      this.pendingCustomization = var1;
   }

   public CryptoKeyId getCustomizationKeyId() {
      return this.customizationKeyId;
   }

   public void setCustomizationKeyId(CryptoKeyId var1) {
      this.customizationKeyId = var1;
   }

   public Boolean isSyncTimeWithHost() {
      return this.syncTimeWithHost;
   }

   public void setSyncTimeWithHost(Boolean var1) {
      this.syncTimeWithHost = var1;
   }

   public ToolsConfigInfoToolsLastInstallInfo getLastInstallInfo() {
      return this.lastInstallInfo;
   }

   public void setLastInstallInfo(ToolsConfigInfoToolsLastInstallInfo var1) {
      this.lastInstallInfo = var1;
   }
}
