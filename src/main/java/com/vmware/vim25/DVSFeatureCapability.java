package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DVSFeatureCapability",
   propOrder = {"networkResourceManagementSupported", "vmDirectPathGen2Supported", "nicTeamingPolicy", "networkResourcePoolHighShareValue", "networkResourceManagementCapability", "healthCheckCapability", "rollbackCapability", "backupRestoreCapability", "networkFilterSupported", "macLearningSupported"}
)
@XmlSeeAlso({VMwareDVSFeatureCapability.class})
public class DVSFeatureCapability extends DynamicData {
   protected boolean networkResourceManagementSupported;
   protected boolean vmDirectPathGen2Supported;
   protected List<String> nicTeamingPolicy;
   protected Integer networkResourcePoolHighShareValue;
   protected DVSNetworkResourceManagementCapability networkResourceManagementCapability;
   protected DVSHealthCheckCapability healthCheckCapability;
   protected DVSRollbackCapability rollbackCapability;
   protected DVSBackupRestoreCapability backupRestoreCapability;
   protected Boolean networkFilterSupported;
   protected Boolean macLearningSupported;

   public boolean isNetworkResourceManagementSupported() {
      return this.networkResourceManagementSupported;
   }

   public void setNetworkResourceManagementSupported(boolean var1) {
      this.networkResourceManagementSupported = var1;
   }

   public boolean isVmDirectPathGen2Supported() {
      return this.vmDirectPathGen2Supported;
   }

   public void setVmDirectPathGen2Supported(boolean var1) {
      this.vmDirectPathGen2Supported = var1;
   }

   public List<String> getNicTeamingPolicy() {
      if (this.nicTeamingPolicy == null) {
         this.nicTeamingPolicy = new ArrayList();
      }

      return this.nicTeamingPolicy;
   }

   public Integer getNetworkResourcePoolHighShareValue() {
      return this.networkResourcePoolHighShareValue;
   }

   public void setNetworkResourcePoolHighShareValue(Integer var1) {
      this.networkResourcePoolHighShareValue = var1;
   }

   public DVSNetworkResourceManagementCapability getNetworkResourceManagementCapability() {
      return this.networkResourceManagementCapability;
   }

   public void setNetworkResourceManagementCapability(DVSNetworkResourceManagementCapability var1) {
      this.networkResourceManagementCapability = var1;
   }

   public DVSHealthCheckCapability getHealthCheckCapability() {
      return this.healthCheckCapability;
   }

   public void setHealthCheckCapability(DVSHealthCheckCapability var1) {
      this.healthCheckCapability = var1;
   }

   public DVSRollbackCapability getRollbackCapability() {
      return this.rollbackCapability;
   }

   public void setRollbackCapability(DVSRollbackCapability var1) {
      this.rollbackCapability = var1;
   }

   public DVSBackupRestoreCapability getBackupRestoreCapability() {
      return this.backupRestoreCapability;
   }

   public void setBackupRestoreCapability(DVSBackupRestoreCapability var1) {
      this.backupRestoreCapability = var1;
   }

   public Boolean isNetworkFilterSupported() {
      return this.networkFilterSupported;
   }

   public void setNetworkFilterSupported(Boolean var1) {
      this.networkFilterSupported = var1;
   }

   public Boolean isMacLearningSupported() {
      return this.macLearningSupported;
   }

   public void setMacLearningSupported(Boolean var1) {
      this.macLearningSupported = var1;
   }
}
