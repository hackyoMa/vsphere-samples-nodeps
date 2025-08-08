package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterVmOrchestrationSpec",
   propOrder = {"info"}
)
public class ClusterVmOrchestrationSpec extends ArrayUpdateSpec {
   protected ClusterVmOrchestrationInfo info;

   public ClusterVmOrchestrationInfo getInfo() {
      return this.info;
   }

   public void setInfo(ClusterVmOrchestrationInfo var1) {
      this.info = var1;
   }
}
