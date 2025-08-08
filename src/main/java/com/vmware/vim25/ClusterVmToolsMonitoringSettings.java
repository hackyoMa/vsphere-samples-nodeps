package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterVmToolsMonitoringSettings",
   propOrder = {"enabled", "vmMonitoring", "clusterSettings", "failureInterval", "minUpTime", "maxFailures", "maxFailureWindow"}
)
public class ClusterVmToolsMonitoringSettings extends DynamicData {
   protected Boolean enabled;
   protected String vmMonitoring;
   protected Boolean clusterSettings;
   protected Integer failureInterval;
   protected Integer minUpTime;
   protected Integer maxFailures;
   protected Integer maxFailureWindow;

   public Boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(Boolean var1) {
      this.enabled = var1;
   }

   public String getVmMonitoring() {
      return this.vmMonitoring;
   }

   public void setVmMonitoring(String var1) {
      this.vmMonitoring = var1;
   }

   public Boolean isClusterSettings() {
      return this.clusterSettings;
   }

   public void setClusterSettings(Boolean var1) {
      this.clusterSettings = var1;
   }

   public Integer getFailureInterval() {
      return this.failureInterval;
   }

   public void setFailureInterval(Integer var1) {
      this.failureInterval = var1;
   }

   public Integer getMinUpTime() {
      return this.minUpTime;
   }

   public void setMinUpTime(Integer var1) {
      this.minUpTime = var1;
   }

   public Integer getMaxFailures() {
      return this.maxFailures;
   }

   public void setMaxFailures(Integer var1) {
      this.maxFailures = var1;
   }

   public Integer getMaxFailureWindow() {
      return this.maxFailureWindow;
   }

   public void setMaxFailureWindow(Integer var1) {
      this.maxFailureWindow = var1;
   }
}
