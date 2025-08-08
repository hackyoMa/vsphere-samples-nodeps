package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostProxySwitchSpec",
   propOrder = {"backing"}
)
public class HostProxySwitchSpec extends DynamicData {
   protected DistributedVirtualSwitchHostMemberBacking backing;

   public DistributedVirtualSwitchHostMemberBacking getBacking() {
      return this.backing;
   }

   public void setBacking(DistributedVirtualSwitchHostMemberBacking var1) {
      this.backing = var1;
   }
}
