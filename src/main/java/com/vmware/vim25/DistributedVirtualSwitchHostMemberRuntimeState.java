package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DistributedVirtualSwitchHostMemberRuntimeState",
   propOrder = {"currentMaxProxySwitchPorts"}
)
public class DistributedVirtualSwitchHostMemberRuntimeState extends DynamicData {
   protected int currentMaxProxySwitchPorts;

   public int getCurrentMaxProxySwitchPorts() {
      return this.currentMaxProxySwitchPorts;
   }

   public void setCurrentMaxProxySwitchPorts(int var1) {
      this.currentMaxProxySwitchPorts = var1;
   }
}
