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
   name = "VirtualMachineConfigSpec",
   propOrder = {"changeVersion", "name", "version", "createDate", "uuid", "instanceUuid", "npivNodeWorldWideName", "npivPortWorldWideName", "npivWorldWideNameType", "npivDesiredNodeWwns", "npivDesiredPortWwns", "npivTemporaryDisabled", "npivOnNonRdmDisks", "npivWorldWideNameOp", "locationId", "guestId", "alternateGuestName", "annotation", "files", "tools", "flags", "consolePreferences", "powerOpInfo", "numCPUs", "numCoresPerSocket", "memoryMB", "memoryHotAddEnabled", "cpuHotAddEnabled", "cpuHotRemoveEnabled", "virtualICH7MPresent", "virtualSMCPresent", "deviceChange", "cpuAllocation", "memoryAllocation", "latencySensitivity", "cpuAffinity", "memoryAffinity", "networkShaper", "cpuFeatureMask", "extraConfig", "swapPlacement", "bootOptions", "vAppConfig", "ftInfo", "repConfig", "vAppConfigRemoved", "vAssertsEnabled", "changeTrackingEnabled", "firmware", "maxMksConnections", "guestAutoLockEnabled", "managedBy", "memoryReservationLockedToMax", "nestedHVEnabled", "vpmcEnabled", "scheduledHardwareUpgradeInfo", "vmProfile", "messageBusTunnelEnabled", "crypto", "migrateEncryption"}
)
public class VirtualMachineConfigSpec extends DynamicData {
   protected String changeVersion;
   protected String name;
   protected String version;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar createDate;
   protected String uuid;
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
   protected String npivWorldWideNameOp;
   protected String locationId;
   protected String guestId;
   protected String alternateGuestName;
   protected String annotation;
   protected VirtualMachineFileInfo files;
   protected ToolsConfigInfo tools;
   protected VirtualMachineFlagInfo flags;
   protected VirtualMachineConsolePreferences consolePreferences;
   protected VirtualMachineDefaultPowerOpInfo powerOpInfo;
   protected Integer numCPUs;
   protected Integer numCoresPerSocket;
   protected Long memoryMB;
   protected Boolean memoryHotAddEnabled;
   protected Boolean cpuHotAddEnabled;
   protected Boolean cpuHotRemoveEnabled;
   protected Boolean virtualICH7MPresent;
   protected Boolean virtualSMCPresent;
   protected List<VirtualDeviceConfigSpec> deviceChange;
   protected ResourceAllocationInfo cpuAllocation;
   protected ResourceAllocationInfo memoryAllocation;
   protected LatencySensitivity latencySensitivity;
   protected VirtualMachineAffinityInfo cpuAffinity;
   protected VirtualMachineAffinityInfo memoryAffinity;
   protected VirtualMachineNetworkShaperInfo networkShaper;
   protected List<VirtualMachineCpuIdInfoSpec> cpuFeatureMask;
   protected List<OptionValue> extraConfig;
   protected String swapPlacement;
   protected VirtualMachineBootOptions bootOptions;
   protected VmConfigSpec vAppConfig;
   protected FaultToleranceConfigInfo ftInfo;
   protected ReplicationConfigSpec repConfig;
   protected Boolean vAppConfigRemoved;
   protected Boolean vAssertsEnabled;
   protected Boolean changeTrackingEnabled;
   protected String firmware;
   protected Integer maxMksConnections;
   protected Boolean guestAutoLockEnabled;
   protected ManagedByInfo managedBy;
   protected Boolean memoryReservationLockedToMax;
   protected Boolean nestedHVEnabled;
   @XmlElement(
      name = "vPMCEnabled"
   )
   protected Boolean vpmcEnabled;
   protected ScheduledHardwareUpgradeInfo scheduledHardwareUpgradeInfo;
   protected List<VirtualMachineProfileSpec> vmProfile;
   protected Boolean messageBusTunnelEnabled;
   protected CryptoSpec crypto;
   protected String migrateEncryption;

   public String getChangeVersion() {
      return this.changeVersion;
   }

   public void setChangeVersion(String var1) {
      this.changeVersion = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getVersion() {
      return this.version;
   }

   public void setVersion(String var1) {
      this.version = var1;
   }

   public XMLGregorianCalendar getCreateDate() {
      return this.createDate;
   }

   public void setCreateDate(XMLGregorianCalendar var1) {
      this.createDate = var1;
   }

   public String getUuid() {
      return this.uuid;
   }

   public void setUuid(String var1) {
      this.uuid = var1;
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

   public String getNpivWorldWideNameOp() {
      return this.npivWorldWideNameOp;
   }

   public void setNpivWorldWideNameOp(String var1) {
      this.npivWorldWideNameOp = var1;
   }

   public String getLocationId() {
      return this.locationId;
   }

   public void setLocationId(String var1) {
      this.locationId = var1;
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

   public VirtualMachineDefaultPowerOpInfo getPowerOpInfo() {
      return this.powerOpInfo;
   }

   public void setPowerOpInfo(VirtualMachineDefaultPowerOpInfo var1) {
      this.powerOpInfo = var1;
   }

   public Integer getNumCPUs() {
      return this.numCPUs;
   }

   public void setNumCPUs(Integer var1) {
      this.numCPUs = var1;
   }

   public Integer getNumCoresPerSocket() {
      return this.numCoresPerSocket;
   }

   public void setNumCoresPerSocket(Integer var1) {
      this.numCoresPerSocket = var1;
   }

   public Long getMemoryMB() {
      return this.memoryMB;
   }

   public void setMemoryMB(Long var1) {
      this.memoryMB = var1;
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

   public Boolean isVirtualICH7MPresent() {
      return this.virtualICH7MPresent;
   }

   public void setVirtualICH7MPresent(Boolean var1) {
      this.virtualICH7MPresent = var1;
   }

   public Boolean isVirtualSMCPresent() {
      return this.virtualSMCPresent;
   }

   public void setVirtualSMCPresent(Boolean var1) {
      this.virtualSMCPresent = var1;
   }

   public List<VirtualDeviceConfigSpec> getDeviceChange() {
      if (this.deviceChange == null) {
         this.deviceChange = new ArrayList();
      }

      return this.deviceChange;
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

   public List<VirtualMachineCpuIdInfoSpec> getCpuFeatureMask() {
      if (this.cpuFeatureMask == null) {
         this.cpuFeatureMask = new ArrayList();
      }

      return this.cpuFeatureMask;
   }

   public List<OptionValue> getExtraConfig() {
      if (this.extraConfig == null) {
         this.extraConfig = new ArrayList();
      }

      return this.extraConfig;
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

   public VmConfigSpec getVAppConfig() {
      return this.vAppConfig;
   }

   public void setVAppConfig(VmConfigSpec var1) {
      this.vAppConfig = var1;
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

   public Boolean isVAppConfigRemoved() {
      return this.vAppConfigRemoved;
   }

   public void setVAppConfigRemoved(Boolean var1) {
      this.vAppConfigRemoved = var1;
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

   public List<VirtualMachineProfileSpec> getVmProfile() {
      if (this.vmProfile == null) {
         this.vmProfile = new ArrayList();
      }

      return this.vmProfile;
   }

   public Boolean isMessageBusTunnelEnabled() {
      return this.messageBusTunnelEnabled;
   }

   public void setMessageBusTunnelEnabled(Boolean var1) {
      this.messageBusTunnelEnabled = var1;
   }

   public CryptoSpec getCrypto() {
      return this.crypto;
   }

   public void setCrypto(CryptoSpec var1) {
      this.crypto = var1;
   }

   public String getMigrateEncryption() {
      return this.migrateEncryption;
   }

   public void setMigrateEncryption(String var1) {
      this.migrateEncryption = var1;
   }
}
