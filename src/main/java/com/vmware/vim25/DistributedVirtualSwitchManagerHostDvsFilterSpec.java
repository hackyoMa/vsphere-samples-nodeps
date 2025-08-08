package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DistributedVirtualSwitchManagerHostDvsFilterSpec",
   propOrder = {"inclusive"}
)
@XmlSeeAlso({DistributedVirtualSwitchManagerHostArrayFilter.class, DistributedVirtualSwitchManagerHostContainerFilter.class, DistributedVirtualSwitchManagerHostDvsMembershipFilter.class})
public class DistributedVirtualSwitchManagerHostDvsFilterSpec extends DynamicData {
   protected boolean inclusive;

   public boolean isInclusive() {
      return this.inclusive;
   }

   public void setInclusive(boolean var1) {
      this.inclusive = var1;
   }
}
