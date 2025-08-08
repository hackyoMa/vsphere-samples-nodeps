package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostConfigManager",
   propOrder = {"cpuScheduler", "datastoreSystem", "memoryManager", "storageSystem", "networkSystem", "vmotionSystem", "virtualNicManager", "serviceSystem", "firewallSystem", "advancedOption", "diagnosticSystem", "autoStartManager", "snmpSystem", "dateTimeSystem", "patchManager", "imageConfigManager", "bootDeviceSystem", "firmwareSystem", "healthStatusSystem", "pciPassthruSystem", "licenseManager", "kernelModuleSystem", "authenticationManager", "powerSystem", "cacheConfigurationManager", "esxAgentHostManager", "iscsiManager", "vFlashManager", "vsanSystem", "messageBusProxy", "userDirectory", "accountManager", "hostAccessManager", "graphicsManager", "vsanInternalSystem", "certificateManager", "cryptoManager", "nvdimmSystem"}
)
public class HostConfigManager extends DynamicData {
   protected ManagedObjectReference cpuScheduler;
   protected ManagedObjectReference datastoreSystem;
   protected ManagedObjectReference memoryManager;
   protected ManagedObjectReference storageSystem;
   protected ManagedObjectReference networkSystem;
   protected ManagedObjectReference vmotionSystem;
   protected ManagedObjectReference virtualNicManager;
   protected ManagedObjectReference serviceSystem;
   protected ManagedObjectReference firewallSystem;
   protected ManagedObjectReference advancedOption;
   protected ManagedObjectReference diagnosticSystem;
   protected ManagedObjectReference autoStartManager;
   protected ManagedObjectReference snmpSystem;
   protected ManagedObjectReference dateTimeSystem;
   protected ManagedObjectReference patchManager;
   protected ManagedObjectReference imageConfigManager;
   protected ManagedObjectReference bootDeviceSystem;
   protected ManagedObjectReference firmwareSystem;
   protected ManagedObjectReference healthStatusSystem;
   protected ManagedObjectReference pciPassthruSystem;
   protected ManagedObjectReference licenseManager;
   protected ManagedObjectReference kernelModuleSystem;
   protected ManagedObjectReference authenticationManager;
   protected ManagedObjectReference powerSystem;
   protected ManagedObjectReference cacheConfigurationManager;
   protected ManagedObjectReference esxAgentHostManager;
   protected ManagedObjectReference iscsiManager;
   protected ManagedObjectReference vFlashManager;
   protected ManagedObjectReference vsanSystem;
   protected ManagedObjectReference messageBusProxy;
   protected ManagedObjectReference userDirectory;
   protected ManagedObjectReference accountManager;
   protected ManagedObjectReference hostAccessManager;
   protected ManagedObjectReference graphicsManager;
   protected ManagedObjectReference vsanInternalSystem;
   protected ManagedObjectReference certificateManager;
   protected ManagedObjectReference cryptoManager;
   protected ManagedObjectReference nvdimmSystem;

   public ManagedObjectReference getCpuScheduler() {
      return this.cpuScheduler;
   }

   public void setCpuScheduler(ManagedObjectReference var1) {
      this.cpuScheduler = var1;
   }

   public ManagedObjectReference getDatastoreSystem() {
      return this.datastoreSystem;
   }

   public void setDatastoreSystem(ManagedObjectReference var1) {
      this.datastoreSystem = var1;
   }

   public ManagedObjectReference getMemoryManager() {
      return this.memoryManager;
   }

   public void setMemoryManager(ManagedObjectReference var1) {
      this.memoryManager = var1;
   }

   public ManagedObjectReference getStorageSystem() {
      return this.storageSystem;
   }

   public void setStorageSystem(ManagedObjectReference var1) {
      this.storageSystem = var1;
   }

   public ManagedObjectReference getNetworkSystem() {
      return this.networkSystem;
   }

   public void setNetworkSystem(ManagedObjectReference var1) {
      this.networkSystem = var1;
   }

   public ManagedObjectReference getVmotionSystem() {
      return this.vmotionSystem;
   }

   public void setVmotionSystem(ManagedObjectReference var1) {
      this.vmotionSystem = var1;
   }

   public ManagedObjectReference getVirtualNicManager() {
      return this.virtualNicManager;
   }

   public void setVirtualNicManager(ManagedObjectReference var1) {
      this.virtualNicManager = var1;
   }

   public ManagedObjectReference getServiceSystem() {
      return this.serviceSystem;
   }

   public void setServiceSystem(ManagedObjectReference var1) {
      this.serviceSystem = var1;
   }

   public ManagedObjectReference getFirewallSystem() {
      return this.firewallSystem;
   }

   public void setFirewallSystem(ManagedObjectReference var1) {
      this.firewallSystem = var1;
   }

   public ManagedObjectReference getAdvancedOption() {
      return this.advancedOption;
   }

   public void setAdvancedOption(ManagedObjectReference var1) {
      this.advancedOption = var1;
   }

   public ManagedObjectReference getDiagnosticSystem() {
      return this.diagnosticSystem;
   }

   public void setDiagnosticSystem(ManagedObjectReference var1) {
      this.diagnosticSystem = var1;
   }

   public ManagedObjectReference getAutoStartManager() {
      return this.autoStartManager;
   }

   public void setAutoStartManager(ManagedObjectReference var1) {
      this.autoStartManager = var1;
   }

   public ManagedObjectReference getSnmpSystem() {
      return this.snmpSystem;
   }

   public void setSnmpSystem(ManagedObjectReference var1) {
      this.snmpSystem = var1;
   }

   public ManagedObjectReference getDateTimeSystem() {
      return this.dateTimeSystem;
   }

   public void setDateTimeSystem(ManagedObjectReference var1) {
      this.dateTimeSystem = var1;
   }

   public ManagedObjectReference getPatchManager() {
      return this.patchManager;
   }

   public void setPatchManager(ManagedObjectReference var1) {
      this.patchManager = var1;
   }

   public ManagedObjectReference getImageConfigManager() {
      return this.imageConfigManager;
   }

   public void setImageConfigManager(ManagedObjectReference var1) {
      this.imageConfigManager = var1;
   }

   public ManagedObjectReference getBootDeviceSystem() {
      return this.bootDeviceSystem;
   }

   public void setBootDeviceSystem(ManagedObjectReference var1) {
      this.bootDeviceSystem = var1;
   }

   public ManagedObjectReference getFirmwareSystem() {
      return this.firmwareSystem;
   }

   public void setFirmwareSystem(ManagedObjectReference var1) {
      this.firmwareSystem = var1;
   }

   public ManagedObjectReference getHealthStatusSystem() {
      return this.healthStatusSystem;
   }

   public void setHealthStatusSystem(ManagedObjectReference var1) {
      this.healthStatusSystem = var1;
   }

   public ManagedObjectReference getPciPassthruSystem() {
      return this.pciPassthruSystem;
   }

   public void setPciPassthruSystem(ManagedObjectReference var1) {
      this.pciPassthruSystem = var1;
   }

   public ManagedObjectReference getLicenseManager() {
      return this.licenseManager;
   }

   public void setLicenseManager(ManagedObjectReference var1) {
      this.licenseManager = var1;
   }

   public ManagedObjectReference getKernelModuleSystem() {
      return this.kernelModuleSystem;
   }

   public void setKernelModuleSystem(ManagedObjectReference var1) {
      this.kernelModuleSystem = var1;
   }

   public ManagedObjectReference getAuthenticationManager() {
      return this.authenticationManager;
   }

   public void setAuthenticationManager(ManagedObjectReference var1) {
      this.authenticationManager = var1;
   }

   public ManagedObjectReference getPowerSystem() {
      return this.powerSystem;
   }

   public void setPowerSystem(ManagedObjectReference var1) {
      this.powerSystem = var1;
   }

   public ManagedObjectReference getCacheConfigurationManager() {
      return this.cacheConfigurationManager;
   }

   public void setCacheConfigurationManager(ManagedObjectReference var1) {
      this.cacheConfigurationManager = var1;
   }

   public ManagedObjectReference getEsxAgentHostManager() {
      return this.esxAgentHostManager;
   }

   public void setEsxAgentHostManager(ManagedObjectReference var1) {
      this.esxAgentHostManager = var1;
   }

   public ManagedObjectReference getIscsiManager() {
      return this.iscsiManager;
   }

   public void setIscsiManager(ManagedObjectReference var1) {
      this.iscsiManager = var1;
   }

   public ManagedObjectReference getVFlashManager() {
      return this.vFlashManager;
   }

   public void setVFlashManager(ManagedObjectReference var1) {
      this.vFlashManager = var1;
   }

   public ManagedObjectReference getVsanSystem() {
      return this.vsanSystem;
   }

   public void setVsanSystem(ManagedObjectReference var1) {
      this.vsanSystem = var1;
   }

   public ManagedObjectReference getMessageBusProxy() {
      return this.messageBusProxy;
   }

   public void setMessageBusProxy(ManagedObjectReference var1) {
      this.messageBusProxy = var1;
   }

   public ManagedObjectReference getUserDirectory() {
      return this.userDirectory;
   }

   public void setUserDirectory(ManagedObjectReference var1) {
      this.userDirectory = var1;
   }

   public ManagedObjectReference getAccountManager() {
      return this.accountManager;
   }

   public void setAccountManager(ManagedObjectReference var1) {
      this.accountManager = var1;
   }

   public ManagedObjectReference getHostAccessManager() {
      return this.hostAccessManager;
   }

   public void setHostAccessManager(ManagedObjectReference var1) {
      this.hostAccessManager = var1;
   }

   public ManagedObjectReference getGraphicsManager() {
      return this.graphicsManager;
   }

   public void setGraphicsManager(ManagedObjectReference var1) {
      this.graphicsManager = var1;
   }

   public ManagedObjectReference getVsanInternalSystem() {
      return this.vsanInternalSystem;
   }

   public void setVsanInternalSystem(ManagedObjectReference var1) {
      this.vsanInternalSystem = var1;
   }

   public ManagedObjectReference getCertificateManager() {
      return this.certificateManager;
   }

   public void setCertificateManager(ManagedObjectReference var1) {
      this.certificateManager = var1;
   }

   public ManagedObjectReference getCryptoManager() {
      return this.cryptoManager;
   }

   public void setCryptoManager(ManagedObjectReference var1) {
      this.cryptoManager = var1;
   }

   public ManagedObjectReference getNvdimmSystem() {
      return this.nvdimmSystem;
   }

   public void setNvdimmSystem(ManagedObjectReference var1) {
      this.nvdimmSystem = var1;
   }
}
