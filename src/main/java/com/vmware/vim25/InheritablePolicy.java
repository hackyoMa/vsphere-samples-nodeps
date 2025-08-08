package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "InheritablePolicy",
   propOrder = {"inherited"}
)
@XmlSeeAlso({DVSVendorSpecificConfig.class, DVSTrafficShapingPolicy.class, IntPolicy.class, VmwareUplinkPortTeamingPolicy.class, DVSMacLearningPolicy.class, DVSSecurityPolicy.class, VMwareUplinkPortOrderPolicy.class, LongPolicy.class, VMwareUplinkLacpPolicy.class, DVSMacManagementPolicy.class, StringPolicy.class, DvsFilterPolicy.class, DVSFailureCriteria.class, VmwareDistributedVirtualSwitchVlanSpec.class, DvsFilterConfig.class, BoolPolicy.class})
public class InheritablePolicy extends DynamicData {
   protected boolean inherited;

   public boolean isInherited() {
      return this.inherited;
   }

   public void setInherited(boolean var1) {
      this.inherited = var1;
   }
}
