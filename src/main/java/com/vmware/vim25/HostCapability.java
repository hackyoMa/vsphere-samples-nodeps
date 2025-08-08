package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostCapability",
   propOrder = {"recursiveResourcePoolsSupported", "cpuMemoryResourceConfigurationSupported", "rebootSupported", "shutdownSupported", "vmotionSupported", "standbySupported", "ipmiSupported", "maxSupportedVMs", "maxRunningVMs", "maxSupportedVcpus", "maxRegisteredVMs", "datastorePrincipalSupported", "sanSupported", "nfsSupported", "iscsiSupported", "vlanTaggingSupported", "nicTeamingSupported", "highGuestMemSupported", "maintenanceModeSupported", "suspendedRelocateSupported", "restrictedSnapshotRelocateSupported", "perVmSwapFiles", "localSwapDatastoreSupported", "unsharedSwapVMotionSupported", "backgroundSnapshotsSupported", "preAssignedPCIUnitNumbersSupported", "screenshotSupported", "scaledScreenshotSupported", "storageVMotionSupported", "vmotionWithStorageVMotionSupported", "vmotionAcrossNetworkSupported", "maxNumDisksSVMotion", "hbrNicSelectionSupported", "vrNfcNicSelectionSupported", "recordReplaySupported", "ftSupported", "replayUnsupportedReason", "replayCompatibilityIssues", "smpFtSupported", "ftCompatibilityIssues", "smpFtCompatibilityIssues", "maxVcpusPerFtVm", "loginBySSLThumbprintSupported", "cloneFromSnapshotSupported", "deltaDiskBackingsSupported", "perVMNetworkTrafficShapingSupported", "tpmSupported", "tpmVersion", "txtEnabled", "supportedCpuFeature", "virtualExecUsageSupported", "storageIORMSupported", "vmDirectPathGen2Supported", "vmDirectPathGen2UnsupportedReason", "vmDirectPathGen2UnsupportedReasonExtended", "supportedVmfsMajorVersion", "vStorageCapable", "snapshotRelayoutSupported", "firewallIpRulesSupported", "servicePackageInfoSupported", "maxHostRunningVms", "maxHostSupportedVcpus", "vmfsDatastoreMountCapable", "eightPlusHostVmfsSharedAccessSupported", "nestedHVSupported", "vpmcSupported", "interVMCommunicationThroughVMCISupported", "scheduledHardwareUpgradeSupported", "featureCapabilitiesSupported", "latencySensitivitySupported", "storagePolicySupported", "accel3DSupported", "reliableMemoryAware", "multipleNetworkStackInstanceSupported", "messageBusProxySupported", "vsanSupported", "vFlashSupported", "hostAccessManagerSupported", "provisioningNicSelectionSupported", "nfs41Supported", "nfs41Krb5ISupported", "turnDiskLocatorLedSupported", "virtualVolumeDatastoreSupported", "markAsSsdSupported", "markAsLocalSupported", "smartCardAuthenticationSupported", "pMemSupported", "pMemSnapshotSupported", "cryptoSupported", "oneKVolumeAPIsSupported", "gatewayOnNicSupported", "upitSupported", "cpuHwMmuSupported", "encryptedVMotionSupported", "encryptionChangeOnAddRemoveSupported", "encryptionHotOperationSupported", "encryptionWithSnapshotsSupported", "encryptionFaultToleranceSupported", "encryptionMemorySaveSupported", "encryptionRDMSupported", "encryptionVFlashSupported", "encryptionCBRCSupported", "encryptionHBRSupported", "ftEfiSupported", "unmapMethodSupported", "maxMemMBPerFtVm", "virtualMmuUsageIgnored", "virtualExecUsageIgnored", "vmCreateDateSupported", "vmfs3EOLSupported", "ftVmcpSupported"}
)
public class HostCapability extends DynamicData {
   protected boolean recursiveResourcePoolsSupported;
   protected boolean cpuMemoryResourceConfigurationSupported;
   protected boolean rebootSupported;
   protected boolean shutdownSupported;
   protected boolean vmotionSupported;
   protected boolean standbySupported;
   protected Boolean ipmiSupported;
   protected Integer maxSupportedVMs;
   protected Integer maxRunningVMs;
   protected Integer maxSupportedVcpus;
   protected Integer maxRegisteredVMs;
   protected boolean datastorePrincipalSupported;
   protected boolean sanSupported;
   protected boolean nfsSupported;
   protected boolean iscsiSupported;
   protected boolean vlanTaggingSupported;
   protected boolean nicTeamingSupported;
   protected boolean highGuestMemSupported;
   protected boolean maintenanceModeSupported;
   protected boolean suspendedRelocateSupported;
   protected boolean restrictedSnapshotRelocateSupported;
   protected boolean perVmSwapFiles;
   protected boolean localSwapDatastoreSupported;
   protected boolean unsharedSwapVMotionSupported;
   protected boolean backgroundSnapshotsSupported;
   protected boolean preAssignedPCIUnitNumbersSupported;
   protected boolean screenshotSupported;
   protected boolean scaledScreenshotSupported;
   protected Boolean storageVMotionSupported;
   protected Boolean vmotionWithStorageVMotionSupported;
   protected Boolean vmotionAcrossNetworkSupported;
   protected Integer maxNumDisksSVMotion;
   protected Boolean hbrNicSelectionSupported;
   protected Boolean vrNfcNicSelectionSupported;
   protected Boolean recordReplaySupported;
   protected Boolean ftSupported;
   protected String replayUnsupportedReason;
   protected List<String> replayCompatibilityIssues;
   protected Boolean smpFtSupported;
   protected List<String> ftCompatibilityIssues;
   protected List<String> smpFtCompatibilityIssues;
   protected Integer maxVcpusPerFtVm;
   protected Boolean loginBySSLThumbprintSupported;
   protected Boolean cloneFromSnapshotSupported;
   protected Boolean deltaDiskBackingsSupported;
   protected Boolean perVMNetworkTrafficShapingSupported;
   protected Boolean tpmSupported;
   protected String tpmVersion;
   protected Boolean txtEnabled;
   protected List<HostCpuIdInfo> supportedCpuFeature;
   protected Boolean virtualExecUsageSupported;
   protected Boolean storageIORMSupported;
   protected Boolean vmDirectPathGen2Supported;
   protected List<String> vmDirectPathGen2UnsupportedReason;
   protected String vmDirectPathGen2UnsupportedReasonExtended;
   @XmlElement(
      type = Integer.class
   )
   protected List<Integer> supportedVmfsMajorVersion;
   protected Boolean vStorageCapable;
   protected Boolean snapshotRelayoutSupported;
   protected Boolean firewallIpRulesSupported;
   protected Boolean servicePackageInfoSupported;
   protected Integer maxHostRunningVms;
   protected Integer maxHostSupportedVcpus;
   protected Boolean vmfsDatastoreMountCapable;
   protected Boolean eightPlusHostVmfsSharedAccessSupported;
   protected Boolean nestedHVSupported;
   @XmlElement(
      name = "vPMCSupported"
   )
   protected Boolean vpmcSupported;
   protected Boolean interVMCommunicationThroughVMCISupported;
   protected Boolean scheduledHardwareUpgradeSupported;
   protected Boolean featureCapabilitiesSupported;
   protected Boolean latencySensitivitySupported;
   protected Boolean storagePolicySupported;
   @XmlElement(
      name = "accel3dSupported"
   )
   protected Boolean accel3DSupported;
   protected Boolean reliableMemoryAware;
   protected Boolean multipleNetworkStackInstanceSupported;
   protected Boolean messageBusProxySupported;
   protected Boolean vsanSupported;
   protected Boolean vFlashSupported;
   protected Boolean hostAccessManagerSupported;
   protected Boolean provisioningNicSelectionSupported;
   protected Boolean nfs41Supported;
   @XmlElement(
      name = "nfs41Krb5iSupported"
   )
   protected Boolean nfs41Krb5ISupported;
   protected Boolean turnDiskLocatorLedSupported;
   protected Boolean virtualVolumeDatastoreSupported;
   protected Boolean markAsSsdSupported;
   protected Boolean markAsLocalSupported;
   protected Boolean smartCardAuthenticationSupported;
   protected Boolean pMemSupported;
   protected Boolean pMemSnapshotSupported;
   protected Boolean cryptoSupported;
   protected Boolean oneKVolumeAPIsSupported;
   protected Boolean gatewayOnNicSupported;
   protected Boolean upitSupported;
   protected Boolean cpuHwMmuSupported;
   protected Boolean encryptedVMotionSupported;
   protected Boolean encryptionChangeOnAddRemoveSupported;
   protected Boolean encryptionHotOperationSupported;
   protected Boolean encryptionWithSnapshotsSupported;
   protected Boolean encryptionFaultToleranceSupported;
   protected Boolean encryptionMemorySaveSupported;
   protected Boolean encryptionRDMSupported;
   protected Boolean encryptionVFlashSupported;
   protected Boolean encryptionCBRCSupported;
   protected Boolean encryptionHBRSupported;
   protected Boolean ftEfiSupported;
   protected String unmapMethodSupported;
   protected Integer maxMemMBPerFtVm;
   protected Boolean virtualMmuUsageIgnored;
   protected Boolean virtualExecUsageIgnored;
   protected Boolean vmCreateDateSupported;
   protected Boolean vmfs3EOLSupported;
   protected Boolean ftVmcpSupported;

   public boolean isRecursiveResourcePoolsSupported() {
      return this.recursiveResourcePoolsSupported;
   }

   public void setRecursiveResourcePoolsSupported(boolean var1) {
      this.recursiveResourcePoolsSupported = var1;
   }

   public boolean isCpuMemoryResourceConfigurationSupported() {
      return this.cpuMemoryResourceConfigurationSupported;
   }

   public void setCpuMemoryResourceConfigurationSupported(boolean var1) {
      this.cpuMemoryResourceConfigurationSupported = var1;
   }

   public boolean isRebootSupported() {
      return this.rebootSupported;
   }

   public void setRebootSupported(boolean var1) {
      this.rebootSupported = var1;
   }

   public boolean isShutdownSupported() {
      return this.shutdownSupported;
   }

   public void setShutdownSupported(boolean var1) {
      this.shutdownSupported = var1;
   }

   public boolean isVmotionSupported() {
      return this.vmotionSupported;
   }

   public void setVmotionSupported(boolean var1) {
      this.vmotionSupported = var1;
   }

   public boolean isStandbySupported() {
      return this.standbySupported;
   }

   public void setStandbySupported(boolean var1) {
      this.standbySupported = var1;
   }

   public Boolean isIpmiSupported() {
      return this.ipmiSupported;
   }

   public void setIpmiSupported(Boolean var1) {
      this.ipmiSupported = var1;
   }

   public Integer getMaxSupportedVMs() {
      return this.maxSupportedVMs;
   }

   public void setMaxSupportedVMs(Integer var1) {
      this.maxSupportedVMs = var1;
   }

   public Integer getMaxRunningVMs() {
      return this.maxRunningVMs;
   }

   public void setMaxRunningVMs(Integer var1) {
      this.maxRunningVMs = var1;
   }

   public Integer getMaxSupportedVcpus() {
      return this.maxSupportedVcpus;
   }

   public void setMaxSupportedVcpus(Integer var1) {
      this.maxSupportedVcpus = var1;
   }

   public Integer getMaxRegisteredVMs() {
      return this.maxRegisteredVMs;
   }

   public void setMaxRegisteredVMs(Integer var1) {
      this.maxRegisteredVMs = var1;
   }

   public boolean isDatastorePrincipalSupported() {
      return this.datastorePrincipalSupported;
   }

   public void setDatastorePrincipalSupported(boolean var1) {
      this.datastorePrincipalSupported = var1;
   }

   public boolean isSanSupported() {
      return this.sanSupported;
   }

   public void setSanSupported(boolean var1) {
      this.sanSupported = var1;
   }

   public boolean isNfsSupported() {
      return this.nfsSupported;
   }

   public void setNfsSupported(boolean var1) {
      this.nfsSupported = var1;
   }

   public boolean isIscsiSupported() {
      return this.iscsiSupported;
   }

   public void setIscsiSupported(boolean var1) {
      this.iscsiSupported = var1;
   }

   public boolean isVlanTaggingSupported() {
      return this.vlanTaggingSupported;
   }

   public void setVlanTaggingSupported(boolean var1) {
      this.vlanTaggingSupported = var1;
   }

   public boolean isNicTeamingSupported() {
      return this.nicTeamingSupported;
   }

   public void setNicTeamingSupported(boolean var1) {
      this.nicTeamingSupported = var1;
   }

   public boolean isHighGuestMemSupported() {
      return this.highGuestMemSupported;
   }

   public void setHighGuestMemSupported(boolean var1) {
      this.highGuestMemSupported = var1;
   }

   public boolean isMaintenanceModeSupported() {
      return this.maintenanceModeSupported;
   }

   public void setMaintenanceModeSupported(boolean var1) {
      this.maintenanceModeSupported = var1;
   }

   public boolean isSuspendedRelocateSupported() {
      return this.suspendedRelocateSupported;
   }

   public void setSuspendedRelocateSupported(boolean var1) {
      this.suspendedRelocateSupported = var1;
   }

   public boolean isRestrictedSnapshotRelocateSupported() {
      return this.restrictedSnapshotRelocateSupported;
   }

   public void setRestrictedSnapshotRelocateSupported(boolean var1) {
      this.restrictedSnapshotRelocateSupported = var1;
   }

   public boolean isPerVmSwapFiles() {
      return this.perVmSwapFiles;
   }

   public void setPerVmSwapFiles(boolean var1) {
      this.perVmSwapFiles = var1;
   }

   public boolean isLocalSwapDatastoreSupported() {
      return this.localSwapDatastoreSupported;
   }

   public void setLocalSwapDatastoreSupported(boolean var1) {
      this.localSwapDatastoreSupported = var1;
   }

   public boolean isUnsharedSwapVMotionSupported() {
      return this.unsharedSwapVMotionSupported;
   }

   public void setUnsharedSwapVMotionSupported(boolean var1) {
      this.unsharedSwapVMotionSupported = var1;
   }

   public boolean isBackgroundSnapshotsSupported() {
      return this.backgroundSnapshotsSupported;
   }

   public void setBackgroundSnapshotsSupported(boolean var1) {
      this.backgroundSnapshotsSupported = var1;
   }

   public boolean isPreAssignedPCIUnitNumbersSupported() {
      return this.preAssignedPCIUnitNumbersSupported;
   }

   public void setPreAssignedPCIUnitNumbersSupported(boolean var1) {
      this.preAssignedPCIUnitNumbersSupported = var1;
   }

   public boolean isScreenshotSupported() {
      return this.screenshotSupported;
   }

   public void setScreenshotSupported(boolean var1) {
      this.screenshotSupported = var1;
   }

   public boolean isScaledScreenshotSupported() {
      return this.scaledScreenshotSupported;
   }

   public void setScaledScreenshotSupported(boolean var1) {
      this.scaledScreenshotSupported = var1;
   }

   public Boolean isStorageVMotionSupported() {
      return this.storageVMotionSupported;
   }

   public void setStorageVMotionSupported(Boolean var1) {
      this.storageVMotionSupported = var1;
   }

   public Boolean isVmotionWithStorageVMotionSupported() {
      return this.vmotionWithStorageVMotionSupported;
   }

   public void setVmotionWithStorageVMotionSupported(Boolean var1) {
      this.vmotionWithStorageVMotionSupported = var1;
   }

   public Boolean isVmotionAcrossNetworkSupported() {
      return this.vmotionAcrossNetworkSupported;
   }

   public void setVmotionAcrossNetworkSupported(Boolean var1) {
      this.vmotionAcrossNetworkSupported = var1;
   }

   public Integer getMaxNumDisksSVMotion() {
      return this.maxNumDisksSVMotion;
   }

   public void setMaxNumDisksSVMotion(Integer var1) {
      this.maxNumDisksSVMotion = var1;
   }

   public Boolean isHbrNicSelectionSupported() {
      return this.hbrNicSelectionSupported;
   }

   public void setHbrNicSelectionSupported(Boolean var1) {
      this.hbrNicSelectionSupported = var1;
   }

   public Boolean isVrNfcNicSelectionSupported() {
      return this.vrNfcNicSelectionSupported;
   }

   public void setVrNfcNicSelectionSupported(Boolean var1) {
      this.vrNfcNicSelectionSupported = var1;
   }

   public Boolean isRecordReplaySupported() {
      return this.recordReplaySupported;
   }

   public void setRecordReplaySupported(Boolean var1) {
      this.recordReplaySupported = var1;
   }

   public Boolean isFtSupported() {
      return this.ftSupported;
   }

   public void setFtSupported(Boolean var1) {
      this.ftSupported = var1;
   }

   public String getReplayUnsupportedReason() {
      return this.replayUnsupportedReason;
   }

   public void setReplayUnsupportedReason(String var1) {
      this.replayUnsupportedReason = var1;
   }

   public List<String> getReplayCompatibilityIssues() {
      if (this.replayCompatibilityIssues == null) {
         this.replayCompatibilityIssues = new ArrayList();
      }

      return this.replayCompatibilityIssues;
   }

   public Boolean isSmpFtSupported() {
      return this.smpFtSupported;
   }

   public void setSmpFtSupported(Boolean var1) {
      this.smpFtSupported = var1;
   }

   public List<String> getFtCompatibilityIssues() {
      if (this.ftCompatibilityIssues == null) {
         this.ftCompatibilityIssues = new ArrayList();
      }

      return this.ftCompatibilityIssues;
   }

   public List<String> getSmpFtCompatibilityIssues() {
      if (this.smpFtCompatibilityIssues == null) {
         this.smpFtCompatibilityIssues = new ArrayList();
      }

      return this.smpFtCompatibilityIssues;
   }

   public Integer getMaxVcpusPerFtVm() {
      return this.maxVcpusPerFtVm;
   }

   public void setMaxVcpusPerFtVm(Integer var1) {
      this.maxVcpusPerFtVm = var1;
   }

   public Boolean isLoginBySSLThumbprintSupported() {
      return this.loginBySSLThumbprintSupported;
   }

   public void setLoginBySSLThumbprintSupported(Boolean var1) {
      this.loginBySSLThumbprintSupported = var1;
   }

   public Boolean isCloneFromSnapshotSupported() {
      return this.cloneFromSnapshotSupported;
   }

   public void setCloneFromSnapshotSupported(Boolean var1) {
      this.cloneFromSnapshotSupported = var1;
   }

   public Boolean isDeltaDiskBackingsSupported() {
      return this.deltaDiskBackingsSupported;
   }

   public void setDeltaDiskBackingsSupported(Boolean var1) {
      this.deltaDiskBackingsSupported = var1;
   }

   public Boolean isPerVMNetworkTrafficShapingSupported() {
      return this.perVMNetworkTrafficShapingSupported;
   }

   public void setPerVMNetworkTrafficShapingSupported(Boolean var1) {
      this.perVMNetworkTrafficShapingSupported = var1;
   }

   public Boolean isTpmSupported() {
      return this.tpmSupported;
   }

   public void setTpmSupported(Boolean var1) {
      this.tpmSupported = var1;
   }

   public String getTpmVersion() {
      return this.tpmVersion;
   }

   public void setTpmVersion(String var1) {
      this.tpmVersion = var1;
   }

   public Boolean isTxtEnabled() {
      return this.txtEnabled;
   }

   public void setTxtEnabled(Boolean var1) {
      this.txtEnabled = var1;
   }

   public List<HostCpuIdInfo> getSupportedCpuFeature() {
      if (this.supportedCpuFeature == null) {
         this.supportedCpuFeature = new ArrayList();
      }

      return this.supportedCpuFeature;
   }

   public Boolean isVirtualExecUsageSupported() {
      return this.virtualExecUsageSupported;
   }

   public void setVirtualExecUsageSupported(Boolean var1) {
      this.virtualExecUsageSupported = var1;
   }

   public Boolean isStorageIORMSupported() {
      return this.storageIORMSupported;
   }

   public void setStorageIORMSupported(Boolean var1) {
      this.storageIORMSupported = var1;
   }

   public Boolean isVmDirectPathGen2Supported() {
      return this.vmDirectPathGen2Supported;
   }

   public void setVmDirectPathGen2Supported(Boolean var1) {
      this.vmDirectPathGen2Supported = var1;
   }

   public List<String> getVmDirectPathGen2UnsupportedReason() {
      if (this.vmDirectPathGen2UnsupportedReason == null) {
         this.vmDirectPathGen2UnsupportedReason = new ArrayList();
      }

      return this.vmDirectPathGen2UnsupportedReason;
   }

   public String getVmDirectPathGen2UnsupportedReasonExtended() {
      return this.vmDirectPathGen2UnsupportedReasonExtended;
   }

   public void setVmDirectPathGen2UnsupportedReasonExtended(String var1) {
      this.vmDirectPathGen2UnsupportedReasonExtended = var1;
   }

   public List<Integer> getSupportedVmfsMajorVersion() {
      if (this.supportedVmfsMajorVersion == null) {
         this.supportedVmfsMajorVersion = new ArrayList();
      }

      return this.supportedVmfsMajorVersion;
   }

   public Boolean isVStorageCapable() {
      return this.vStorageCapable;
   }

   public void setVStorageCapable(Boolean var1) {
      this.vStorageCapable = var1;
   }

   public Boolean isSnapshotRelayoutSupported() {
      return this.snapshotRelayoutSupported;
   }

   public void setSnapshotRelayoutSupported(Boolean var1) {
      this.snapshotRelayoutSupported = var1;
   }

   public Boolean isFirewallIpRulesSupported() {
      return this.firewallIpRulesSupported;
   }

   public void setFirewallIpRulesSupported(Boolean var1) {
      this.firewallIpRulesSupported = var1;
   }

   public Boolean isServicePackageInfoSupported() {
      return this.servicePackageInfoSupported;
   }

   public void setServicePackageInfoSupported(Boolean var1) {
      this.servicePackageInfoSupported = var1;
   }

   public Integer getMaxHostRunningVms() {
      return this.maxHostRunningVms;
   }

   public void setMaxHostRunningVms(Integer var1) {
      this.maxHostRunningVms = var1;
   }

   public Integer getMaxHostSupportedVcpus() {
      return this.maxHostSupportedVcpus;
   }

   public void setMaxHostSupportedVcpus(Integer var1) {
      this.maxHostSupportedVcpus = var1;
   }

   public Boolean isVmfsDatastoreMountCapable() {
      return this.vmfsDatastoreMountCapable;
   }

   public void setVmfsDatastoreMountCapable(Boolean var1) {
      this.vmfsDatastoreMountCapable = var1;
   }

   public Boolean isEightPlusHostVmfsSharedAccessSupported() {
      return this.eightPlusHostVmfsSharedAccessSupported;
   }

   public void setEightPlusHostVmfsSharedAccessSupported(Boolean var1) {
      this.eightPlusHostVmfsSharedAccessSupported = var1;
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

   public Boolean isInterVMCommunicationThroughVMCISupported() {
      return this.interVMCommunicationThroughVMCISupported;
   }

   public void setInterVMCommunicationThroughVMCISupported(Boolean var1) {
      this.interVMCommunicationThroughVMCISupported = var1;
   }

   public Boolean isScheduledHardwareUpgradeSupported() {
      return this.scheduledHardwareUpgradeSupported;
   }

   public void setScheduledHardwareUpgradeSupported(Boolean var1) {
      this.scheduledHardwareUpgradeSupported = var1;
   }

   public Boolean isFeatureCapabilitiesSupported() {
      return this.featureCapabilitiesSupported;
   }

   public void setFeatureCapabilitiesSupported(Boolean var1) {
      this.featureCapabilitiesSupported = var1;
   }

   public Boolean isLatencySensitivitySupported() {
      return this.latencySensitivitySupported;
   }

   public void setLatencySensitivitySupported(Boolean var1) {
      this.latencySensitivitySupported = var1;
   }

   public Boolean isStoragePolicySupported() {
      return this.storagePolicySupported;
   }

   public void setStoragePolicySupported(Boolean var1) {
      this.storagePolicySupported = var1;
   }

   public Boolean isAccel3DSupported() {
      return this.accel3DSupported;
   }

   public void setAccel3DSupported(Boolean var1) {
      this.accel3DSupported = var1;
   }

   public Boolean isReliableMemoryAware() {
      return this.reliableMemoryAware;
   }

   public void setReliableMemoryAware(Boolean var1) {
      this.reliableMemoryAware = var1;
   }

   public Boolean isMultipleNetworkStackInstanceSupported() {
      return this.multipleNetworkStackInstanceSupported;
   }

   public void setMultipleNetworkStackInstanceSupported(Boolean var1) {
      this.multipleNetworkStackInstanceSupported = var1;
   }

   public Boolean isMessageBusProxySupported() {
      return this.messageBusProxySupported;
   }

   public void setMessageBusProxySupported(Boolean var1) {
      this.messageBusProxySupported = var1;
   }

   public Boolean isVsanSupported() {
      return this.vsanSupported;
   }

   public void setVsanSupported(Boolean var1) {
      this.vsanSupported = var1;
   }

   public Boolean isVFlashSupported() {
      return this.vFlashSupported;
   }

   public void setVFlashSupported(Boolean var1) {
      this.vFlashSupported = var1;
   }

   public Boolean isHostAccessManagerSupported() {
      return this.hostAccessManagerSupported;
   }

   public void setHostAccessManagerSupported(Boolean var1) {
      this.hostAccessManagerSupported = var1;
   }

   public Boolean isProvisioningNicSelectionSupported() {
      return this.provisioningNicSelectionSupported;
   }

   public void setProvisioningNicSelectionSupported(Boolean var1) {
      this.provisioningNicSelectionSupported = var1;
   }

   public Boolean isNfs41Supported() {
      return this.nfs41Supported;
   }

   public void setNfs41Supported(Boolean var1) {
      this.nfs41Supported = var1;
   }

   public Boolean isNfs41Krb5ISupported() {
      return this.nfs41Krb5ISupported;
   }

   public void setNfs41Krb5ISupported(Boolean var1) {
      this.nfs41Krb5ISupported = var1;
   }

   public Boolean isTurnDiskLocatorLedSupported() {
      return this.turnDiskLocatorLedSupported;
   }

   public void setTurnDiskLocatorLedSupported(Boolean var1) {
      this.turnDiskLocatorLedSupported = var1;
   }

   public Boolean isVirtualVolumeDatastoreSupported() {
      return this.virtualVolumeDatastoreSupported;
   }

   public void setVirtualVolumeDatastoreSupported(Boolean var1) {
      this.virtualVolumeDatastoreSupported = var1;
   }

   public Boolean isMarkAsSsdSupported() {
      return this.markAsSsdSupported;
   }

   public void setMarkAsSsdSupported(Boolean var1) {
      this.markAsSsdSupported = var1;
   }

   public Boolean isMarkAsLocalSupported() {
      return this.markAsLocalSupported;
   }

   public void setMarkAsLocalSupported(Boolean var1) {
      this.markAsLocalSupported = var1;
   }

   public Boolean isSmartCardAuthenticationSupported() {
      return this.smartCardAuthenticationSupported;
   }

   public void setSmartCardAuthenticationSupported(Boolean var1) {
      this.smartCardAuthenticationSupported = var1;
   }

   public Boolean isPMemSupported() {
      return this.pMemSupported;
   }

   public void setPMemSupported(Boolean var1) {
      this.pMemSupported = var1;
   }

   public Boolean isPMemSnapshotSupported() {
      return this.pMemSnapshotSupported;
   }

   public void setPMemSnapshotSupported(Boolean var1) {
      this.pMemSnapshotSupported = var1;
   }

   public Boolean isCryptoSupported() {
      return this.cryptoSupported;
   }

   public void setCryptoSupported(Boolean var1) {
      this.cryptoSupported = var1;
   }

   public Boolean isOneKVolumeAPIsSupported() {
      return this.oneKVolumeAPIsSupported;
   }

   public void setOneKVolumeAPIsSupported(Boolean var1) {
      this.oneKVolumeAPIsSupported = var1;
   }

   public Boolean isGatewayOnNicSupported() {
      return this.gatewayOnNicSupported;
   }

   public void setGatewayOnNicSupported(Boolean var1) {
      this.gatewayOnNicSupported = var1;
   }

   public Boolean isUpitSupported() {
      return this.upitSupported;
   }

   public void setUpitSupported(Boolean var1) {
      this.upitSupported = var1;
   }

   public Boolean isCpuHwMmuSupported() {
      return this.cpuHwMmuSupported;
   }

   public void setCpuHwMmuSupported(Boolean var1) {
      this.cpuHwMmuSupported = var1;
   }

   public Boolean isEncryptedVMotionSupported() {
      return this.encryptedVMotionSupported;
   }

   public void setEncryptedVMotionSupported(Boolean var1) {
      this.encryptedVMotionSupported = var1;
   }

   public Boolean isEncryptionChangeOnAddRemoveSupported() {
      return this.encryptionChangeOnAddRemoveSupported;
   }

   public void setEncryptionChangeOnAddRemoveSupported(Boolean var1) {
      this.encryptionChangeOnAddRemoveSupported = var1;
   }

   public Boolean isEncryptionHotOperationSupported() {
      return this.encryptionHotOperationSupported;
   }

   public void setEncryptionHotOperationSupported(Boolean var1) {
      this.encryptionHotOperationSupported = var1;
   }

   public Boolean isEncryptionWithSnapshotsSupported() {
      return this.encryptionWithSnapshotsSupported;
   }

   public void setEncryptionWithSnapshotsSupported(Boolean var1) {
      this.encryptionWithSnapshotsSupported = var1;
   }

   public Boolean isEncryptionFaultToleranceSupported() {
      return this.encryptionFaultToleranceSupported;
   }

   public void setEncryptionFaultToleranceSupported(Boolean var1) {
      this.encryptionFaultToleranceSupported = var1;
   }

   public Boolean isEncryptionMemorySaveSupported() {
      return this.encryptionMemorySaveSupported;
   }

   public void setEncryptionMemorySaveSupported(Boolean var1) {
      this.encryptionMemorySaveSupported = var1;
   }

   public Boolean isEncryptionRDMSupported() {
      return this.encryptionRDMSupported;
   }

   public void setEncryptionRDMSupported(Boolean var1) {
      this.encryptionRDMSupported = var1;
   }

   public Boolean isEncryptionVFlashSupported() {
      return this.encryptionVFlashSupported;
   }

   public void setEncryptionVFlashSupported(Boolean var1) {
      this.encryptionVFlashSupported = var1;
   }

   public Boolean isEncryptionCBRCSupported() {
      return this.encryptionCBRCSupported;
   }

   public void setEncryptionCBRCSupported(Boolean var1) {
      this.encryptionCBRCSupported = var1;
   }

   public Boolean isEncryptionHBRSupported() {
      return this.encryptionHBRSupported;
   }

   public void setEncryptionHBRSupported(Boolean var1) {
      this.encryptionHBRSupported = var1;
   }

   public Boolean isFtEfiSupported() {
      return this.ftEfiSupported;
   }

   public void setFtEfiSupported(Boolean var1) {
      this.ftEfiSupported = var1;
   }

   public String getUnmapMethodSupported() {
      return this.unmapMethodSupported;
   }

   public void setUnmapMethodSupported(String var1) {
      this.unmapMethodSupported = var1;
   }

   public Integer getMaxMemMBPerFtVm() {
      return this.maxMemMBPerFtVm;
   }

   public void setMaxMemMBPerFtVm(Integer var1) {
      this.maxMemMBPerFtVm = var1;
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

   public Boolean isVmCreateDateSupported() {
      return this.vmCreateDateSupported;
   }

   public void setVmCreateDateSupported(Boolean var1) {
      this.vmCreateDateSupported = var1;
   }

   public Boolean isVmfs3EOLSupported() {
      return this.vmfs3EOLSupported;
   }

   public void setVmfs3EOLSupported(Boolean var1) {
      this.vmfs3EOLSupported = var1;
   }

   public Boolean isFtVmcpSupported() {
      return this.ftVmcpSupported;
   }

   public void setFtVmcpSupported(Boolean var1) {
      this.ftVmcpSupported = var1;
   }
}
