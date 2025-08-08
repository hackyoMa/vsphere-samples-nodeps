package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostListSummary",
   propOrder = {"host", "hardware", "runtime", "config", "quickStats", "overallStatus", "rebootRequired", "customValue", "managementServerIp", "maxEVCModeKey", "currentEVCModeKey", "gateway", "tpmAttestation"}
)
public class HostListSummary extends DynamicData {
   protected ManagedObjectReference host;
   protected HostHardwareSummary hardware;
   protected HostRuntimeInfo runtime;
   @XmlElement(
      required = true
   )
   protected HostConfigSummary config;
   @XmlElement(
      required = true
   )
   protected HostListSummaryQuickStats quickStats;
   @XmlElement(
      required = true
   )
   protected ManagedEntityStatus overallStatus;
   protected boolean rebootRequired;
   protected List<CustomFieldValue> customValue;
   protected String managementServerIp;
   protected String maxEVCModeKey;
   protected String currentEVCModeKey;
   protected HostListSummaryGatewaySummary gateway;
   protected HostTpmAttestationInfo tpmAttestation;

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public HostHardwareSummary getHardware() {
      return this.hardware;
   }

   public void setHardware(HostHardwareSummary var1) {
      this.hardware = var1;
   }

   public HostRuntimeInfo getRuntime() {
      return this.runtime;
   }

   public void setRuntime(HostRuntimeInfo var1) {
      this.runtime = var1;
   }

   public HostConfigSummary getConfig() {
      return this.config;
   }

   public void setConfig(HostConfigSummary var1) {
      this.config = var1;
   }

   public HostListSummaryQuickStats getQuickStats() {
      return this.quickStats;
   }

   public void setQuickStats(HostListSummaryQuickStats var1) {
      this.quickStats = var1;
   }

   public ManagedEntityStatus getOverallStatus() {
      return this.overallStatus;
   }

   public void setOverallStatus(ManagedEntityStatus var1) {
      this.overallStatus = var1;
   }

   public boolean isRebootRequired() {
      return this.rebootRequired;
   }

   public void setRebootRequired(boolean var1) {
      this.rebootRequired = var1;
   }

   public List<CustomFieldValue> getCustomValue() {
      if (this.customValue == null) {
         this.customValue = new ArrayList();
      }

      return this.customValue;
   }

   public String getManagementServerIp() {
      return this.managementServerIp;
   }

   public void setManagementServerIp(String var1) {
      this.managementServerIp = var1;
   }

   public String getMaxEVCModeKey() {
      return this.maxEVCModeKey;
   }

   public void setMaxEVCModeKey(String var1) {
      this.maxEVCModeKey = var1;
   }

   public String getCurrentEVCModeKey() {
      return this.currentEVCModeKey;
   }

   public void setCurrentEVCModeKey(String var1) {
      this.currentEVCModeKey = var1;
   }

   public HostListSummaryGatewaySummary getGateway() {
      return this.gateway;
   }

   public void setGateway(HostListSummaryGatewaySummary var1) {
      this.gateway = var1;
   }

   public HostTpmAttestationInfo getTpmAttestation() {
      return this.tpmAttestation;
   }

   public void setTpmAttestation(HostTpmAttestationInfo var1) {
      this.tpmAttestation = var1;
   }
}
