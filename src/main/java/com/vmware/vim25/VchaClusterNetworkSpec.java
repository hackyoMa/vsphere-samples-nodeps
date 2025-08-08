package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VchaClusterNetworkSpec",
   propOrder = {"witnessNetworkSpec", "passiveNetworkSpec"}
)
public class VchaClusterNetworkSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected NodeNetworkSpec witnessNetworkSpec;
   @XmlElement(
      required = true
   )
   protected PassiveNodeNetworkSpec passiveNetworkSpec;

   public NodeNetworkSpec getWitnessNetworkSpec() {
      return this.witnessNetworkSpec;
   }

   public void setWitnessNetworkSpec(NodeNetworkSpec var1) {
      this.witnessNetworkSpec = var1;
   }

   public PassiveNodeNetworkSpec getPassiveNetworkSpec() {
      return this.passiveNetworkSpec;
   }

   public void setPassiveNetworkSpec(PassiveNodeNetworkSpec var1) {
      this.passiveNetworkSpec = var1;
   }
}
