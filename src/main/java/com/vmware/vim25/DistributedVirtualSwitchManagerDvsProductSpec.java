package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DistributedVirtualSwitchManagerDvsProductSpec",
   propOrder = {"newSwitchProductSpec", "distributedVirtualSwitch"}
)
public class DistributedVirtualSwitchManagerDvsProductSpec extends DynamicData {
   protected DistributedVirtualSwitchProductSpec newSwitchProductSpec;
   protected ManagedObjectReference distributedVirtualSwitch;

   public DistributedVirtualSwitchProductSpec getNewSwitchProductSpec() {
      return this.newSwitchProductSpec;
   }

   public void setNewSwitchProductSpec(DistributedVirtualSwitchProductSpec var1) {
      this.newSwitchProductSpec = var1;
   }

   public ManagedObjectReference getDistributedVirtualSwitch() {
      return this.distributedVirtualSwitch;
   }

   public void setDistributedVirtualSwitch(ManagedObjectReference var1) {
      this.distributedVirtualSwitch = var1;
   }
}
