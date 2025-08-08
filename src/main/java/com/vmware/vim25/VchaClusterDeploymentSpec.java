package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VchaClusterDeploymentSpec",
   propOrder = {"passiveDeploymentSpec", "witnessDeploymentSpec", "activeVcSpec", "activeVcNetworkConfig"}
)
public class VchaClusterDeploymentSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected PassiveNodeDeploymentSpec passiveDeploymentSpec;
   @XmlElement(
      required = true
   )
   protected NodeDeploymentSpec witnessDeploymentSpec;
   @XmlElement(
      required = true
   )
   protected SourceNodeSpec activeVcSpec;
   protected ClusterNetworkConfigSpec activeVcNetworkConfig;

   public PassiveNodeDeploymentSpec getPassiveDeploymentSpec() {
      return this.passiveDeploymentSpec;
   }

   public void setPassiveDeploymentSpec(PassiveNodeDeploymentSpec var1) {
      this.passiveDeploymentSpec = var1;
   }

   public NodeDeploymentSpec getWitnessDeploymentSpec() {
      return this.witnessDeploymentSpec;
   }

   public void setWitnessDeploymentSpec(NodeDeploymentSpec var1) {
      this.witnessDeploymentSpec = var1;
   }

   public SourceNodeSpec getActiveVcSpec() {
      return this.activeVcSpec;
   }

   public void setActiveVcSpec(SourceNodeSpec var1) {
      this.activeVcSpec = var1;
   }

   public ClusterNetworkConfigSpec getActiveVcNetworkConfig() {
      return this.activeVcNetworkConfig;
   }

   public void setActiveVcNetworkConfig(ClusterNetworkConfigSpec var1) {
      this.activeVcNetworkConfig = var1;
   }
}
