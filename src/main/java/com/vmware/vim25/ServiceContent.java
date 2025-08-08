package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ServiceContent",
   propOrder = {"rootFolder", "propertyCollector", "viewManager", "about", "setting", "userDirectory", "sessionManager", "authorizationManager", "serviceManager", "perfManager", "scheduledTaskManager", "alarmManager", "eventManager", "taskManager", "extensionManager", "customizationSpecManager", "customFieldsManager", "accountManager", "diagnosticManager", "licenseManager", "searchIndex", "fileManager", "datastoreNamespaceManager", "virtualDiskManager", "virtualizationManager", "snmpSystem", "vmProvisioningChecker", "vmCompatibilityChecker", "ovfManager", "ipPoolManager", "dvSwitchManager", "hostProfileManager", "clusterProfileManager", "complianceManager", "localizationManager", "storageResourceManager", "guestOperationsManager", "overheadMemoryManager", "certificateManager", "ioFilterManager", "vStorageObjectManager", "hostSpecManager", "cryptoManager", "healthUpdateManager", "failoverClusterConfigurator", "failoverClusterManager"}
)
public class ServiceContent extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference rootFolder;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference propertyCollector;
   protected ManagedObjectReference viewManager;
   @XmlElement(
      required = true
   )
   protected AboutInfo about;
   protected ManagedObjectReference setting;
   protected ManagedObjectReference userDirectory;
   protected ManagedObjectReference sessionManager;
   protected ManagedObjectReference authorizationManager;
   protected ManagedObjectReference serviceManager;
   protected ManagedObjectReference perfManager;
   protected ManagedObjectReference scheduledTaskManager;
   protected ManagedObjectReference alarmManager;
   protected ManagedObjectReference eventManager;
   protected ManagedObjectReference taskManager;
   protected ManagedObjectReference extensionManager;
   protected ManagedObjectReference customizationSpecManager;
   protected ManagedObjectReference customFieldsManager;
   protected ManagedObjectReference accountManager;
   protected ManagedObjectReference diagnosticManager;
   protected ManagedObjectReference licenseManager;
   protected ManagedObjectReference searchIndex;
   protected ManagedObjectReference fileManager;
   protected ManagedObjectReference datastoreNamespaceManager;
   protected ManagedObjectReference virtualDiskManager;
   protected ManagedObjectReference virtualizationManager;
   protected ManagedObjectReference snmpSystem;
   protected ManagedObjectReference vmProvisioningChecker;
   protected ManagedObjectReference vmCompatibilityChecker;
   protected ManagedObjectReference ovfManager;
   protected ManagedObjectReference ipPoolManager;
   protected ManagedObjectReference dvSwitchManager;
   protected ManagedObjectReference hostProfileManager;
   protected ManagedObjectReference clusterProfileManager;
   protected ManagedObjectReference complianceManager;
   protected ManagedObjectReference localizationManager;
   protected ManagedObjectReference storageResourceManager;
   protected ManagedObjectReference guestOperationsManager;
   protected ManagedObjectReference overheadMemoryManager;
   protected ManagedObjectReference certificateManager;
   protected ManagedObjectReference ioFilterManager;
   protected ManagedObjectReference vStorageObjectManager;
   protected ManagedObjectReference hostSpecManager;
   protected ManagedObjectReference cryptoManager;
   protected ManagedObjectReference healthUpdateManager;
   protected ManagedObjectReference failoverClusterConfigurator;
   protected ManagedObjectReference failoverClusterManager;

   public ManagedObjectReference getRootFolder() {
      return this.rootFolder;
   }

   public void setRootFolder(ManagedObjectReference var1) {
      this.rootFolder = var1;
   }

   public ManagedObjectReference getPropertyCollector() {
      return this.propertyCollector;
   }

   public void setPropertyCollector(ManagedObjectReference var1) {
      this.propertyCollector = var1;
   }

   public ManagedObjectReference getViewManager() {
      return this.viewManager;
   }

   public void setViewManager(ManagedObjectReference var1) {
      this.viewManager = var1;
   }

   public AboutInfo getAbout() {
      return this.about;
   }

   public void setAbout(AboutInfo var1) {
      this.about = var1;
   }

   public ManagedObjectReference getSetting() {
      return this.setting;
   }

   public void setSetting(ManagedObjectReference var1) {
      this.setting = var1;
   }

   public ManagedObjectReference getUserDirectory() {
      return this.userDirectory;
   }

   public void setUserDirectory(ManagedObjectReference var1) {
      this.userDirectory = var1;
   }

   public ManagedObjectReference getSessionManager() {
      return this.sessionManager;
   }

   public void setSessionManager(ManagedObjectReference var1) {
      this.sessionManager = var1;
   }

   public ManagedObjectReference getAuthorizationManager() {
      return this.authorizationManager;
   }

   public void setAuthorizationManager(ManagedObjectReference var1) {
      this.authorizationManager = var1;
   }

   public ManagedObjectReference getServiceManager() {
      return this.serviceManager;
   }

   public void setServiceManager(ManagedObjectReference var1) {
      this.serviceManager = var1;
   }

   public ManagedObjectReference getPerfManager() {
      return this.perfManager;
   }

   public void setPerfManager(ManagedObjectReference var1) {
      this.perfManager = var1;
   }

   public ManagedObjectReference getScheduledTaskManager() {
      return this.scheduledTaskManager;
   }

   public void setScheduledTaskManager(ManagedObjectReference var1) {
      this.scheduledTaskManager = var1;
   }

   public ManagedObjectReference getAlarmManager() {
      return this.alarmManager;
   }

   public void setAlarmManager(ManagedObjectReference var1) {
      this.alarmManager = var1;
   }

   public ManagedObjectReference getEventManager() {
      return this.eventManager;
   }

   public void setEventManager(ManagedObjectReference var1) {
      this.eventManager = var1;
   }

   public ManagedObjectReference getTaskManager() {
      return this.taskManager;
   }

   public void setTaskManager(ManagedObjectReference var1) {
      this.taskManager = var1;
   }

   public ManagedObjectReference getExtensionManager() {
      return this.extensionManager;
   }

   public void setExtensionManager(ManagedObjectReference var1) {
      this.extensionManager = var1;
   }

   public ManagedObjectReference getCustomizationSpecManager() {
      return this.customizationSpecManager;
   }

   public void setCustomizationSpecManager(ManagedObjectReference var1) {
      this.customizationSpecManager = var1;
   }

   public ManagedObjectReference getCustomFieldsManager() {
      return this.customFieldsManager;
   }

   public void setCustomFieldsManager(ManagedObjectReference var1) {
      this.customFieldsManager = var1;
   }

   public ManagedObjectReference getAccountManager() {
      return this.accountManager;
   }

   public void setAccountManager(ManagedObjectReference var1) {
      this.accountManager = var1;
   }

   public ManagedObjectReference getDiagnosticManager() {
      return this.diagnosticManager;
   }

   public void setDiagnosticManager(ManagedObjectReference var1) {
      this.diagnosticManager = var1;
   }

   public ManagedObjectReference getLicenseManager() {
      return this.licenseManager;
   }

   public void setLicenseManager(ManagedObjectReference var1) {
      this.licenseManager = var1;
   }

   public ManagedObjectReference getSearchIndex() {
      return this.searchIndex;
   }

   public void setSearchIndex(ManagedObjectReference var1) {
      this.searchIndex = var1;
   }

   public ManagedObjectReference getFileManager() {
      return this.fileManager;
   }

   public void setFileManager(ManagedObjectReference var1) {
      this.fileManager = var1;
   }

   public ManagedObjectReference getDatastoreNamespaceManager() {
      return this.datastoreNamespaceManager;
   }

   public void setDatastoreNamespaceManager(ManagedObjectReference var1) {
      this.datastoreNamespaceManager = var1;
   }

   public ManagedObjectReference getVirtualDiskManager() {
      return this.virtualDiskManager;
   }

   public void setVirtualDiskManager(ManagedObjectReference var1) {
      this.virtualDiskManager = var1;
   }

   public ManagedObjectReference getVirtualizationManager() {
      return this.virtualizationManager;
   }

   public void setVirtualizationManager(ManagedObjectReference var1) {
      this.virtualizationManager = var1;
   }

   public ManagedObjectReference getSnmpSystem() {
      return this.snmpSystem;
   }

   public void setSnmpSystem(ManagedObjectReference var1) {
      this.snmpSystem = var1;
   }

   public ManagedObjectReference getVmProvisioningChecker() {
      return this.vmProvisioningChecker;
   }

   public void setVmProvisioningChecker(ManagedObjectReference var1) {
      this.vmProvisioningChecker = var1;
   }

   public ManagedObjectReference getVmCompatibilityChecker() {
      return this.vmCompatibilityChecker;
   }

   public void setVmCompatibilityChecker(ManagedObjectReference var1) {
      this.vmCompatibilityChecker = var1;
   }

   public ManagedObjectReference getOvfManager() {
      return this.ovfManager;
   }

   public void setOvfManager(ManagedObjectReference var1) {
      this.ovfManager = var1;
   }

   public ManagedObjectReference getIpPoolManager() {
      return this.ipPoolManager;
   }

   public void setIpPoolManager(ManagedObjectReference var1) {
      this.ipPoolManager = var1;
   }

   public ManagedObjectReference getDvSwitchManager() {
      return this.dvSwitchManager;
   }

   public void setDvSwitchManager(ManagedObjectReference var1) {
      this.dvSwitchManager = var1;
   }

   public ManagedObjectReference getHostProfileManager() {
      return this.hostProfileManager;
   }

   public void setHostProfileManager(ManagedObjectReference var1) {
      this.hostProfileManager = var1;
   }

   public ManagedObjectReference getClusterProfileManager() {
      return this.clusterProfileManager;
   }

   public void setClusterProfileManager(ManagedObjectReference var1) {
      this.clusterProfileManager = var1;
   }

   public ManagedObjectReference getComplianceManager() {
      return this.complianceManager;
   }

   public void setComplianceManager(ManagedObjectReference var1) {
      this.complianceManager = var1;
   }

   public ManagedObjectReference getLocalizationManager() {
      return this.localizationManager;
   }

   public void setLocalizationManager(ManagedObjectReference var1) {
      this.localizationManager = var1;
   }

   public ManagedObjectReference getStorageResourceManager() {
      return this.storageResourceManager;
   }

   public void setStorageResourceManager(ManagedObjectReference var1) {
      this.storageResourceManager = var1;
   }

   public ManagedObjectReference getGuestOperationsManager() {
      return this.guestOperationsManager;
   }

   public void setGuestOperationsManager(ManagedObjectReference var1) {
      this.guestOperationsManager = var1;
   }

   public ManagedObjectReference getOverheadMemoryManager() {
      return this.overheadMemoryManager;
   }

   public void setOverheadMemoryManager(ManagedObjectReference var1) {
      this.overheadMemoryManager = var1;
   }

   public ManagedObjectReference getCertificateManager() {
      return this.certificateManager;
   }

   public void setCertificateManager(ManagedObjectReference var1) {
      this.certificateManager = var1;
   }

   public ManagedObjectReference getIoFilterManager() {
      return this.ioFilterManager;
   }

   public void setIoFilterManager(ManagedObjectReference var1) {
      this.ioFilterManager = var1;
   }

   public ManagedObjectReference getVStorageObjectManager() {
      return this.vStorageObjectManager;
   }

   public void setVStorageObjectManager(ManagedObjectReference var1) {
      this.vStorageObjectManager = var1;
   }

   public ManagedObjectReference getHostSpecManager() {
      return this.hostSpecManager;
   }

   public void setHostSpecManager(ManagedObjectReference var1) {
      this.hostSpecManager = var1;
   }

   public ManagedObjectReference getCryptoManager() {
      return this.cryptoManager;
   }

   public void setCryptoManager(ManagedObjectReference var1) {
      this.cryptoManager = var1;
   }

   public ManagedObjectReference getHealthUpdateManager() {
      return this.healthUpdateManager;
   }

   public void setHealthUpdateManager(ManagedObjectReference var1) {
      this.healthUpdateManager = var1;
   }

   public ManagedObjectReference getFailoverClusterConfigurator() {
      return this.failoverClusterConfigurator;
   }

   public void setFailoverClusterConfigurator(ManagedObjectReference var1) {
      this.failoverClusterConfigurator = var1;
   }

   public ManagedObjectReference getFailoverClusterManager() {
      return this.failoverClusterManager;
   }

   public void setFailoverClusterManager(ManagedObjectReference var1) {
      this.failoverClusterManager = var1;
   }
}
