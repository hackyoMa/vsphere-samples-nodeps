package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostConfigSpec",
   propOrder = {"nasDatastore", "network", "nicTypeSelection", "service", "firewall", "option", "datastorePrincipal", "datastorePrincipalPasswd", "datetime", "storageDevice", "license", "security", "userAccount", "usergroupAccount", "memory", "activeDirectory", "genericConfig", "graphicsConfig"}
)
public class HostConfigSpec extends DynamicData {
   protected List<HostNasVolumeConfig> nasDatastore;
   protected HostNetworkConfig network;
   protected List<HostVirtualNicManagerNicTypeSelection> nicTypeSelection;
   protected List<HostServiceConfig> service;
   protected HostFirewallConfig firewall;
   protected List<OptionValue> option;
   protected String datastorePrincipal;
   protected String datastorePrincipalPasswd;
   protected HostDateTimeConfig datetime;
   protected HostStorageDeviceInfo storageDevice;
   protected HostLicenseSpec license;
   protected HostSecuritySpec security;
   protected List<HostAccountSpec> userAccount;
   protected List<HostAccountSpec> usergroupAccount;
   protected HostMemorySpec memory;
   protected List<HostActiveDirectory> activeDirectory;
   protected List<KeyAnyValue> genericConfig;
   protected HostGraphicsConfig graphicsConfig;

   public List<HostNasVolumeConfig> getNasDatastore() {
      if (this.nasDatastore == null) {
         this.nasDatastore = new ArrayList();
      }

      return this.nasDatastore;
   }

   public HostNetworkConfig getNetwork() {
      return this.network;
   }

   public void setNetwork(HostNetworkConfig var1) {
      this.network = var1;
   }

   public List<HostVirtualNicManagerNicTypeSelection> getNicTypeSelection() {
      if (this.nicTypeSelection == null) {
         this.nicTypeSelection = new ArrayList();
      }

      return this.nicTypeSelection;
   }

   public List<HostServiceConfig> getService() {
      if (this.service == null) {
         this.service = new ArrayList();
      }

      return this.service;
   }

   public HostFirewallConfig getFirewall() {
      return this.firewall;
   }

   public void setFirewall(HostFirewallConfig var1) {
      this.firewall = var1;
   }

   public List<OptionValue> getOption() {
      if (this.option == null) {
         this.option = new ArrayList();
      }

      return this.option;
   }

   public String getDatastorePrincipal() {
      return this.datastorePrincipal;
   }

   public void setDatastorePrincipal(String var1) {
      this.datastorePrincipal = var1;
   }

   public String getDatastorePrincipalPasswd() {
      return this.datastorePrincipalPasswd;
   }

   public void setDatastorePrincipalPasswd(String var1) {
      this.datastorePrincipalPasswd = var1;
   }

   public HostDateTimeConfig getDatetime() {
      return this.datetime;
   }

   public void setDatetime(HostDateTimeConfig var1) {
      this.datetime = var1;
   }

   public HostStorageDeviceInfo getStorageDevice() {
      return this.storageDevice;
   }

   public void setStorageDevice(HostStorageDeviceInfo var1) {
      this.storageDevice = var1;
   }

   public HostLicenseSpec getLicense() {
      return this.license;
   }

   public void setLicense(HostLicenseSpec var1) {
      this.license = var1;
   }

   public HostSecuritySpec getSecurity() {
      return this.security;
   }

   public void setSecurity(HostSecuritySpec var1) {
      this.security = var1;
   }

   public List<HostAccountSpec> getUserAccount() {
      if (this.userAccount == null) {
         this.userAccount = new ArrayList();
      }

      return this.userAccount;
   }

   public List<HostAccountSpec> getUsergroupAccount() {
      if (this.usergroupAccount == null) {
         this.usergroupAccount = new ArrayList();
      }

      return this.usergroupAccount;
   }

   public HostMemorySpec getMemory() {
      return this.memory;
   }

   public void setMemory(HostMemorySpec var1) {
      this.memory = var1;
   }

   public List<HostActiveDirectory> getActiveDirectory() {
      if (this.activeDirectory == null) {
         this.activeDirectory = new ArrayList();
      }

      return this.activeDirectory;
   }

   public List<KeyAnyValue> getGenericConfig() {
      if (this.genericConfig == null) {
         this.genericConfig = new ArrayList();
      }

      return this.genericConfig;
   }

   public HostGraphicsConfig getGraphicsConfig() {
      return this.graphicsConfig;
   }

   public void setGraphicsConfig(HostGraphicsConfig var1) {
      this.graphicsConfig = var1;
   }
}
