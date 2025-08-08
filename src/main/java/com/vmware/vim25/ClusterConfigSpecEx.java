package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterConfigSpecEx",
   propOrder = {"dasConfig", "dasVmConfigSpec", "drsConfig", "drsVmConfigSpec", "rulesSpec", "orchestration", "vmOrchestrationSpec", "dpmConfig", "dpmHostConfigSpec", "vsanConfig", "vsanHostConfigSpec", "groupSpec", "infraUpdateHaConfig", "proactiveDrsConfig"}
)
public class ClusterConfigSpecEx extends ComputeResourceConfigSpec {
   protected ClusterDasConfigInfo dasConfig;
   protected List<ClusterDasVmConfigSpec> dasVmConfigSpec;
   protected ClusterDrsConfigInfo drsConfig;
   protected List<ClusterDrsVmConfigSpec> drsVmConfigSpec;
   protected List<ClusterRuleSpec> rulesSpec;
   protected ClusterOrchestrationInfo orchestration;
   protected List<ClusterVmOrchestrationSpec> vmOrchestrationSpec;
   protected ClusterDpmConfigInfo dpmConfig;
   protected List<ClusterDpmHostConfigSpec> dpmHostConfigSpec;
   protected VsanClusterConfigInfo vsanConfig;
   protected List<VsanHostConfigInfo> vsanHostConfigSpec;
   protected List<ClusterGroupSpec> groupSpec;
   protected ClusterInfraUpdateHaConfigInfo infraUpdateHaConfig;
   protected ClusterProactiveDrsConfigInfo proactiveDrsConfig;

   public ClusterDasConfigInfo getDasConfig() {
      return this.dasConfig;
   }

   public void setDasConfig(ClusterDasConfigInfo var1) {
      this.dasConfig = var1;
   }

   public List<ClusterDasVmConfigSpec> getDasVmConfigSpec() {
      if (this.dasVmConfigSpec == null) {
         this.dasVmConfigSpec = new ArrayList();
      }

      return this.dasVmConfigSpec;
   }

   public ClusterDrsConfigInfo getDrsConfig() {
      return this.drsConfig;
   }

   public void setDrsConfig(ClusterDrsConfigInfo var1) {
      this.drsConfig = var1;
   }

   public List<ClusterDrsVmConfigSpec> getDrsVmConfigSpec() {
      if (this.drsVmConfigSpec == null) {
         this.drsVmConfigSpec = new ArrayList();
      }

      return this.drsVmConfigSpec;
   }

   public List<ClusterRuleSpec> getRulesSpec() {
      if (this.rulesSpec == null) {
         this.rulesSpec = new ArrayList();
      }

      return this.rulesSpec;
   }

   public ClusterOrchestrationInfo getOrchestration() {
      return this.orchestration;
   }

   public void setOrchestration(ClusterOrchestrationInfo var1) {
      this.orchestration = var1;
   }

   public List<ClusterVmOrchestrationSpec> getVmOrchestrationSpec() {
      if (this.vmOrchestrationSpec == null) {
         this.vmOrchestrationSpec = new ArrayList();
      }

      return this.vmOrchestrationSpec;
   }

   public ClusterDpmConfigInfo getDpmConfig() {
      return this.dpmConfig;
   }

   public void setDpmConfig(ClusterDpmConfigInfo var1) {
      this.dpmConfig = var1;
   }

   public List<ClusterDpmHostConfigSpec> getDpmHostConfigSpec() {
      if (this.dpmHostConfigSpec == null) {
         this.dpmHostConfigSpec = new ArrayList();
      }

      return this.dpmHostConfigSpec;
   }

   public VsanClusterConfigInfo getVsanConfig() {
      return this.vsanConfig;
   }

   public void setVsanConfig(VsanClusterConfigInfo var1) {
      this.vsanConfig = var1;
   }

   public List<VsanHostConfigInfo> getVsanHostConfigSpec() {
      if (this.vsanHostConfigSpec == null) {
         this.vsanHostConfigSpec = new ArrayList();
      }

      return this.vsanHostConfigSpec;
   }

   public List<ClusterGroupSpec> getGroupSpec() {
      if (this.groupSpec == null) {
         this.groupSpec = new ArrayList();
      }

      return this.groupSpec;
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
