package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineConfigInfo",
   propOrder = {"changeVersion", "modified", "name", "guestFullName", "version", "uuid", "createDate", "instanceUuid", "npivNodeWorldWideName", "npivPortWorldWideName", "npivWorldWideNameType", "npivDesiredNodeWwns", "npivDesiredPortWwns", "npivTemporaryDisabled", "npivOnNonRdmDisks", "locationId", "template", "guestId", "alternateGuestName", "annotation", "files", "tools", "flags", "consolePreferences", "defaultPowerOps", "hardware", "cpuAllocation", "memoryAllocation", "latencySensitivity", "memoryHotAddEnabled", "cpuHotAddEnabled", "cpuHotRemoveEnabled", "hotPlugMemoryLimit", "hotPlugMemoryIncrementSize", "cpuAffinity", "memoryAffinity", "networkShaper", "extraConfig", "cpuFeatureMask", "datastoreUrl", "swapPlacement", "bootOptions", "ftInfo", "repConfig", "vAppConfig", "vAssertsEnabled", "changeTrackingEnabled", "firmware", "maxMksConnections", "guestAutoLockEnabled", "managedBy", "memoryReservationLockedToMax", "initialOverhead", "nestedHVEnabled", "vpmcEnabled", "scheduledHardwareUpgradeInfo", "forkConfigInfo", "vFlashCacheReservation", "vmxConfigChecksum", "messageBusTunnelEnabled", "vmStorageObjectId", "swapStorageObjectId", "keyId", "guestIntegrityInfo", "migrateEncryption"}
)
public class VirtualMachineConfigInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String changeVersion;
   @XmlElement(
      required = true
   )
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar modified;
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected String guestFullName;
   @XmlElement(
      required = true
   )
   protected String version;
   @XmlElement(
      required = true
   )
   protected String uuid;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar createDate;
   protected String instanceUuid;
   @XmlElement(
      type = Long.class
   )
   protected List<Long> npivNodeWorldWideName;
   @XmlElement(
      type = Long.class
   )
   protected List<Long> npivPortWorldWideName;
   protected String npivWorldWideNameType;
   protected Short npivDesiredNodeWwns;
   protected Short npivDesiredPortWwns;
   protected Boolean npivTemporaryDisabled;
   protected Boolean npivOnNonRdmDisks;
   protected String locationId;
   protected boolean template;
   @XmlElement(
      required = true
   )
   protected String guestId;
   @XmlElement(
      required = true
   )
   protected String alternateGuestName;
   protected String annotation;
   @XmlElement(
      required = true
   )
   protected VirtualMachineFileInfo files;
   protected ToolsConfigInfo tools;
   @XmlElement(
      required = true
   )
   protected VirtualMachineFlagInfo flags;
   protected VirtualMachineConsolePreferences consolePreferences;
   @XmlElement(
      required = true
   )
   protected VirtualMachineDefaultPowerOpInfo defaultPowerOps;
   @XmlElement(
      required = true
   )
   protected VirtualHardware hardware;
   protected ResourceAllocationInfo cpuAllocation;
   protected ResourceAllocationInfo memoryAllocation;
   protected LatencySensitivity latencySensitivity;
   protected Boolean memoryHotAddEnabled;
   protected Boolean cpuHotAddEnabled;
   protected Boolean cpuHotRemoveEnabled;
   protected Long hotPlugMemoryLimit;
   protected Long hotPlugMemoryIncrementSize;
   protected VirtualMachineAffinityInfo cpuAffinity;
   protected VirtualMachineAffinityInfo memoryAffinity;
   protected VirtualMachineNetworkShaperInfo networkShaper;
   protected List<OptionValue> extraConfig;
   protected List<HostCpuIdInfo> cpuFeatureMask;
   protected List<VirtualMachineConfigInfoDatastoreUrlPair> datastoreUrl;
   protected String swapPlacement;
   protected VirtualMachineBootOptions bootOptions;
   protected FaultToleranceConfigInfo ftInfo;
   protected ReplicationConfigSpec repConfig;
   protected VmConfigInfo vAppConfig;
   protected Boolean vAssertsEnabled;
   protected Boolean changeTrackingEnabled;
   protected String firmware;
   protected Integer maxMksConnections;
   protected Boolean guestAutoLockEnabled;
   protected ManagedByInfo managedBy;
   protected Boolean memoryReservationLockedToMax;
   protected VirtualMachineConfigInfoOverheadInfo initialOverhead;
   protected Boolean nestedHVEnabled;
   @XmlElement(
      name = "vPMCEnabled"
   )
   protected Boolean vpmcEnabled;
   protected ScheduledHardwareUpgradeInfo scheduledHardwareUpgradeInfo;
   protected VirtualMachineForkConfigInfo forkConfigInfo;
   protected Long vFlashCacheReservation;
   protected byte[] vmxConfigChecksum;
   protected Boolean messageBusTunnelEnabled;
   protected String vmStorageObjectId;
   protected String swapStorageObjectId;
   protected CryptoKeyId keyId;
   protected VirtualMachineGuestIntegrityInfo guestIntegrityInfo;
   protected String migrateEncryption;

   public String getChangeVersion() {
      return this.changeVersion;
   }

   public void setChangeVersion(String var1) {
      this.changeVersion = var1;
   }

   public XMLGregorianCalendar getModified() {
      return this.modified;
   }

   public void setModified(XMLGregorianCalendar var1) {
      this.modified = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getGuestFullName() {
      return this.guestFullName;
   }

   public void setGuestFullName(String var1) {
      this.guestFullName = var1;
   }

   public String getVersion() {
      return this.version;
   }

   public void setVersion(String var1) {
      this.version = var1;
   }

   public String getUuid() {
      return this.uuid;
   }

   public void setUuid(String var1) {
      this.uuid = var1;
   }

   public XMLGregorianCalendar getCreateDate() {
      return this.createDate;
   }

   public void setCreateDate(XMLGregorianCalendar var1) {
      this.createDate = var1;
   }

   public String getInstanceUuid() {
      return this.instanceUuid;
   }

   public void setInstanceUuid(String var1) {
      this.instanceUuid = var1;
   }

   public List<Long> getNpivNodeWorldWideName() {
      if (this.npivNodeWorldWideName == null) {
         this.npivNodeWorldWideName = new ArrayList();
      }

      return this.npivNodeWorldWideName;
   }

   public List<Long> getNpivPortWorldWideName() {
      if (this.npivPortWorldWideName == null) {
         this.npivPortWorldWideName = new ArrayList();
      }

      return this.npivPortWorldWideName;
   }

   public String getNpivWorldWideNameType() {
      return this.npivWorldWideNameType;
   }

   public void setNpivWorldWideNameType(String var1) {
      this.npivWorldWideNameType = var1;
   }

   public Short getNpivDesiredNodeWwns() {
      return this.npivDesiredNodeWwns;
   }

   public void setNpivDesiredNodeWwns(Short var1) {
      this.npivDesiredNodeWwns = var1;
   }

   public Short getNpivDesiredPortWwns() {
      return this.npivDesiredPortWwns;
   }

   public void setNpivDesiredPortWwns(Short var1) {
      this.npivDesiredPortWwns = var1;
   }

   public Boolean isNpivTemporaryDisabled() {
      return this.npivTemporaryDisabled;
   }

   public void setNpivTemporaryDisabled(Boolean var1) {
      this.npivTemporaryDisabled = var1;
   }

   public Boolean isNpivOnNonRdmDisks() {
      return this.npivOnNonRdmDisks;
   }

   public void setNpivOnNonRdmDisks(Boolean var1) {
      this.npivOnNonRdmDisks = var1;
   }

   public String getLocationId() {
      return this.locationId;
   }

   public void setLocationId(String var1) {
      this.locationId = var1;
   }

   public boolean isTemplate() {
      return this.template;
   }

   public void setTemplate(boolean var1) {
      this.template = var1;
   }

   public String getGuestId() {
      return this.guestId;
   }

   public void setGuestId(String var1) {
      this.guestId = var1;
   }

   public String getAlternateGuestName() {
      return this.alternateGuestName;
   }

   public void setAlternateGuestName(String var1) {
      this.alternateGuestName = var1;
   }

   public String getAnnotation() {
      return this.annotation;
   }

   public void setAnnotation(String var1) {
      this.annotation = var1;
   }

   public VirtualMachineFileInfo getFiles() {
      return this.files;
   }

   public void setFiles(VirtualMachineFileInfo var1) {
      this.files = var1;
   }

   public ToolsConfigInfo getTools() {
      return this.tools;
   }

   public void setTools(ToolsConfigInfo var1) {
      this.tools = var1;
   }

   public VirtualMachineFlagInfo getFlags() {
      return this.flags;
   }

   public void setFlags(VirtualMachineFlagInfo var1) {
      this.flags = var1;
   }

   public VirtualMachineConsolePreferences getConsolePreferences() {
      return this.consolePreferences;
   }

   public void setConsolePreferences(VirtualMachineConsolePreferences var1) {
      this.consolePreferences = var1;
   }

   public VirtualMachineDefaultPowerOpInfo getDefaultPowerOps() {
      return this.defaultPowerOps;
   }

   public void setDefaultPowerOps(VirtualMachineDefaultPowerOpInfo var1) {
      this.defaultPowerOps = var1;
   }

   public VirtualHardware getHardware() {
      return this.hardware;
   }

   public void setHardware(VirtualHardware var1) {
      this.hardware = var1;
   }

   public ResourceAllocationInfo getCpuAllocation() {
      return this.cpuAllocation;
   }

   public void setCpuAllocation(ResourceAllocationInfo var1) {
      this.cpuAllocation = var1;
   }

   public ResourceAllocationInfo getMemoryAllocation() {
      return this.memoryAllocation;
   }

   public void setMemoryAllocation(ResourceAllocationInfo var1) {
      this.memoryAllocation = var1;
   }

   public LatencySensitivity getLatencySensitivity() {
      return this.latencySensitivity;
   }

   public void setLatencySensitivity(LatencySensitivity var1) {
      this.latencySensitivity = var1;
   }

   public Boolean isMemoryHotAddEnabled() {
      return this.memoryHotAddEnabled;
   }

   public void setMemoryHotAddEnabled(Boolean var1) {
      this.memoryHotAddEnabled = var1;
   }

   public Boolean isCpuHotAddEnabled() {
      return this.cpuHotAddEnabled;
   }

   public void setCpuHotAddEnabled(Boolean var1) {
      this.cpuHotAddEnabled = var1;
   }

   public Boolean isCpuHotRemoveEnabled() {
      return this.cpuHotRemoveEnabled;
   }

   public void setCpuHotRemoveEnabled(Boolean var1) {
      this.cpuHotRemoveEnabled = var1;
   }

   public Long getHotPlugMemoryLimit() {
      return this.hotPlugMemoryLimit;
   }

   public void setHotPlugMemoryLimit(Long var1) {
      this.hotPlugMemoryLimit = var1;
   }

   public Long getHotPlugMemoryIncrementSize() {
      return this.hotPlugMemoryIncrementSize;
   }

   public void setHotPlugMemoryIncrementSize(Long var1) {
      this.hotPlugMemoryIncrementSize = var1;
   }

   public VirtualMachineAffinityInfo getCpuAffinity() {
      return this.cpuAffinity;
   }

   public void setCpuAffinity(VirtualMachineAffinityInfo var1) {
      this.cpuAffinity = var1;
   }

   public VirtualMachineAffinityInfo getMemoryAffinity() {
      return this.memoryAffinity;
   }

   public void setMemoryAffinity(VirtualMachineAffinityInfo var1) {
      this.memoryAffinity = var1;
   }

   public VirtualMachineNetworkShaperInfo getNetworkShaper() {
      return this.networkShaper;
   }

   public void setNetworkShaper(VirtualMachineNetworkShaperInfo var1) {
      this.networkShaper = var1;
   }

   public List<OptionValue> getExtraConfig() {
      if (this.extraConfig == null) {
         this.extraConfig = new ArrayList();
      }

      return this.extraConfig;
   }

   public List<HostCpuIdInfo> getCpuFeatureMask() {
      if (this.cpuFeatureMask == null) {
         this.cpuFeatureMask = new ArrayList();
      }

      return this.cpuFeatureMask;
   }

   public List<VirtualMachineConfigInfoDatastoreUrlPair> getDatastoreUrl() {
      if (this.datastoreUrl == null) {
         this.datastoreUrl = new ArrayList();
      }

      return this.datastoreUrl;
   }

   public String getSwapPlacement() {
      return this.swapPlacement;
   }

   public void setSwapPlacement(String var1) {
      this.swapPlacement = var1;
   }

   public VirtualMachineBootOptions getBootOptions() {
      return this.bootOptions;
   }

   public void setBootOptions(VirtualMachineBootOptions var1) {
      this.bootOptions = var1;
   }

   public FaultToleranceConfigInfo getFtInfo() {
      return this.ftInfo;
   }

   public void setFtInfo(FaultToleranceConfigInfo var1) {
      this.ftInfo = var1;
   }

   public ReplicationConfigSpec getRepConfig() {
      return this.repConfig;
   }

   public void setRepConfig(ReplicationConfigSpec var1) {
      this.repConfig = var1;
   }

   public VmConfigInfo getVAppConfig() {
      return this.vAppConfig;
   }

   public void setVAppConfig(VmConfigInfo var1) {
      this.vAppConfig = var1;
   }

   public Boolean isVAssertsEnabled() {
      return this.vAssertsEnabled;
   }

   public void setVAssertsEnabled(Boolean var1) {
      this.vAssertsEnabled = var1;
   }

   public Boolean isChangeTrackingEnabled() {
      return this.changeTrackingEnabled;
   }

   public void setChangeTrackingEnabled(Boolean var1) {
      this.changeTrackingEnabled = var1;
   }

   public String getFirmware() {
      return this.firmware;
   }

   public void setFirmware(String var1) {
      this.firmware = var1;
   }

   public Integer getMaxMksConnections() {
      return this.maxMksConnections;
   }

   public void setMaxMksConnections(Integer var1) {
      this.maxMksConnections = var1;
   }

   public Boolean isGuestAutoLockEnabled() {
      return this.guestAutoLockEnabled;
   }

   public void setGuestAutoLockEnabled(Boolean var1) {
      this.guestAutoLockEnabled = var1;
   }

   public ManagedByInfo getManagedBy() {
      return this.managedBy;
   }

   public void setManagedBy(ManagedByInfo var1) {
      this.managedBy = var1;
   }

   public Boolean isMemoryReservationLockedToMax() {
      return this.memoryReservationLockedToMax;
   }

   public void setMemoryReservationLockedToMax(Boolean var1) {
      this.memoryReservationLockedToMax = var1;
   }

   public VirtualMachineConfigInfoOverheadInfo getInitialOverhead() {
      return this.initialOverhead;
   }

   public void setInitialOverhead(VirtualMachineConfigInfoOverheadInfo var1) {
      this.initialOverhead = var1;
   }

   public Boolean isNestedHVEnabled() {
      return this.nestedHVEnabled;
   }

   public void setNestedHVEnabled(Boolean var1) {
      this.nestedHVEnabled = var1;
   }

   public Boolean isVPMCEnabled() {
      return this.vpmcEnabled;
   }

   public void setVPMCEnabled(Boolean var1) {
      this.vpmcEnabled = var1;
   }

   public ScheduledHardwareUpgradeInfo getScheduledHardwareUpgradeInfo() {
      return this.scheduledHardwareUpgradeInfo;
   }

   public void setScheduledHardwareUpgradeInfo(ScheduledHardwareUpgradeInfo var1) {
      this.scheduledHardwareUpgradeInfo = var1;
   }

   public VirtualMachineForkConfigInfo getForkConfigInfo() {
      return this.forkConfigInfo;
   }

   public void setForkConfigInfo(VirtualMachineForkConfigInfo var1) {
      this.forkConfigInfo = var1;
   }

   public Long getVFlashCacheReservation() {
      return this.vFlashCacheReservation;
   }

   public void setVFlashCacheReservation(Long var1) {
      this.vFlashCacheReservation = var1;
   }

   public byte[] getVmxConfigChecksum() {
      return this.vmxConfigChecksum;
   }

   public void setVmxConfigChecksum(byte[] var1) {
      this.vmxConfigChecksum = var1;
   }

   public Boolean isMessageBusTunnelEnabled() {
      return this.messageBusTunnelEnabled;
   }

   public void setMessageBusTunnelEnabled(Boolean var1) {
      this.messageBusTunnelEnabled = var1;
   }

   public String getVmStorageObjectId() {
      return this.vmStorageObjectId;
   }

   public void setVmStorageObjectId(String var1) {
      this.vmStorageObjectId = var1;
   }

   public String getSwapStorageObjectId() {
      return this.swapStorageObjectId;
   }

   public void setSwapStorageObjectId(String var1) {
      this.swapStorageObjectId = var1;
   }

   public CryptoKeyId getKeyId() {
      return this.keyId;
   }

   public void setKeyId(CryptoKeyId var1) {
      this.keyId = var1;
   }

   public VirtualMachineGuestIntegrityInfo getGuestIntegrityInfo() {
      return this.guestIntegrityInfo;
   }

   public void setGuestIntegrityInfo(VirtualMachineGuestIntegrityInfo var1) {
      this.guestIntegrityInfo = var1;
   }

   public String getMigrateEncryption() {
      return this.migrateEncryption;
   }

   public void setMigrateEncryption(String var1) {
      this.migrateEncryption = var1;
   }
}
