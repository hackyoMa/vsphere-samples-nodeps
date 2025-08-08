package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostConfigInfo",
   propOrder = {"host", "product", "deploymentInfo", "hyperThread", "consoleReservation", "virtualMachineReservation", "storageDevice", "multipathState", "fileSystemVolume", "systemFile", "network", "vmotion", "virtualNicManagerInfo", "capabilities", "datastoreCapabilities", "offloadCapabilities", "service", "firewall", "autoStart", "activeDiagnosticPartition", "option", "optionDef", "datastorePrincipal", "localSwapDatastore", "systemSwapConfiguration", "systemResources", "dateTimeInfo", "flags", "adminDisabled", "lockdownMode", "ipmi", "sslThumbprintInfo", "sslThumbprintData", "certificate", "pciPassthruInfo", "authenticationManagerInfo", "featureVersion", "powerSystemCapability", "powerSystemInfo", "cacheConfigurationInfo", "wakeOnLanCapable", "featureCapability", "maskedFeatureCapability", "vFlashConfigInfo", "vsanHostConfig", "domainList", "scriptCheckSum", "hostConfigCheckSum", "graphicsInfo", "sharedPassthruGpuTypes", "graphicsConfig", "sharedGpuCapabilities", "ioFilterInfo", "sriovDevicePool"}
)
public class HostConfigInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference host;
   @XmlElement(
      required = true
   )
   protected AboutInfo product;
   protected HostDeploymentInfo deploymentInfo;
   protected HostHyperThreadScheduleInfo hyperThread;
   protected ServiceConsoleReservationInfo consoleReservation;
   protected VirtualMachineMemoryReservationInfo virtualMachineReservation;
   protected HostStorageDeviceInfo storageDevice;
   protected HostMultipathStateInfo multipathState;
   protected HostFileSystemVolumeInfo fileSystemVolume;
   protected List<String> systemFile;
   protected HostNetworkInfo network;
   protected HostVMotionInfo vmotion;
   protected HostVirtualNicManagerInfo virtualNicManagerInfo;
   protected HostNetCapabilities capabilities;
   protected HostDatastoreSystemCapabilities datastoreCapabilities;
   protected HostNetOffloadCapabilities offloadCapabilities;
   protected HostServiceInfo service;
   protected HostFirewallInfo firewall;
   protected HostAutoStartManagerConfig autoStart;
   protected HostDiagnosticPartition activeDiagnosticPartition;
   protected List<OptionValue> option;
   protected List<OptionDef> optionDef;
   protected String datastorePrincipal;
   protected ManagedObjectReference localSwapDatastore;
   protected HostSystemSwapConfiguration systemSwapConfiguration;
   protected HostSystemResourceInfo systemResources;
   protected HostDateTimeInfo dateTimeInfo;
   protected HostFlagInfo flags;
   protected Boolean adminDisabled;
   protected HostLockdownMode lockdownMode;
   protected HostIpmiInfo ipmi;
   protected HostSslThumbprintInfo sslThumbprintInfo;
   protected List<HostSslThumbprintInfo> sslThumbprintData;
   @XmlElement(
      type = Byte.class
   )
   protected List<Byte> certificate;
   protected List<HostPciPassthruInfo> pciPassthruInfo;
   protected HostAuthenticationManagerInfo authenticationManagerInfo;
   protected List<HostFeatureVersionInfo> featureVersion;
   protected PowerSystemCapability powerSystemCapability;
   protected PowerSystemInfo powerSystemInfo;
   protected List<HostCacheConfigurationInfo> cacheConfigurationInfo;
   protected Boolean wakeOnLanCapable;
   protected List<HostFeatureCapability> featureCapability;
   protected List<HostFeatureCapability> maskedFeatureCapability;
   protected HostVFlashManagerVFlashConfigInfo vFlashConfigInfo;
   protected VsanHostConfigInfo vsanHostConfig;
   protected List<String> domainList;
   protected byte[] scriptCheckSum;
   protected byte[] hostConfigCheckSum;
   protected List<HostGraphicsInfo> graphicsInfo;
   protected List<String> sharedPassthruGpuTypes;
   protected HostGraphicsConfig graphicsConfig;
   protected List<HostSharedGpuCapabilities> sharedGpuCapabilities;
   protected List<HostIoFilterInfo> ioFilterInfo;
   protected List<HostSriovDevicePoolInfo> sriovDevicePool;

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public AboutInfo getProduct() {
      return this.product;
   }

   public void setProduct(AboutInfo var1) {
      this.product = var1;
   }

   public HostDeploymentInfo getDeploymentInfo() {
      return this.deploymentInfo;
   }

   public void setDeploymentInfo(HostDeploymentInfo var1) {
      this.deploymentInfo = var1;
   }

   public HostHyperThreadScheduleInfo getHyperThread() {
      return this.hyperThread;
   }

   public void setHyperThread(HostHyperThreadScheduleInfo var1) {
      this.hyperThread = var1;
   }

   public ServiceConsoleReservationInfo getConsoleReservation() {
      return this.consoleReservation;
   }

   public void setConsoleReservation(ServiceConsoleReservationInfo var1) {
      this.consoleReservation = var1;
   }

   public VirtualMachineMemoryReservationInfo getVirtualMachineReservation() {
      return this.virtualMachineReservation;
   }

   public void setVirtualMachineReservation(VirtualMachineMemoryReservationInfo var1) {
      this.virtualMachineReservation = var1;
   }

   public HostStorageDeviceInfo getStorageDevice() {
      return this.storageDevice;
   }

   public void setStorageDevice(HostStorageDeviceInfo var1) {
      this.storageDevice = var1;
   }

   public HostMultipathStateInfo getMultipathState() {
      return this.multipathState;
   }

   public void setMultipathState(HostMultipathStateInfo var1) {
      this.multipathState = var1;
   }

   public HostFileSystemVolumeInfo getFileSystemVolume() {
      return this.fileSystemVolume;
   }

   public void setFileSystemVolume(HostFileSystemVolumeInfo var1) {
      this.fileSystemVolume = var1;
   }

   public List<String> getSystemFile() {
      if (this.systemFile == null) {
         this.systemFile = new ArrayList();
      }

      return this.systemFile;
   }

   public HostNetworkInfo getNetwork() {
      return this.network;
   }

   public void setNetwork(HostNetworkInfo var1) {
      this.network = var1;
   }

   public HostVMotionInfo getVmotion() {
      return this.vmotion;
   }

   public void setVmotion(HostVMotionInfo var1) {
      this.vmotion = var1;
   }

   public HostVirtualNicManagerInfo getVirtualNicManagerInfo() {
      return this.virtualNicManagerInfo;
   }

   public void setVirtualNicManagerInfo(HostVirtualNicManagerInfo var1) {
      this.virtualNicManagerInfo = var1;
   }

   public HostNetCapabilities getCapabilities() {
      return this.capabilities;
   }

   public void setCapabilities(HostNetCapabilities var1) {
      this.capabilities = var1;
   }

   public HostDatastoreSystemCapabilities getDatastoreCapabilities() {
      return this.datastoreCapabilities;
   }

   public void setDatastoreCapabilities(HostDatastoreSystemCapabilities var1) {
      this.datastoreCapabilities = var1;
   }

   public HostNetOffloadCapabilities getOffloadCapabilities() {
      return this.offloadCapabilities;
   }

   public void setOffloadCapabilities(HostNetOffloadCapabilities var1) {
      this.offloadCapabilities = var1;
   }

   public HostServiceInfo getService() {
      return this.service;
   }

   public void setService(HostServiceInfo var1) {
      this.service = var1;
   }

   public HostFirewallInfo getFirewall() {
      return this.firewall;
   }

   public void setFirewall(HostFirewallInfo var1) {
      this.firewall = var1;
   }

   public HostAutoStartManagerConfig getAutoStart() {
      return this.autoStart;
   }

   public void setAutoStart(HostAutoStartManagerConfig var1) {
      this.autoStart = var1;
   }

   public HostDiagnosticPartition getActiveDiagnosticPartition() {
      return this.activeDiagnosticPartition;
   }

   public void setActiveDiagnosticPartition(HostDiagnosticPartition var1) {
      this.activeDiagnosticPartition = var1;
   }

   public List<OptionValue> getOption() {
      if (this.option == null) {
         this.option = new ArrayList();
      }

      return this.option;
   }

   public List<OptionDef> getOptionDef() {
      if (this.optionDef == null) {
         this.optionDef = new ArrayList();
      }

      return this.optionDef;
   }

   public String getDatastorePrincipal() {
      return this.datastorePrincipal;
   }

   public void setDatastorePrincipal(String var1) {
      this.datastorePrincipal = var1;
   }

   public ManagedObjectReference getLocalSwapDatastore() {
      return this.localSwapDatastore;
   }

   public void setLocalSwapDatastore(ManagedObjectReference var1) {
      this.localSwapDatastore = var1;
   }

   public HostSystemSwapConfiguration getSystemSwapConfiguration() {
      return this.systemSwapConfiguration;
   }

   public void setSystemSwapConfiguration(HostSystemSwapConfiguration var1) {
      this.systemSwapConfiguration = var1;
   }

   public HostSystemResourceInfo getSystemResources() {
      return this.systemResources;
   }

   public void setSystemResources(HostSystemResourceInfo var1) {
      this.systemResources = var1;
   }

   public HostDateTimeInfo getDateTimeInfo() {
      return this.dateTimeInfo;
   }

   public void setDateTimeInfo(HostDateTimeInfo var1) {
      this.dateTimeInfo = var1;
   }

   public HostFlagInfo getFlags() {
      return this.flags;
   }

   public void setFlags(HostFlagInfo var1) {
      this.flags = var1;
   }

   public Boolean isAdminDisabled() {
      return this.adminDisabled;
   }

   public void setAdminDisabled(Boolean var1) {
      this.adminDisabled = var1;
   }

   public HostLockdownMode getLockdownMode() {
      return this.lockdownMode;
   }

   public void setLockdownMode(HostLockdownMode var1) {
      this.lockdownMode = var1;
   }

   public HostIpmiInfo getIpmi() {
      return this.ipmi;
   }

   public void setIpmi(HostIpmiInfo var1) {
      this.ipmi = var1;
   }

   public HostSslThumbprintInfo getSslThumbprintInfo() {
      return this.sslThumbprintInfo;
   }

   public void setSslThumbprintInfo(HostSslThumbprintInfo var1) {
      this.sslThumbprintInfo = var1;
   }

   public List<HostSslThumbprintInfo> getSslThumbprintData() {
      if (this.sslThumbprintData == null) {
         this.sslThumbprintData = new ArrayList();
      }

      return this.sslThumbprintData;
   }

   public List<Byte> getCertificate() {
      if (this.certificate == null) {
         this.certificate = new ArrayList();
      }

      return this.certificate;
   }

   public List<HostPciPassthruInfo> getPciPassthruInfo() {
      if (this.pciPassthruInfo == null) {
         this.pciPassthruInfo = new ArrayList();
      }

      return this.pciPassthruInfo;
   }

   public HostAuthenticationManagerInfo getAuthenticationManagerInfo() {
      return this.authenticationManagerInfo;
   }

   public void setAuthenticationManagerInfo(HostAuthenticationManagerInfo var1) {
      this.authenticationManagerInfo = var1;
   }

   public List<HostFeatureVersionInfo> getFeatureVersion() {
      if (this.featureVersion == null) {
         this.featureVersion = new ArrayList();
      }

      return this.featureVersion;
   }

   public PowerSystemCapability getPowerSystemCapability() {
      return this.powerSystemCapability;
   }

   public void setPowerSystemCapability(PowerSystemCapability var1) {
      this.powerSystemCapability = var1;
   }

   public PowerSystemInfo getPowerSystemInfo() {
      return this.powerSystemInfo;
   }

   public void setPowerSystemInfo(PowerSystemInfo var1) {
      this.powerSystemInfo = var1;
   }

   public List<HostCacheConfigurationInfo> getCacheConfigurationInfo() {
      if (this.cacheConfigurationInfo == null) {
         this.cacheConfigurationInfo = new ArrayList();
      }

      return this.cacheConfigurationInfo;
   }

   public Boolean isWakeOnLanCapable() {
      return this.wakeOnLanCapable;
   }

   public void setWakeOnLanCapable(Boolean var1) {
      this.wakeOnLanCapable = var1;
   }

   public List<HostFeatureCapability> getFeatureCapability() {
      if (this.featureCapability == null) {
         this.featureCapability = new ArrayList();
      }

      return this.featureCapability;
   }

   public List<HostFeatureCapability> getMaskedFeatureCapability() {
      if (this.maskedFeatureCapability == null) {
         this.maskedFeatureCapability = new ArrayList();
      }

      return this.maskedFeatureCapability;
   }

   public HostVFlashManagerVFlashConfigInfo getVFlashConfigInfo() {
      return this.vFlashConfigInfo;
   }

   public void setVFlashConfigInfo(HostVFlashManagerVFlashConfigInfo var1) {
      this.vFlashConfigInfo = var1;
   }

   public VsanHostConfigInfo getVsanHostConfig() {
      return this.vsanHostConfig;
   }

   public void setVsanHostConfig(VsanHostConfigInfo var1) {
      this.vsanHostConfig = var1;
   }

   public List<String> getDomainList() {
      if (this.domainList == null) {
         this.domainList = new ArrayList();
      }

      return this.domainList;
   }

   public byte[] getScriptCheckSum() {
      return this.scriptCheckSum;
   }

   public void setScriptCheckSum(byte[] var1) {
      this.scriptCheckSum = var1;
   }

   public byte[] getHostConfigCheckSum() {
      return this.hostConfigCheckSum;
   }

   public void setHostConfigCheckSum(byte[] var1) {
      this.hostConfigCheckSum = var1;
   }

   public List<HostGraphicsInfo> getGraphicsInfo() {
      if (this.graphicsInfo == null) {
         this.graphicsInfo = new ArrayList();
      }

      return this.graphicsInfo;
   }

   public List<String> getSharedPassthruGpuTypes() {
      if (this.sharedPassthruGpuTypes == null) {
         this.sharedPassthruGpuTypes = new ArrayList();
      }

      return this.sharedPassthruGpuTypes;
   }

   public HostGraphicsConfig getGraphicsConfig() {
      return this.graphicsConfig;
   }

   public void setGraphicsConfig(HostGraphicsConfig var1) {
      this.graphicsConfig = var1;
   }

   public List<HostSharedGpuCapabilities> getSharedGpuCapabilities() {
      if (this.sharedGpuCapabilities == null) {
         this.sharedGpuCapabilities = new ArrayList();
      }

      return this.sharedGpuCapabilities;
   }

   public List<HostIoFilterInfo> getIoFilterInfo() {
      if (this.ioFilterInfo == null) {
         this.ioFilterInfo = new ArrayList();
      }

      return this.ioFilterInfo;
   }

   public List<HostSriovDevicePoolInfo> getSriovDevicePool() {
      if (this.sriovDevicePool == null) {
         this.sriovDevicePool = new ArrayList();
      }

      return this.sriovDevicePool;
   }
}
