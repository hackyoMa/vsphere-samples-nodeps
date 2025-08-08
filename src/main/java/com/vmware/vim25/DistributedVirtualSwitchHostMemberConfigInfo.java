package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DistributedVirtualSwitchHostMemberConfigInfo",
   propOrder = {"host", "maxProxySwitchPorts", "vendorSpecificConfig", "backing"}
)
public class DistributedVirtualSwitchHostMemberConfigInfo extends DynamicData {
   protected ManagedObjectReference host;
   protected int maxProxySwitchPorts;
   protected List<DistributedVirtualSwitchKeyedOpaqueBlob> vendorSpecificConfig;
   @XmlElement(
      required = true
   )
   protected DistributedVirtualSwitchHostMemberBacking backing;

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public int getMaxProxySwitchPorts() {
      return this.maxProxySwitchPorts;
   }

   public void setMaxProxySwitchPorts(int var1) {
      this.maxProxySwitchPorts = var1;
   }

   public List<DistributedVirtualSwitchKeyedOpaqueBlob> getVendorSpecificConfig() {
      if (this.vendorSpecificConfig == null) {
         this.vendorSpecificConfig = new ArrayList();
      }

      return this.vendorSpecificConfig;
   }

   public DistributedVirtualSwitchHostMemberBacking getBacking() {
      return this.backing;
   }

   public void setBacking(DistributedVirtualSwitchHostMemberBacking var1) {
      this.backing = var1;
   }
}
