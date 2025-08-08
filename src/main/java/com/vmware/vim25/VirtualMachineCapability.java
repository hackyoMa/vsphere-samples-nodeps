package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineCapability",
   propOrder = {"snapshotOperationsSupported", "multipleSnapshotsSupported", "snapshotConfigSupported", "poweredOffSnapshotsSupported", "memorySnapshotsSupported", "revertToSnapshotSupported", "quiescedSnapshotsSupported", "disableSnapshotsSupported", "lockSnapshotsSupported", "consolePreferencesSupported", "cpuFeatureMaskSupported", "s1AcpiManagementSupported", "settingScreenResolutionSupported", "toolsAutoUpdateSupported", "vmNpivWwnSupported", "npivWwnOnNonRdmVmSupported", "vmNpivWwnDisableSupported", "vmNpivWwnUpdateSupported", "swapPlacementSupported", "toolsSyncTimeSupported", "virtualMmuUsageSupported", "diskSharesSupported", "bootOptionsSupported", "bootRetryOptionsSupported", "settingVideoRamSizeSupported", "settingDisplayTopologySupported", "recordReplaySupported", "changeTrackingSupported", "multipleCoresPerSocketSupported", "hostBasedReplicationSupported", "guestAutoLockSupported", "memoryReservationLockSupported", "featureRequirementSupported", "poweredOnMonitorTypeChangeSupported", "seSparseDiskSupported", "nestedHVSupported", "vpmcSupported", "secureBootSupported", "perVmEvcSupported", "virtualMmuUsageIgnored", "virtualExecUsageIgnored", "diskOnlySnapshotOnSuspendedVMSupported"}
)
public class VirtualMachineCapability extends DynamicData {
   protected boolean snapshotOperationsSupported;
   protected boolean multipleSnapshotsSupported;
   protected boolean snapshotConfigSupported;
   protected boolean poweredOffSnapshotsSupported;
   protected boolean memorySnapshotsSupported;
   protected boolean revertToSnapshotSupported;
   protected boolean quiescedSnapshotsSupported;
   protected boolean disableSnapshotsSupported;
   protected boolean lockSnapshotsSupported;
   protected boolean consolePreferencesSupported;
   protected boolean cpuFeatureMaskSupported;
   protected boolean s1AcpiManagementSupported;
   protected boolean settingScreenResolutionSupported;
   protected boolean toolsAutoUpdateSupported;
   protected boolean vmNpivWwnSupported;
   protected boolean npivWwnOnNonRdmVmSupported;
   protected Boolean vmNpivWwnDisableSupported;
   protected Boolean vmNpivWwnUpdateSupported;
   protected boolean swapPlacementSupported;
   protected boolean toolsSyncTimeSupported;
   protected boolean virtualMmuUsageSupported;
   protected boolean diskSharesSupported;
   protected boolean bootOptionsSupported;
   protected Boolean bootRetryOptionsSupported;
   protected boolean settingVideoRamSizeSupported;
   protected Boolean settingDisplayTopologySupported;
   protected Boolean recordReplaySupported;
   protected Boolean changeTrackingSupported;
   protected Boolean multipleCoresPerSocketSupported;
   protected Boolean hostBasedReplicationSupported;
   protected Boolean guestAutoLockSupported;
   protected Boolean memoryReservationLockSupported;
   protected Boolean featureRequirementSupported;
   protected Boolean poweredOnMonitorTypeChangeSupported;
   protected Boolean seSparseDiskSupported;
   protected Boolean nestedHVSupported;
   @XmlElement(
      name = "vPMCSupported"
   )
   protected Boolean vpmcSupported;
   protected Boolean secureBootSupported;
   protected Boolean perVmEvcSupported;
   protected Boolean virtualMmuUsageIgnored;
   protected Boolean virtualExecUsageIgnored;
   protected Boolean diskOnlySnapshotOnSuspendedVMSupported;

   public boolean isSnapshotOperationsSupported() {
      return this.snapshotOperationsSupported;
   }

   public void setSnapshotOperationsSupported(boolean var1) {
      this.snapshotOperationsSupported = var1;
   }

   public boolean isMultipleSnapshotsSupported() {
      return this.multipleSnapshotsSupported;
   }

   public void setMultipleSnapshotsSupported(boolean var1) {
      this.multipleSnapshotsSupported = var1;
   }

   public boolean isSnapshotConfigSupported() {
      return this.snapshotConfigSupported;
   }

   public void setSnapshotConfigSupported(boolean var1) {
      this.snapshotConfigSupported = var1;
   }

   public boolean isPoweredOffSnapshotsSupported() {
      return this.poweredOffSnapshotsSupported;
   }

   public void setPoweredOffSnapshotsSupported(boolean var1) {
      this.poweredOffSnapshotsSupported = var1;
   }

   public boolean isMemorySnapshotsSupported() {
      return this.memorySnapshotsSupported;
   }

   public void setMemorySnapshotsSupported(boolean var1) {
      this.memorySnapshotsSupported = var1;
   }

   public boolean isRevertToSnapshotSupported() {
      return this.revertToSnapshotSupported;
   }

   public void setRevertToSnapshotSupported(boolean var1) {
      this.revertToSnapshotSupported = var1;
   }

   public boolean isQuiescedSnapshotsSupported() {
      return this.quiescedSnapshotsSupported;
   }

   public void setQuiescedSnapshotsSupported(boolean var1) {
      this.quiescedSnapshotsSupported = var1;
   }

   public boolean isDisableSnapshotsSupported() {
      return this.disableSnapshotsSupported;
   }

   public void setDisableSnapshotsSupported(boolean var1) {
      this.disableSnapshotsSupported = var1;
   }

   public boolean isLockSnapshotsSupported() {
      return this.lockSnapshotsSupported;
   }

   public void setLockSnapshotsSupported(boolean var1) {
      this.lockSnapshotsSupported = var1;
   }

   public boolean isConsolePreferencesSupported() {
      return this.consolePreferencesSupported;
   }

   public void setConsolePreferencesSupported(boolean var1) {
      this.consolePreferencesSupported = var1;
   }

   public boolean isCpuFeatureMaskSupported() {
      return this.cpuFeatureMaskSupported;
   }

   public void setCpuFeatureMaskSupported(boolean var1) {
      this.cpuFeatureMaskSupported = var1;
   }

   public boolean isS1AcpiManagementSupported() {
      return this.s1AcpiManagementSupported;
   }

   public void setS1AcpiManagementSupported(boolean var1) {
      this.s1AcpiManagementSupported = var1;
   }

   public boolean isSettingScreenResolutionSupported() {
      return this.settingScreenResolutionSupported;
   }

   public void setSettingScreenResolutionSupported(boolean var1) {
      this.settingScreenResolutionSupported = var1;
   }

   public boolean isToolsAutoUpdateSupported() {
      return this.toolsAutoUpdateSupported;
   }

   public void setToolsAutoUpdateSupported(boolean var1) {
      this.toolsAutoUpdateSupported = var1;
   }

   public boolean isVmNpivWwnSupported() {
      return this.vmNpivWwnSupported;
   }

   public void setVmNpivWwnSupported(boolean var1) {
      this.vmNpivWwnSupported = var1;
   }

   public boolean isNpivWwnOnNonRdmVmSupported() {
      return this.npivWwnOnNonRdmVmSupported;
   }

   public void setNpivWwnOnNonRdmVmSupported(boolean var1) {
      this.npivWwnOnNonRdmVmSupported = var1;
   }

   public Boolean isVmNpivWwnDisableSupported() {
      return this.vmNpivWwnDisableSupported;
   }

   public void setVmNpivWwnDisableSupported(Boolean var1) {
      this.vmNpivWwnDisableSupported = var1;
   }

   public Boolean isVmNpivWwnUpdateSupported() {
      return this.vmNpivWwnUpdateSupported;
   }

   public void setVmNpivWwnUpdateSupported(Boolean var1) {
      this.vmNpivWwnUpdateSupported = var1;
   }

   public boolean isSwapPlacementSupported() {
      return this.swapPlacementSupported;
   }

   public void setSwapPlacementSupported(boolean var1) {
      this.swapPlacementSupported = var1;
   }

   public boolean isToolsSyncTimeSupported() {
      return this.toolsSyncTimeSupported;
   }

   public void setToolsSyncTimeSupported(boolean var1) {
      this.toolsSyncTimeSupported = var1;
   }

   public boolean isVirtualMmuUsageSupported() {
      return this.virtualMmuUsageSupported;
   }

   public void setVirtualMmuUsageSupported(boolean var1) {
      this.virtualMmuUsageSupported = var1;
   }

   public boolean isDiskSharesSupported() {
      return this.diskSharesSupported;
   }

   public void setDiskSharesSupported(boolean var1) {
      this.diskSharesSupported = var1;
   }

   public boolean isBootOptionsSupported() {
      return this.bootOptionsSupported;
   }

   public void setBootOptionsSupported(boolean var1) {
      this.bootOptionsSupported = var1;
   }

   public Boolean isBootRetryOptionsSupported() {
      return this.bootRetryOptionsSupported;
   }

   public void setBootRetryOptionsSupported(Boolean var1) {
      this.bootRetryOptionsSupported = var1;
   }

   public boolean isSettingVideoRamSizeSupported() {
      return this.settingVideoRamSizeSupported;
   }

   public void setSettingVideoRamSizeSupported(boolean var1) {
      this.settingVideoRamSizeSupported = var1;
   }

   public Boolean isSettingDisplayTopologySupported() {
      return this.settingDisplayTopologySupported;
   }

   public void setSettingDisplayTopologySupported(Boolean var1) {
      this.settingDisplayTopologySupported = var1;
   }

   public Boolean isRecordReplaySupported() {
      return this.recordReplaySupported;
   }

   public void setRecordReplaySupported(Boolean var1) {
      this.recordReplaySupported = var1;
   }

   public Boolean isChangeTrackingSupported() {
      return this.changeTrackingSupported;
   }

   public void setChangeTrackingSupported(Boolean var1) {
      this.changeTrackingSupported = var1;
   }

   public Boolean isMultipleCoresPerSocketSupported() {
      return this.multipleCoresPerSocketSupported;
   }

   public void setMultipleCoresPerSocketSupported(Boolean var1) {
      this.multipleCoresPerSocketSupported = var1;
   }

   public Boolean isHostBasedReplicationSupported() {
      return this.hostBasedReplicationSupported;
   }

   public void setHostBasedReplicationSupported(Boolean var1) {
      this.hostBasedReplicationSupported = var1;
   }

   public Boolean isGuestAutoLockSupported() {
      return this.guestAutoLockSupported;
   }

   public void setGuestAutoLockSupported(Boolean var1) {
      this.guestAutoLockSupported = var1;
   }

   public Boolean isMemoryReservationLockSupported() {
      return this.memoryReservationLockSupported;
   }

   public void setMemoryReservationLockSupported(Boolean var1) {
      this.memoryReservationLockSupported = var1;
   }

   public Boolean isFeatureRequirementSupported() {
      return this.featureRequirementSupported;
   }

   public void setFeatureRequirementSupported(Boolean var1) {
      this.featureRequirementSupported = var1;
   }

   public Boolean isPoweredOnMonitorTypeChangeSupported() {
      return this.poweredOnMonitorTypeChangeSupported;
   }

   public void setPoweredOnMonitorTypeChangeSupported(Boolean var1) {
      this.poweredOnMonitorTypeChangeSupported = var1;
   }

   public Boolean isSeSparseDiskSupported() {
      return this.seSparseDiskSupported;
   }

   public void setSeSparseDiskSupported(Boolean var1) {
      this.seSparseDiskSupported = var1;
   }

   public Boolean isNestedHVSupported() {
      return this.nestedHVSupported;
   }

   public void setNestedHVSupported(Boolean var1) {
      this.nestedHVSupported = var1;
   }

   public Boolean isVPMCSupported() {
      return this.vpmcSupported;
   }

   public void setVPMCSupported(Boolean var1) {
      this.vpmcSupported = var1;
   }

   public Boolean isSecureBootSupported() {
      return this.secureBootSupported;
   }

   public void setSecureBootSupported(Boolean var1) {
      this.secureBootSupported = var1;
   }

   public Boolean isPerVmEvcSupported() {
      return this.perVmEvcSupported;
   }

   public void setPerVmEvcSupported(Boolean var1) {
      this.perVmEvcSupported = var1;
   }

   public Boolean isVirtualMmuUsageIgnored() {
      return this.virtualMmuUsageIgnored;
   }

   public void setVirtualMmuUsageIgnored(Boolean var1) {
      this.virtualMmuUsageIgnored = var1;
   }

   public Boolean isVirtualExecUsageIgnored() {
      return this.virtualExecUsageIgnored;
   }

   public void setVirtualExecUsageIgnored(Boolean var1) {
      this.virtualExecUsageIgnored = var1;
   }

   public Boolean isDiskOnlySnapshotOnSuspendedVMSupported() {
      return this.diskOnlySnapshotOnSuspendedVMSupported;
   }

   public void setDiskOnlySnapshotOnSuspendedVMSupported(Boolean var1) {
      this.diskOnlySnapshotOnSuspendedVMSupported = var1;
   }
}
