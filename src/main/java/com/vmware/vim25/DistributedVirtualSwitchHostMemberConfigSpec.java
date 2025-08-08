package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DistributedVirtualSwitchHostMemberConfigSpec",
   propOrder = {"operation", "host", "backing", "maxProxySwitchPorts", "vendorSpecificConfig"}
)
public class DistributedVirtualSwitchHostMemberConfigSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String operation;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference host;
   protected DistributedVirtualSwitchHostMemberBacking backing;
   protected Integer maxProxySwitchPorts;
   protected List<DistributedVirtualSwitchKeyedOpaqueBlob> vendorSpecificConfig;

   public String getOperation() {
      return this.operation;
   }

   public void setOperation(String var1) {
      this.operation = var1;
   }

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public DistributedVirtualSwitchHostMemberBacking getBacking() {
      return this.backing;
   }

   public void setBacking(DistributedVirtualSwitchHostMemberBacking var1) {
      this.backing = var1;
   }

   public Integer getMaxProxySwitchPorts() {
      return this.maxProxySwitchPorts;
   }

   public void setMaxProxySwitchPorts(Integer var1) {
      this.maxProxySwitchPorts = var1;
   }

   public List<DistributedVirtualSwitchKeyedOpaqueBlob> getVendorSpecificConfig() {
      if (this.vendorSpecificConfig == null) {
         this.vendorSpecificConfig = new ArrayList();
      }

      return this.vendorSpecificConfig;
   }
}
