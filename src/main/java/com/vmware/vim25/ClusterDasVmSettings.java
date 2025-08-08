package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterDasVmSettings",
   propOrder = {"restartPriority", "restartPriorityTimeout", "isolationResponse", "vmToolsMonitoringSettings", "vmComponentProtectionSettings"}
)
public class ClusterDasVmSettings extends DynamicData {
   protected String restartPriority;
   protected Integer restartPriorityTimeout;
   protected String isolationResponse;
   protected ClusterVmToolsMonitoringSettings vmToolsMonitoringSettings;
   protected ClusterVmComponentProtectionSettings vmComponentProtectionSettings;

   public String getRestartPriority() {
      return this.restartPriority;
   }

   public void setRestartPriority(String var1) {
      this.restartPriority = var1;
   }

   public Integer getRestartPriorityTimeout() {
      return this.restartPriorityTimeout;
   }

   public void setRestartPriorityTimeout(Integer var1) {
      this.restartPriorityTimeout = var1;
   }

   public String getIsolationResponse() {
      return this.isolationResponse;
   }

   public void setIsolationResponse(String var1) {
      this.isolationResponse = var1;
   }

   public ClusterVmToolsMonitoringSettings getVmToolsMonitoringSettings() {
      return this.vmToolsMonitoringSettings;
   }

   public void setVmToolsMonitoringSettings(ClusterVmToolsMonitoringSettings var1) {
      this.vmToolsMonitoringSettings = var1;
   }

   public ClusterVmComponentProtectionSettings getVmComponentProtectionSettings() {
      return this.vmComponentProtectionSettings;
   }

   public void setVmComponentProtectionSettings(ClusterVmComponentProtectionSettings var1) {
      this.vmComponentProtectionSettings = var1;
   }
}
