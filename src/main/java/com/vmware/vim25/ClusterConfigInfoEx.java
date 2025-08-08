package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterConfigInfoEx",
   propOrder = {"dasConfig", "dasVmConfig", "drsConfig", "drsVmConfig", "rule", "orchestration", "vmOrchestration", "dpmConfigInfo", "dpmHostConfig", "vsanConfigInfo", "vsanHostConfig", "group", "infraUpdateHaConfig", "proactiveDrsConfig"}
)
public class ClusterConfigInfoEx extends ComputeResourceConfigInfo {
   @XmlElement(
      required = true
   )
   protected ClusterDasConfigInfo dasConfig;
   protected List<ClusterDasVmConfigInfo> dasVmConfig;
   @XmlElement(
      required = true
   )
   protected ClusterDrsConfigInfo drsConfig;
   protected List<ClusterDrsVmConfigInfo> drsVmConfig;
   protected List<ClusterRuleInfo> rule;
   protected ClusterOrchestrationInfo orchestration;
   protected List<ClusterVmOrchestrationInfo> vmOrchestration;
   protected ClusterDpmConfigInfo dpmConfigInfo;
   protected List<ClusterDpmHostConfigInfo> dpmHostConfig;
   protected VsanClusterConfigInfo vsanConfigInfo;
   protected List<VsanHostConfigInfo> vsanHostConfig;
   protected List<ClusterGroupInfo> group;
   protected ClusterInfraUpdateHaConfigInfo infraUpdateHaConfig;
   protected ClusterProactiveDrsConfigInfo proactiveDrsConfig;

   public ClusterDasConfigInfo getDasConfig() {
      return this.dasConfig;
   }

   public void setDasConfig(ClusterDasConfigInfo var1) {
      this.dasConfig = var1;
   }

   public List<ClusterDasVmConfigInfo> getDasVmConfig() {
      if (this.dasVmConfig == null) {
         this.dasVmConfig = new ArrayList();
      }

      return this.dasVmConfig;
   }

   public ClusterDrsConfigInfo getDrsConfig() {
      return this.drsConfig;
   }

   public void setDrsConfig(ClusterDrsConfigInfo var1) {
      this.drsConfig = var1;
   }

   public List<ClusterDrsVmConfigInfo> getDrsVmConfig() {
      if (this.drsVmConfig == null) {
         this.drsVmConfig = new ArrayList();
      }

      return this.drsVmConfig;
   }

   public List<ClusterRuleInfo> getRule() {
      if (this.rule == null) {
         this.rule = new ArrayList();
      }

      return this.rule;
   }

   public ClusterOrchestrationInfo getOrchestration() {
      return this.orchestration;
   }

   public void setOrchestration(ClusterOrchestrationInfo var1) {
      this.orchestration = var1;
   }

   public List<ClusterVmOrchestrationInfo> getVmOrchestration() {
      if (this.vmOrchestration == null) {
         this.vmOrchestration = new ArrayList();
      }

      return this.vmOrchestration;
   }

   public ClusterDpmConfigInfo getDpmConfigInfo() {
      return this.dpmConfigInfo;
   }

   public void setDpmConfigInfo(ClusterDpmConfigInfo var1) {
      this.dpmConfigInfo = var1;
   }

   public List<ClusterDpmHostConfigInfo> getDpmHostConfig() {
      if (this.dpmHostConfig == null) {
         this.dpmHostConfig = new ArrayList();
      }

      return this.dpmHostConfig;
   }

   public VsanClusterConfigInfo getVsanConfigInfo() {
      return this.vsanConfigInfo;
   }

   public void setVsanConfigInfo(VsanClusterConfigInfo var1) {
      this.vsanConfigInfo = var1;
   }

   public List<VsanHostConfigInfo> getVsanHostConfig() {
      if (this.vsanHostConfig == null) {
         this.vsanHostConfig = new ArrayList();
      }

      return this.vsanHostConfig;
   }

   public List<ClusterGroupInfo> getGroup() {
      if (this.group == null) {
         this.group = new ArrayList();
      }

      return this.group;
   }

   public ClusterInfraUpdateHaConfigInfo getInfraUpdateHaConfig() {
      return this.infraUpdateHaConfig;
   }

   public void setInfraUpdateHaConfig(ClusterInfraUpdateHaConfigInfo var1) {
      this.infraUpdateHaConfig = var1;
   }

   public ClusterProactiveDrsConfigInfo getProactiveDrsConfig() {
      return this.proactiveDrsConfig;
   }

   public void setProactiveDrsConfig(ClusterProactiveDrsConfigInfo var1) {
      this.proactiveDrsConfig = var1;
   }
}
