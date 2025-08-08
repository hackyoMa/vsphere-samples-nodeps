package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineFlagInfo",
   propOrder = {"disableAcceleration", "enableLogging", "useToe", "runWithDebugInfo", "monitorType", "htSharing", "snapshotDisabled", "snapshotLocked", "diskUuidEnabled", "virtualMmuUsage", "virtualExecUsage", "snapshotPowerOffBehavior", "recordReplayEnabled", "faultToleranceType", "cbrcCacheEnabled", "vvtdEnabled", "vbsEnabled"}
)
public class VirtualMachineFlagInfo extends DynamicData {
   protected Boolean disableAcceleration;
   protected Boolean enableLogging;
   protected Boolean useToe;
   protected Boolean runWithDebugInfo;
   protected String monitorType;
   protected String htSharing;
   protected Boolean snapshotDisabled;
   protected Boolean snapshotLocked;
   protected Boolean diskUuidEnabled;
   protected String virtualMmuUsage;
   protected String virtualExecUsage;
   protected String snapshotPowerOffBehavior;
   protected Boolean recordReplayEnabled;
   protected String faultToleranceType;
   protected Boolean cbrcCacheEnabled;
   protected Boolean vvtdEnabled;
   protected Boolean vbsEnabled;

   public Boolean isDisableAcceleration() {
      return this.disableAcceleration;
   }

   public void setDisableAcceleration(Boolean var1) {
      this.disableAcceleration = var1;
   }

   public Boolean isEnableLogging() {
      return this.enableLogging;
   }

   public void setEnableLogging(Boolean var1) {
      this.enableLogging = var1;
   }

   public Boolean isUseToe() {
      return this.useToe;
   }

   public void setUseToe(Boolean var1) {
      this.useToe = var1;
   }

   public Boolean isRunWithDebugInfo() {
      return this.runWithDebugInfo;
   }

   public void setRunWithDebugInfo(Boolean var1) {
      this.runWithDebugInfo = var1;
   }

   public String getMonitorType() {
      return this.monitorType;
   }

   public void setMonitorType(String var1) {
      this.monitorType = var1;
   }

   public String getHtSharing() {
      return this.htSharing;
   }

   public void setHtSharing(String var1) {
      this.htSharing = var1;
   }

   public Boolean isSnapshotDisabled() {
      return this.snapshotDisabled;
   }

   public void setSnapshotDisabled(Boolean var1) {
      this.snapshotDisabled = var1;
   }

   public Boolean isSnapshotLocked() {
      return this.snapshotLocked;
   }

   public void setSnapshotLocked(Boolean var1) {
      this.snapshotLocked = var1;
   }

   public Boolean isDiskUuidEnabled() {
      return this.diskUuidEnabled;
   }

   public void setDiskUuidEnabled(Boolean var1) {
      this.diskUuidEnabled = var1;
   }

   public String getVirtualMmuUsage() {
      return this.virtualMmuUsage;
   }

   public void setVirtualMmuUsage(String var1) {
      this.virtualMmuUsage = var1;
   }

   public String getVirtualExecUsage() {
      return this.virtualExecUsage;
   }

   public void setVirtualExecUsage(String var1) {
      this.virtualExecUsage = var1;
   }

   public String getSnapshotPowerOffBehavior() {
      return this.snapshotPowerOffBehavior;
   }

   public void setSnapshotPowerOffBehavior(String var1) {
      this.snapshotPowerOffBehavior = var1;
   }

   public Boolean isRecordReplayEnabled() {
      return this.recordReplayEnabled;
   }

   public void setRecordReplayEnabled(Boolean var1) {
      this.recordReplayEnabled = var1;
   }

   public String getFaultToleranceType() {
      return this.faultToleranceType;
   }

   public void setFaultToleranceType(String var1) {
      this.faultToleranceType = var1;
   }

   public Boolean isCbrcCacheEnabled() {
      return this.cbrcCacheEnabled;
   }

   public void setCbrcCacheEnabled(Boolean var1) {
      this.cbrcCacheEnabled = var1;
   }

   public Boolean isVvtdEnabled() {
      return this.vvtdEnabled;
   }

   public void setVvtdEnabled(Boolean var1) {
      this.vvtdEnabled = var1;
   }

   public Boolean isVbsEnabled() {
      return this.vbsEnabled;
   }

   public void setVbsEnabled(Boolean var1) {
      this.vbsEnabled = var1;
   }
}
