package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterOrchestrationInfo",
   propOrder = {"defaultVmReadiness"}
)
public class ClusterOrchestrationInfo extends DynamicData {
   protected ClusterVmReadiness defaultVmReadiness;

   public ClusterVmReadiness getDefaultVmReadiness() {
      return this.defaultVmReadiness;
   }

   public void setDefaultVmReadiness(ClusterVmReadiness var1) {
      this.defaultVmReadiness = var1;
   }
}
