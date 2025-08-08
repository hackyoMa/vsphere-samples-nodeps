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
   name = "VirtualMachineRuntimeInfo",
   propOrder = {"device", "host", "connectionState", "powerState", "faultToleranceState", "dasVmProtection", "toolsInstallerMounted", "suspendTime", "bootTime", "suspendInterval", "question", "memoryOverhead", "maxCpuUsage", "maxMemoryUsage", "numMksConnections", "recordReplayState", "cleanPowerOff", "needSecondaryReason", "onlineStandby", "minRequiredEVCModeKey", "consolidationNeeded", "offlineFeatureRequirement", "featureRequirement", "featureMask", "vFlashCacheAllocation", "paused", "snapshotInBackground", "quiescedForkParent", "instantCloneFrozen", "cryptoState"}
)
public class VirtualMachineRuntimeInfo extends DynamicData {
   protected List<VirtualMachineDeviceRuntimeInfo> device;
   protected ManagedObjectReference host;
   @XmlElement(
      required = true
   )
   protected VirtualMachineConnectionState connectionState;
   @XmlElement(
      required = true
   )
   protected VirtualMachinePowerState powerState;
   protected VirtualMachineFaultToleranceState faultToleranceState;
   protected VirtualMachineRuntimeInfoDasProtectionState dasVmProtection;
   protected boolean toolsInstallerMounted;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar suspendTime;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar bootTime;
   protected Long suspendInterval;
   protected VirtualMachineQuestionInfo question;
   protected Long memoryOverhead;
   protected Integer maxCpuUsage;
   protected Integer maxMemoryUsage;
   protected int numMksConnections;
   protected VirtualMachineRecordReplayState recordReplayState;
   protected Boolean cleanPowerOff;
   protected String needSecondaryReason;
   protected Boolean onlineStandby;
   protected String minRequiredEVCModeKey;
   protected Boolean consolidationNeeded;
   protected List<VirtualMachineFeatureRequirement> offlineFeatureRequirement;
   protected List<VirtualMachineFeatureRequirement> featureRequirement;
   protected List<HostFeatureMask> featureMask;
   protected Long vFlashCacheAllocation;
   protected Boolean paused;
   protected Boolean snapshotInBackground;
   protected Boolean quiescedForkParent;
   protected Boolean instantCloneFrozen;
   protected String cryptoState;

   public List<VirtualMachineDeviceRuntimeInfo> getDevice() {
      if (this.device == null) {
         this.device = new ArrayList();
      }

      return this.device;
   }

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public VirtualMachineConnectionState getConnectionState() {
      return this.connectionState;
   }

   public void setConnectionState(VirtualMachineConnectionState var1) {
      this.connectionState = var1;
   }

   public VirtualMachinePowerState getPowerState() {
      return this.powerState;
   }

   public void setPowerState(VirtualMachinePowerState var1) {
      this.powerState = var1;
   }

   public VirtualMachineFaultToleranceState getFaultToleranceState() {
      return this.faultToleranceState;
   }

   public void setFaultToleranceState(VirtualMachineFaultToleranceState var1) {
      this.faultToleranceState = var1;
   }

   public VirtualMachineRuntimeInfoDasProtectionState getDasVmProtection() {
      return this.dasVmProtection;
   }

   public void setDasVmProtection(VirtualMachineRuntimeInfoDasProtectionState var1) {
      this.dasVmProtection = var1;
   }

   public boolean isToolsInstallerMounted() {
      return this.toolsInstallerMounted;
   }

   public void setToolsInstallerMounted(boolean var1) {
      this.toolsInstallerMounted = var1;
   }

   public XMLGregorianCalendar getSuspendTime() {
      return this.suspendTime;
   }

   public void setSuspendTime(XMLGregorianCalendar var1) {
      this.suspendTime = var1;
   }

   public XMLGregorianCalendar getBootTime() {
      return this.bootTime;
   }

   public void setBootTime(XMLGregorianCalendar var1) {
      this.bootTime = var1;
   }

   public Long getSuspendInterval() {
      return this.suspendInterval;
   }

   public void setSuspendInterval(Long var1) {
      this.suspendInterval = var1;
   }

   public VirtualMachineQuestionInfo getQuestion() {
      return this.question;
   }

   public void setQuestion(VirtualMachineQuestionInfo var1) {
      this.question = var1;
   }

   public Long getMemoryOverhead() {
      return this.memoryOverhead;
   }

   public void setMemoryOverhead(Long var1) {
      this.memoryOverhead = var1;
   }

   public Integer getMaxCpuUsage() {
      return this.maxCpuUsage;
   }

   public void setMaxCpuUsage(Integer var1) {
      this.maxCpuUsage = var1;
   }

   public Integer getMaxMemoryUsage() {
      return this.maxMemoryUsage;
   }

   public void setMaxMemoryUsage(Integer var1) {
      this.maxMemoryUsage = var1;
   }

   public int getNumMksConnections() {
      return this.numMksConnections;
   }

   public void setNumMksConnections(int var1) {
      this.numMksConnections = var1;
   }

   public VirtualMachineRecordReplayState getRecordReplayState() {
      return this.recordReplayState;
   }

   public void setRecordReplayState(VirtualMachineRecordReplayState var1) {
      this.recordReplayState = var1;
   }

   public Boolean isCleanPowerOff() {
      return this.cleanPowerOff;
   }

   public void setCleanPowerOff(Boolean var1) {
      this.cleanPowerOff = var1;
   }

   public String getNeedSecondaryReason() {
      return this.needSecondaryReason;
   }

   public void setNeedSecondaryReason(String var1) {
      this.needSecondaryReason = var1;
   }

   public Boolean isOnlineStandby() {
      return this.onlineStandby;
   }

   public void setOnlineStandby(Boolean var1) {
      this.onlineStandby = var1;
   }

   public String getMinRequiredEVCModeKey() {
      return this.minRequiredEVCModeKey;
   }

   public void setMinRequiredEVCModeKey(String var1) {
      this.minRequiredEVCModeKey = var1;
   }

   public Boolean isConsolidationNeeded() {
      return this.consolidationNeeded;
   }

   public void setConsolidationNeeded(Boolean var1) {
      this.consolidationNeeded = var1;
   }

   public List<VirtualMachineFeatureRequirement> getOfflineFeatureRequirement() {
      if (this.offlineFeatureRequirement == null) {
         this.offlineFeatureRequirement = new ArrayList();
      }

      return this.offlineFeatureRequirement;
   }

   public List<VirtualMachineFeatureRequirement> getFeatureRequirement() {
      if (this.featureRequirement == null) {
         this.featureRequirement = new ArrayList();
      }

      return this.featureRequirement;
   }

   public List<HostFeatureMask> getFeatureMask() {
      if (this.featureMask == null) {
         this.featureMask = new ArrayList();
      }

      return this.featureMask;
   }

   public Long getVFlashCacheAllocation() {
      return this.vFlashCacheAllocation;
   }

   public void setVFlashCacheAllocation(Long var1) {
      this.vFlashCacheAllocation = var1;
   }

   public Boolean isPaused() {
      return this.paused;
   }

   public void setPaused(Boolean var1) {
      this.paused = var1;
   }

   public Boolean isSnapshotInBackground() {
      return this.snapshotInBackground;
   }

   public void setSnapshotInBackground(Boolean var1) {
      this.snapshotInBackground = var1;
   }

   public Boolean isQuiescedForkParent() {
      return this.quiescedForkParent;
   }

   public void setQuiescedForkParent(Boolean var1) {
      this.quiescedForkParent = var1;
   }

   public Boolean isInstantCloneFrozen() {
      return this.instantCloneFrozen;
   }

   public void setInstantCloneFrozen(Boolean var1) {
      this.instantCloneFrozen = var1;
   }

   public String getCryptoState() {
      return this.cryptoState;
   }

   public void setCryptoState(String var1) {
      this.cryptoState = var1;
   }
}
