package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DistributedVirtualSwitchManagerHostDvsMembershipFilter",
   propOrder = {"distributedVirtualSwitch"}
)
public class DistributedVirtualSwitchManagerHostDvsMembershipFilter extends DistributedVirtualSwitchManagerHostDvsFilterSpec {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference distributedVirtualSwitch;

   public ManagedObjectReference getDistributedVirtualSwitch() {
      return this.distributedVirtualSwitch;
   }

   public void setDistributedVirtualSwitch(ManagedObjectReference var1) {
      this.distributedVirtualSwitch = var1;
   }
}
