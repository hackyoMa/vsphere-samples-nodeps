package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostEsxAgentHostManagerConfigInfo",
   propOrder = {"agentVmDatastore", "agentVmNetwork"}
)
public class HostEsxAgentHostManagerConfigInfo extends DynamicData {
   protected ManagedObjectReference agentVmDatastore;
   protected ManagedObjectReference agentVmNetwork;

   public ManagedObjectReference getAgentVmDatastore() {
      return this.agentVmDatastore;
   }

   public void setAgentVmDatastore(ManagedObjectReference var1) {
      this.agentVmDatastore = var1;
   }

   public ManagedObjectReference getAgentVmNetwork() {
      return this.agentVmNetwork;
   }

   public void setAgentVmNetwork(ManagedObjectReference var1) {
      this.agentVmNetwork = var1;
   }
}
